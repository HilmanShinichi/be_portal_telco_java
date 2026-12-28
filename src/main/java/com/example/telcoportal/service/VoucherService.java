package com.example.telcoportal.service;

import com.example.telcoportal.entity.data.*;
import com.example.telcoportal.entity.request.*;
import com.example.telcoportal.entity.response.*;
import com.example.telcoportal.exception.PortalException;
import com.example.telcoportal.repository.PortalRepository;
import java.util.*;
import static com.example.telcoportal.entity.data.ErrorCode.*;
import org.springframework.stereotype.Service;
@Service
public class VoucherService {
    private final PortalRepository store;
    public VoucherService(PortalRepository store) { this.store=store; }
    public VoucherResponseDto redeem(VoucherRequest dto) {
        String code = dto.code()==null ? "" : dto.code().trim().toUpperCase(Locale.ROOT);
        if(code.equals("EXPIRED2026")) throw new PortalException(VOUCHER_KEDALUWARSA);
        if(!code.equals("TELCO2026EXTRA") && !code.equals("TELCOHEMAT")) throw new PortalException(VOUCHER_TIDAK_VALID);
        synchronized(store) {
            if(dto.msisdn()!=null && store.lines.stream().noneMatch(c -> c.msisdn().equals(dto.msisdn()))) throw new PortalException(CUSTOMER_TIDAK_DITEMUKAN);
            if(!store.usedVouchers.add(code)) throw new PortalException(VOUCHER_SUDAH_DIPAKAI);
            long bonus=50000;
            store.credit(bonus);
            store.transaction("Redeem Voucher "+code,bonus,TransactionType.credit);
            return new VoucherResponseDto("Voucher "+code+" berhasil ditukar. Saldo +Rp"+WalletService.rupiah(bonus)+".");
        }
    }
}
