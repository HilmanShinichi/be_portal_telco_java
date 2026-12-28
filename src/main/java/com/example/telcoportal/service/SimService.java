package com.example.telcoportal.service;

import com.example.telcoportal.entity.data.*;
import com.example.telcoportal.entity.request.*;
import com.example.telcoportal.exception.PortalException;
import com.example.telcoportal.repository.PortalRepository;
import java.util.*;
import static com.example.telcoportal.entity.data.ErrorCode.*;
import org.springframework.stereotype.Service;
@Service
public class SimService {
    private final PortalRepository store;
    public SimService(PortalRepository store) { this.store=store; }
    public List<Map<String,String>> numbers() { return store.simNumbers.stream().map(n->Map.of("msisdn",n)).toList(); }
    public Map<String,Object> order(SimRequest dto) {
        if(!List.of("physical","esim").contains(Objects.toString(dto.type(),"")) || dto.packageId()==null || dto.packageId().isBlank() || dto.paymentMethod()==null || !List.of("qris","va","cc").contains(dto.paymentMethod())) throw new PortalException(DATA_TIDAK_VALID);
        if(dto.msisdn()==null || !store.simNumbers.contains(dto.msisdn())) throw new PortalException(NOMOR_TIDAK_TERSEDIA);
        synchronized(store) {
            String id="ORD-"+UUID.randomUUID().toString().substring(0,8).toUpperCase(Locale.ROOT);
            boolean physical=dto.type().equals("physical");
            long total=physical?35000:20000;
            var order=new SimOrder(id,dto.type(),dto.msisdn(),total,physical?"JNE123456789":"ESIM-QR-ACTIVATION",dto.paymentMethod());
            store.orders.put(id,order);
            return Map.of("orderId",id,"total",total,"paymentMethod",dto.paymentMethod());
        }
    }
    private SimOrder find(String id) { return Optional.ofNullable(store.orders.get(id)).orElseThrow(()->new PortalException(PESANAN_TIDAK_DITEMUKAN)); }
    public Map<String,Object> tracking(String id) {
        synchronized(store) {
            var order=find(id);
            List<Map<String,String>> steps=order.type().equals("physical")?List.of(
              step("Pesanan Dibayar","done"),step("Dikemas di Gudang","done"),step("Dalam Pengiriman ("+order.resi()+")","current"),step("Diterima Pelanggan","todo")):List.of(
              step("Pesanan Dibayar","done"),step("eSIM Diterbitkan","done"),step("QR Aktivasi Dikirim ke Email","current"),step("eSIM Aktif di Perangkat","todo"));
            return Map.of("orderId",id,"resi",order.resi(),"steps",steps);
        }
    }
    public Map<String,String> activate(String id,ActivateRequest dto) {
        if(dto.nik()==null || dto.kk()==null || !dto.nik().matches("[0-9]{16}") || !dto.kk().matches("[0-9]{16}")) throw new PortalException(DATA_TIDAK_VALID);
        synchronized(store) { find(id); return Map.of("message","Aktivasi kartu "+id+" berhasil."); }
    }
    private Map<String,String> step(String label,String status) { return Map.of("label",label,"status",status); }
}
