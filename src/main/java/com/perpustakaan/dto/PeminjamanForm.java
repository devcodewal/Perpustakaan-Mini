package com.perpustakaan.dto;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

public class PeminjamanForm {
    @NotNull(message = "Buku wajib dipilih")
    private Long bukuId;
    @NotNull(message = "Peminjam wajib dipilih")
    private Long peminjamId;
    @NotNull(message = "Tanggal pinjam wajib diisi")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate tanggalPinjam = LocalDate.now();
    @NotNull(message = "Tanggal jatuh tempo wajib diisi")
    @FutureOrPresent(message = "Jatuh tempo tidak boleh di masa lalu")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate tanggalJatuhTempo = LocalDate.now().plusDays(7);

    public Long getBukuId() { return bukuId; }
    public void setBukuId(Long bukuId) { this.bukuId = bukuId; }
    public Long getPeminjamId() { return peminjamId; }
    public void setPeminjamId(Long peminjamId) { this.peminjamId = peminjamId; }
    public LocalDate getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(LocalDate tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }
    public LocalDate getTanggalJatuhTempo() { return tanggalJatuhTempo; }
    public void setTanggalJatuhTempo(LocalDate tanggalJatuhTempo) { this.tanggalJatuhTempo = tanggalJatuhTempo; }
}
