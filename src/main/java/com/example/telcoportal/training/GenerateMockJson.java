package com.example.telcoportal.training;

import com.example.telcoportal.entity.response.*;
import com.example.telcoportal.entity.data.ErrorCode;
import com.example.telcoportal.repository.PortalRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.time.Instant;

/** Hari 1: jalankan main() dari IDE. Membuat file JSON dari record dan List. */
public class GenerateMockJson {
    public static void main(String[] args) throws Exception {
        var store=new PortalRepository();
        var mapper=new ObjectMapper().writerWithDefaultPrettyPrinter();
        Path output=Path.of("examples","generated");
        Files.createDirectories(output);
        mapper.writeValue(output.resolve("packages.json").toFile(),ApiResponse.ok("Get data packages success",store.packages));
        mapper.writeValue(output.resolve("wallet.json").toFile(),ApiResponse.ok("Get data balance success",new WalletBalanceDto(store.mainLine().balance(),Instant.now().toString())));
        mapper.writeValue(output.resolve("transactions.json").toFile(),ApiResponse.ok("Get data transactions success",store.transactions));
        mapper.writeValue(output.resolve("profile.json").toFile(),ApiResponse.ok("Get data profile success",store.profile));
        mapper.writeValue(output.resolve("voucher.json").toFile(),ApiResponse.ok("Redeem voucher success",new VoucherResponseDto("Voucher berhasil ditukar.")));
        var code=ErrorCode.VOUCHER_KEDALUWARSA;
        var error=new ErrorResponse(code.name(),code.getPesan());
        mapper.writeValue(output.resolve("error-dto.json").toFile(),error);
        var envelope=new java.util.LinkedHashMap<String,Object>();
        envelope.put("status","failed"); envelope.put("message",error.pesan()); envelope.put("data",null);
        envelope.put("kode",error.kode()); envelope.put("pesan",error.pesan());
        mapper.writeValue(output.resolve("error.json").toFile(),envelope);
        System.out.println("JSON tersedia di "+output.toAbsolutePath());
    }
}
