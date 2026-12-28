package com.example.telcoportal.entity.data;

public enum ErrorCode {
    CUSTOMER_TIDAK_DITEMUKAN(404, "Nomor MSISDN tidak ditemukan."),
    PAKET_TIDAK_DITEMUKAN(404, "Paket tidak ditemukan."),
    PAKET_SUDAH_AKTIF(409, "Paket ini sudah aktif."),
    PEMBAYARAN_TIDAK_DITEMUKAN(404, "Pembayaran tidak ditemukan."),
    SALDO_KURANG(422, "Saldo pulsa tidak mencukupi."),
    VOUCHER_KEDALUWARSA(409, "Kode voucher sudah kedaluwarsa."),
    VOUCHER_SUDAH_DIPAKAI(409, "Kode voucher sudah pernah ditukar."),
    VOUCHER_TIDAK_VALID(400, "Kode voucher tidak valid."),
    DATA_TIDAK_VALID(400, "Data tidak valid."),
    SESI_TIDAK_VALID(401, "Sesi tidak ditemukan."),
    LOGIN_GAGAL(401, "Nomor HP atau password salah."),
    OTP_SALAH(400, "Kode OTP salah. Gunakan 123456 untuk mode demo."),
    ANGGOTA_TIDAK_DITEMUKAN(404, "Anggota keluarga tidak ditemukan."),
    ANGGOTA_DUPLIKAT(409, "Nomor ini sudah menjadi anggota keluarga."),
    ALOKASI_TIDAK_VALID(422, "Alokasi kuota tidak valid."),
    NOMOR_TIDAK_TERSEDIA(422, "Nomor perdana tidak tersedia."),
    PESANAN_TIDAK_DITEMUKAN(404, "Pesanan tidak ditemukan."),
    INTERNAL_ERROR(500, "Terjadi kesalahan pada server.");

    private final int status;
    private final String pesan;
    ErrorCode(int status, String pesan) { this.status = status; this.pesan = pesan; }
    public int getStatus() { return status; }
    public String getPesan() { return pesan; }
}
