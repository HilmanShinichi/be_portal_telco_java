package com.example.telcoportal.service;

import com.example.telcoportal.entity.data.*;
import com.example.telcoportal.entity.request.*;
import com.example.telcoportal.entity.response.*;
import com.example.telcoportal.exception.PortalException;
import com.example.telcoportal.repository.PortalRepository;
import java.util.*;
import java.time.Instant;
import static com.example.telcoportal.entity.data.ErrorCode.*;
import org.springframework.stereotype.Service;
@Service
public class WalletService {
    private final PortalRepository store;
    public WalletService(PortalRepository store) { this.store=store; }
    public WalletBalanceDto balance() { synchronized(store) { return new WalletBalanceDto(store.mainLine().balance(),Instant.now().toString()); } }
    public List<TransactionDto> transactions() { synchronized(store) { return store.transactions.stream().sorted(Comparator.comparing(TransactionDto::createdAt).reversed()).toList(); } }
    public PaymentResultDto payment(PaymentRequest dto) {
        if(dto.amount()==null || dto.amount()<10000 || dto.amount()>1000000000 || dto.method()==null) throw new PortalException(DATA_TIDAK_VALID);
        synchronized(store) {
            store.credit(dto.amount());
            store.transaction("Isi Dompet Pulsa ("+dto.method().name().toUpperCase(Locale.ROOT)+")",dto.amount(),TransactionType.credit);
            String reference=switch(dto.method()) { case va -> "VA 8808 1234 5678 9012"; case qris -> "QRIS-TRX-2026"; case cc -> "CC-TOKEN-OK"; };
            return new PaymentResultDto("Top-up Rp"+rupiah(dto.amount())+" berhasil.",reference,dto.amount(),dto.method());
        }
    }
    public static String rupiah(long amount) { return String.format(Locale.US,"%,d",amount).replace(',','.'); }
}
