package com.example.telcoportal.repository;

import com.example.telcoportal.entity.data.*;
import com.example.telcoportal.entity.response.*;
import org.springframework.stereotype.Repository;
import java.time.Instant;
import java.util.*;

@Repository
public class PortalRepository {
    // Data dummy: bukan database. Semua reset pada restart.
    public final List<PackageDto> packages = new ArrayList<>(List.of(
        new PackageDto("pkg-01","Freedom Lite 20GB",55000,20,30,"Cocok untuk pemakaian harian ringan.",true),
        new PackageDto("pkg-02","Super Stream 60GB",115000,60,30,"Kuota besar untuk streaming dan kerja.",false),
        new PackageDto("pkg-03","Family Max 120GB",189000,120,30,"Bisa dibagi ke anggota keluarga.",false),
        new PackageDto("pkg-04","Work Combo 25GB",75000,25,30,"Kuota utama + 100 menit telepon.",false)));
    public final List<CustomerDto> lines = new ArrayList<>(List.of(
        line("081234567890","Utama","Pascabayar","Super Stream 60GB",60,42.5,18,125000,"pkg-02",1.8,2.1,1.5,2.4,2.9,3.6,3.2),
        line("081399881122","Kerja","Prabayar","Work Combo 25GB",25,18.2,9,50000,"pkg-04",1.5,2.8,2.2,3.1,1.9,0.8,1.2),
        line("085244110099","Tablet","Data Only","Max Data Tab 120GB",120,88,24,10000,"legacy-tab",9,11.4,8.2,12.1,10.5,13,9.8)));
    public final List<TransactionDto> transactions = new ArrayList<>(List.of(
        new TransactionDto("trx-014","Isi Dompet Pulsa (QRIS)",100000,TransactionType.credit,TransactionStatus.success,"2026-12-18T09:12:00.000Z"),
        new TransactionDto("trx-013","Beli Paket Freedom Lite 20GB",55000,TransactionType.debit,TransactionStatus.success,"2026-12-15T13:40:00.000Z"),
        new TransactionDto("trx-012","Redeem Voucher TELCOHEMAT",25000,TransactionType.credit,TransactionStatus.success,"2026-12-10T08:05:00.000Z")));
    public ProfileDto profile = new ProfileDto("Budi Santoso","budi.santoso@example.com","081234567890","32••••••••••0001",true);
    public FamilyDto family = new FamilyDto(100,List.of(
        new FamilyMember("fam-1","Budi Santoso","Admin","081234567890",40,18),
        new FamilyMember("fam-2","Siti Aminah","Anggota","081300001234",35,12),
        new FamilyMember("fam-3","Raka Pratama","Anggota","085700009876",25,6)));
    public final List<String> simNumbers = List.of("081277008811","081277009922","081355004433");
    public final Map<String,SimOrder> orders = new HashMap<>();
    public final Map<String,PurchaseDto> purchases = new LinkedHashMap<>();
    public final Set<String> usedVouchers = new HashSet<>();
    public synchronized List<CustomerDto> customers() { return List.copyOf(lines); }
    public CustomerDto mainLine() { return lines.get(0); }
    public void credit(long amount) {
        CustomerDto c = mainLine();
        lines.set(0, new CustomerDto(c.msisdn(),c.label(),c.type(),c.plan(),c.quotaTotalGb(),c.quotaLeftGb(),c.activeDays(),Math.addExact(c.balance(),amount),c.usage(),c.activePackages()));
    }
    public void transaction(String title,long amount,TransactionType type) {
        transactions.add(0,new TransactionDto(UUID.randomUUID().toString(),title,amount,type,TransactionStatus.success,Instant.now().toString()));
    }
    private static CustomerDto line(String number,String label,String type,String name,int total,double left,int days,long balance,String id,double... bars) {
        String[] daysOfWeek = {"Sen","Sel","Rab","Kam","Jum","Sab","Min"};
        List<UsagePoint> usage = new ArrayList<>();
        for(int i=0;i<bars.length;i++) usage.add(new UsagePoint(daysOfWeek[i],bars[i]));
        return new CustomerDto(number,label,type,name,total,left,days,balance,List.copyOf(usage),List.of(new ActivePackage(id,name,total,left,days)));
    }
}
