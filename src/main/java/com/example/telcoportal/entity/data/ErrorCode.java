package com.example.telcoportal.entity.data;

public enum ErrorCode {
    CUSTOMER_TIDAK_DITEMUKAN(404, "CUSTOMER_NOT_FOUND", "MSISDN number not found."),
    PAKET_TIDAK_DITEMUKAN(404, "PACKAGE_NOT_FOUND", "Package not found."),
    PAKET_SUDAH_AKTIF(409, "PACKAGE_ALREADY_ACTIVE", "This package is already active."),
    PEMBAYARAN_TIDAK_DITEMUKAN(404, "PAYMENT_NOT_FOUND", "Payment not found."),
    SALDO_KURANG(422, "INSUFFICIENT_BALANCE", "Insufficient balance."),
    VOUCHER_KEDALUWARSA(409, "VOUCHER_EXPIRED", "Voucher code has expired."),
    VOUCHER_SUDAH_DIPAKAI(409, "VOUCHER_ALREADY_REDEEMED", "Voucher code has already been redeemed."),
    VOUCHER_TIDAK_VALID(400, "INVALID_VOUCHER", "Invalid voucher code."),
    DATA_TIDAK_VALID(400, "INVALID_DATA", "Invalid data."),
    SESI_TIDAK_VALID(401, "INVALID_SESSION", "Session not found."),
    LOGIN_GAGAL(401, "LOGIN_FAILED", "Phone number or password is incorrect."),
    OTP_SALAH(400, "INVALID_OTP", "OTP code is incorrect. Use 123456 in demo mode."),
    ANGGOTA_TIDAK_DITEMUKAN(404, "FAMILY_MEMBER_NOT_FOUND", "Family member not found."),
    ANGGOTA_DUPLIKAT(409, "FAMILY_MEMBER_ALREADY_EXISTS", "This number is already a family member."),
    ALOKASI_TIDAK_VALID(422, "INVALID_ALLOCATION", "Invalid quota allocation."),
    NOMOR_TIDAK_TERSEDIA(422, "SIM_NUMBER_UNAVAILABLE", "SIM number is unavailable."),
    PESANAN_TIDAK_DITEMUKAN(404, "ORDER_NOT_FOUND", "Order not found."),
    INTERNAL_ERROR(500, "INTERNAL_ERROR", "An internal server error occurred.");

    private final int status;
    private final String code;
    private final String message;
    ErrorCode(int status, String code, String message) {
        this.status = status;
        this.code = code;
        this.message = message;
    }
    public int getStatus() { return status; }
    public String getCode() { return code; }
    public String getMessage() { return message; }
}
