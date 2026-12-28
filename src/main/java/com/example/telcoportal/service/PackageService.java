package com.example.telcoportal.service;

import com.example.telcoportal.entity.data.*;
import com.example.telcoportal.entity.response.*;
import com.example.telcoportal.exception.PortalException;
import com.example.telcoportal.repository.PortalRepository;
import java.util.*;
import java.time.Instant;
import static com.example.telcoportal.entity.data.ErrorCode.*;
import org.springframework.stereotype.Service;
@Service
public class PackageService {
    private final PortalRepository store;
    public PackageService(PortalRepository store) { this.store=store; }
    public List<PackageDto> list() { synchronized(store) { return List.copyOf(store.packages); } }
    private PackageDto find(String id) {
        return store.packages.stream().filter(p -> p.id().equals(id)).findFirst().orElseThrow(() -> new PortalException(PAKET_TIDAK_DITEMUKAN));
    }
    public Map<String,Boolean> favorite(String id) {
        synchronized(store) {
            PackageDto p=find(id);
            PackageDto next=new PackageDto(p.id(),p.name(),p.price(),p.quotaGb(),p.validityDays(),p.description(),!p.isFavorite());
            store.packages.set(store.packages.indexOf(p),next);
            return Map.of("isFavorite",next.isFavorite());
        }
    }
    public PurchaseDto create(String id) {
        synchronized(store) {
            PackageDto p=find(id);
            if(store.mainLine().activePackages().stream().anyMatch(a -> a.packageId().equals(id))) throw new PortalException(PAKET_SUDAH_AKTIF);
            Instant now=Instant.now();
            for(PurchaseDto previous:store.purchases.values()) if(previous.packageId().equals(id) && previous.status()==PurchaseStatus.pending && Instant.parse(previous.expiresAt()).isAfter(now)) return previous;
            String ref=String.format("QRIS-%06d",store.purchases.size()+1);
            PurchaseDto purchase=new PurchaseDto(ref,id,p.name(),p.price(),p.quotaGb(),p.validityDays(),PaymentMethod.qris,PurchaseStatus.pending,now.toString(),now.plusSeconds(300).toString(),"TELCO-QRIS://"+ref+"/"+id+"/"+p.price());
            store.purchases.put(ref,purchase);
            return purchase;
        }
    }
    public PurchaseDto status(String reference) {
        synchronized(store) {
            PurchaseDto p=Optional.ofNullable(store.purchases.get(reference)).orElseThrow(() -> new PortalException(PEMBAYARAN_TIDAK_DITEMUKAN));
            if(p.status()!=PurchaseStatus.pending) return p;
            Instant now=Instant.now();
            PurchaseStatus status=now.isAfter(Instant.parse(p.expiresAt())) ? PurchaseStatus.expired :
                now.isBefore(Instant.parse(p.createdAt()).plusSeconds(15)) ? PurchaseStatus.pending : PurchaseStatus.success;
            if(status==PurchaseStatus.success) {
                CustomerDto c=store.mainLine();
                if(c.activePackages().stream().noneMatch(a -> a.packageId().equals(p.packageId()))) {
                    var active=new ArrayList<>(c.activePackages());
                    active.add(new ActivePackage(p.packageId(),p.packageName(),p.quotaGb(),p.quotaGb(),p.validityDays()));
                    store.lines.set(0,new CustomerDto(c.msisdn(),c.label(),c.type(),c.plan(),c.quotaTotalGb()+p.quotaGb(),c.quotaLeftGb()+p.quotaGb(),c.activeDays(),c.balance(),c.usage(),List.copyOf(active)));
                    store.transaction("Beli Paket "+p.packageName()+" (QRIS)",p.amount(),TransactionType.debit);
                }
            }
            var next=new PurchaseDto(p.reference(),p.packageId(),p.packageName(),p.amount(),p.quotaGb(),p.validityDays(),p.method(),status,p.createdAt(),p.expiresAt(),p.qrPayload());
            store.purchases.put(reference,next);
            return next;
        }
    }
}
