# Portal Telco Trainer — Java Spring Boot

Versi Java untuk latihan portal Telco yang sebelumnya menggunakan NestJS. Struktur mengikuti pola sample kelas: controller, service/interface + implementation, repository/interface + implementation, entity/data/request/response. Tidak memakai kode ataupun database siswa.

## Menjalankan

Java 17 atau 21 dan Maven 3.9.x. Buka folder sebagai Maven project di IntelliJ, atau jalankan:

```bash
mvn clean test
mvn spring-boot:run
```

Port default **3000** dan prefix **/api/v1**, sama seperti backend NestJS. Hentikan NestJS dulu supaya port tidak bentrok. UI [ui_portal_telco_trainer](https://github.com/HilmanShinichi/ui_portal_telco_trainer) tetap menggunakan konfigurasi Vite `VITE_API_BASE_URL=/api/v1` dan proxy localhost:3000. Untuk production atau port lain, atur proxy/API URL serta CORS sendiri.

Environment variables: PORT, CORS_ORIGINS (default http://localhost:5173), DEMO_PASSWORD (default sama seperti demo NestJS). Nomor demo 081234567890, OTP 123456. Hanya untuk latihan lokal — login tidak melindungi endpoint data dan tidak ada isolasi pengguna, verifikasi SMS nyata, transaksi nyata ataupun database. Jangan masukkan data pelanggan/identitas asli. Semua data reset saat server restart.

## Hari 1 — kontrak data

- entity/response/PackageDto, WalletBalanceDto, TransactionDto, VoucherResponseDto, ProfileDto: record, tipe angka dan camelCase. Nama field sengaja mengikuti frontend yang sudah jadi (misalnya price, quotaGb), bukan mengubah UI ke field contoh silabus (harga, kuotaMb).
- entity/data/PaymentMethod, TransactionStatus: enum mengikuti nilai JSON frontend.
- repository/PortalRepository: List data dummy.
- training/GenerateMockJson: jalankan main() dari IDE, atau `mvn compile exec:java -Dexec.mainClass=com.example.telcoportal.training.GenerateMockJson`. JSON di examples/generated. File contoh yang sudah dibuat juga tersedia bagi peserta.
- Bandingkan JSON dan type TypeScript di frontend.

## Hari 2 — data kosong dan error

- repository/interfaces/CustomerRepository → repository/implementations/CustomerRepositoryImpl: `findByMsisdn` mengembalikan Optional.
- service/interfaces/CustomerService → service/implementations/CustomerServiceImpl: `cariCustomer` meneruskan Optional.
- controller/CustomerController: orElseThrow → exception bila tidak ada data.
- entity/data/ErrorCode, entity/response/ErrorResponse, exception/GlobalExceptionHandler: enum kode/pesan, HTTP status, pesan aman.
- HTTP error tetap berbentuk envelope NestJS supaya UI dapat membaca message, dengan tambahan kode/pesan.

```bash
curl -i 'http://localhost:3000/api/v1/dashboard/usage?msisdn=081234567890'
curl -i 'http://localhost:3000/api/v1/dashboard/usage?msisdn=080000000000'
curl -i -X POST http://localhost:3000/api/v1/vouchers/redeem -H 'Content-Type: application/json' -d '{"code":"EXPIRED2026","msisdn":"081234567890"}'
```

Voucher demo TELCO2026EXTRA / TELCOHEMAT sukses satu kali per restart, EXPIRED2026 gagal, kode lainnya ditolak (validasi lebih ketat dibanding NestJS). SALDO_KURANG disediakan untuk latihan enum; pembayaran QRIS bukan pemotongan saldo jadi belum ada flow saldo kurang. HTTP 200/404/409 mengikuti kondisi; error internal tidak mengirim stack trace.

## Endpoint

| Module | Endpoint dengan prefix /api/v1 |
|---|---|
| Auth | GET /auth/session; POST /auth/login, /auth/logout, /auth/register, /auth/otp/request, /auth/verify-otp |
| Dashboard | GET /dashboard/msisdn, /dashboard/usage?msisdn=... |
| Packages | GET /packages; PATCH /packages/{id}/favorite; POST /packages/{id}/purchases; GET /packages/purchases/{reference} |
| Wallet | GET /wallet/balance, /wallet/transactions; POST /wallet/payments |
| Voucher | POST /vouchers/redeem |
| Profile | GET/PATCH /profile; PATCH /profile/identity; GET/POST /profile/family; PATCH /profile/family/{id}, /profile/family/allocations |
| SIM | GET /sim/numbers; POST /sim/orders; GET /sim/orders/{id}/tracking; POST /sim/orders/{id}/activate |

Demo QRIS otomatis sukses setelah 15 detik ketika status dipolling, kedaluwarsa setelah 5 menit. Demo wallet langsung menambah saldo. Semua pelanggan dan transaksi hanya data latihan. Pesan umum validasi dan beberapa perilaku demo disederhanakan; lokalisasi ID/EN menggunakan kamus dari backend lama dan pola dinamis dasar. Tidak identik seluruh pesan validasi NestJS.

## Contoh response

Sukses:
```json
{"status":"successfully","message":"Get data packages success","data":[]}
```

Gagal (HTTP 404):
```json
{"status":"failed","message":"Nomor MSISDN tidak ditemukan.","data":null,"kode":"CUSTOMER_TIDAK_DITEMUKAN","pesan":"Nomor MSISDN tidak ditemukan."}
```

Versi Spring Boot 3.3.5 mengikuti sample kelas agar familiar; untuk deployment sungguhan gunakan versi yang masih didukung, update dependency dan tambahkan security/database sesuai kebutuhan.
