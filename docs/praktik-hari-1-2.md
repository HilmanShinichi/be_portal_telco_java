# Praktik Java Basic — Portal Telco

## Hari 1 (60 menit)
1. Buka entity/response/PackageDto.java dan buat satu contoh record baru.
2. Tambah contoh paket pada repository/PortalRepository.java.
3. Jalankan training/GenerateMockJson.main() di IDE. Bandingkan examples/generated/packages.json dengan tipe Package di UI. Coba ubah harga dan lihat hasil JSON.
4. Lakukan pengecekan yang sama untuk WalletBalanceDto, TransactionDto, VoucherResponseDto, dan ProfileDto.
5. Prompt AI: "Buat UI React TypeScript berdasarkan JSON terlampir. Pertahankan field, angka mentah dan enum. Format mata uang di UI, jangan ubah DTO hanya untuk tampilan."

## Hari 2 (60 menit)
1. Buka CustomerRepositoryImpl dan CustomerServiceImpl. Prediksi hasil cariCustomer untuk nomor yang ada dan tidak ada.
2. Coba Optional.map(CustomerDto::label).orElse("Tidak ditemukan") pada IDE. Jangan gunakan get() tanpa pemeriksaan.
3. Buka ErrorCode dan ErrorResponse. Tambahkan contoh kode error latihan baru.
4. Jalankan Spring Boot. Uji endpoint dashboard/usage dengan MSISDN valid dan invalid. Uji voucher EXPIRED2026 serta TELCO2026EXTRA dua kali.
5. Prompt AI: "Integrasikan API /api/v1 dengan envelope status/message/data. Saat HTTP 4xx/5xx, tampilkan body.message dan jangan menampilkan detail teknis. Buat loading, empty, error, dan success state."
6. Cek UI yang ada atau UI hasil peserta. Pastikan field yang tampil sesuai DTO, tidak ada stack trace, dan error tidak ditampilkan sebagai sukses.

Contoh hasil error sudah ada di examples/generated/error.json. Untuk demonstrasi tanpa server, mock HTTP status 409 di UI atau gunakan mock server.
