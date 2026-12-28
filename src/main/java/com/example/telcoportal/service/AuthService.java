package com.example.telcoportal.service;

import com.example.telcoportal.entity.request.*;
import com.example.telcoportal.exception.PortalException;
import com.example.telcoportal.repository.PortalRepository;
import java.util.*;
import static com.example.telcoportal.entity.data.ErrorCode.*;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
@Service
public class AuthService {
    private final PortalRepository store;
    private final String demoPassword;
    public AuthService(PortalRepository store,@Value("${telco.demo-password}") String demoPassword) { this.store=store;this.demoPassword=demoPassword; }
    public Map<String,String> login(LoginRequest dto) {
        synchronized(store) {
            if(!store.profile.msisdn().equals(dto.msisdn()) || !(dto.otp()!=null?"123456".equals(dto.otp()):demoPassword.equals(dto.password()))) throw new PortalException(LOGIN_GAGAL);
            return Map.of("name",store.profile.name(),"msisdn",store.profile.msisdn());
        }
    }
    public Map<String,String> session(String msisdn) {
        synchronized(store) {
            if(!store.profile.msisdn().equals(msisdn)) throw new PortalException(SESI_TIDAK_VALID);
            return Map.of("name",store.profile.name(),"msisdn",store.profile.msisdn());
        }
    }
    public Map<String,String> register(LoginRequest dto) {
        validateNumber(dto.msisdn());
        if(dto.password()==null || dto.password().length()<8) throw new PortalException(DATA_TIDAK_VALID);
        return Map.of("message","Kode OTP dikirim ke "+dto.msisdn()+".","msisdn",dto.msisdn());
    }
    public Map<String,String> otp(OtpRequest dto) {
        validateNumber(dto.msisdn()); return Map.of("message","Kode OTP baru dikirim ke "+dto.msisdn()+".");
    }
    public Map<String,String> verify(OtpRequest dto) {
        validateNumber(dto.msisdn());
        if(!"123456".equals(dto.otp())) throw new PortalException(OTP_SALAH);
        return Map.of("message","Nomor berhasil diverifikasi.");
    }
    private void validateNumber(String number) {
        if(number==null || !number.matches("08[0-9]{8,12}")) throw new PortalException(DATA_TIDAK_VALID);
    }
}
