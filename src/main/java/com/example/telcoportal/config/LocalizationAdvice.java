package com.example.telcoportal.config;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.node.*;
import org.springframework.core.MethodParameter;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.*;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
import java.util.*;

@RestControllerAdvice
public class LocalizationAdvice implements ResponseBodyAdvice<Object> {
    private final ObjectMapper mapper;
    private final JsonNode dictionary;
    public LocalizationAdvice(ObjectMapper mapper) throws java.io.IOException {
        this.mapper=mapper;
        try(var input=new ClassPathResource("translations.json").getInputStream()) { dictionary=mapper.readTree(input); }
    }
    public boolean supports(MethodParameter p,Class<? extends HttpMessageConverter<?>> c) {
        return org.springframework.http.converter.json.MappingJackson2HttpMessageConverter.class.isAssignableFrom(c);
    }
    public Object beforeBodyWrite(Object body,MethodParameter p,MediaType m,Class<? extends HttpMessageConverter<?>> c,ServerHttpRequest req,ServerHttpResponse res) {
        String lang=req.getHeaders().getFirst("Accept-Language");
        if(body==null || lang==null || !lang.trim().toLowerCase(Locale.ROOT).startsWith("en")) return body;
        if(!(mapper.valueToTree(body) instanceof ObjectNode node)) return body;
        if(node.has("data")) node.set("data",translate(node.get("data")));
        if("failed".equals(node.path("status").asText())) {
            node.set("message",translate(node.get("message")));
            node.set("pesan",translate(node.get("pesan")));
        }
        return node;
    }
    private JsonNode translate(JsonNode node) {
        if(node==null) return NullNode.getInstance();
        if(node.isTextual()) {
            String value=node.asText();
            if(dictionary.has(value)) return dictionary.get(value);
            return TextNode.valueOf(value
                .replaceAll("^Kode OTP dikirim ke (08[0-9]+)\\.$","OTP code sent to $1.")
                .replaceAll("^Kode OTP baru dikirim ke (08[0-9]+)\\.$","New OTP code sent to $1.")
                .replaceAll("^Top-up Rp([0-9.]+) berhasil\\.$","Top-up Rp$1 successful.")
                .replaceAll("^Voucher ([A-Z0-9]+) berhasil ditukar\\. Saldo \\+Rp([0-9.]+)\\.$","Voucher $1 redeemed. Balance +Rp$2.")
                .replaceAll("^Aktivasi kartu ([A-Z0-9-]+) berhasil\\.$","Card activation for $1 successful.")
                .replaceAll("^Isi Dompet Pulsa \\(([A-Z]+)\\)$","Wallet Top-up ($1)")
                .replaceAll("^Beli Paket (.+)$","Buy Package $1")
                .replaceAll("^Dalam Pengiriman \\((.+)\\)$","In Transit ($1)"));
        }
        if(node instanceof ObjectNode object) { var fields=object.fieldNames(); while(fields.hasNext()) { String key=fields.next(); if(!List.of("name","email","msisdn","id","nikMasked","qrPayload").contains(key)) object.set(key,translate(object.get(key))); } }
        if(node instanceof ArrayNode array) { for(int i=0;i<array.size();i++) array.set(i,translate(array.get(i))); }
        return node;
    }
}
