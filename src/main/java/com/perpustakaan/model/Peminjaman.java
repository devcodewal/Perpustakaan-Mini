package com.perpustakaan.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "peminjaman")
public class Peminjaman {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "buku_id")
    private Buku buku;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "peminjam_id")
    private Peminjam peminjam;

    @Column(nullable = false)
    private LocalDate tanggalPinjam;
    @Column(nullable = false)
    private LocalDate tanggalJatuhTempo;
    private LocalDate tanggalKembali;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusPeminjaman status = StatusPeminjaman.DIPINJAM;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Buku getBuku() { return buku; }
    public void setBuku(Buku buku) { this.buku = buku; }
    public Peminjam getPeminjam() { return peminjam; }
    public void setPeminjam(Peminjam peminjam) { this.peminjam = peminjam; }
    public LocalDate getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(LocalDate tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }
    public LocalDate getTanggalJatuhTempo() { return tanggalJatuhTempo; }
    public void setTanggalJatuhTempo(LocalDate tanggalJatuhTempo) { this.tanggalJatuhTempo = tanggalJatuhTempo; }
    public LocalDate getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(LocalDate tanggalKembali) { this.tanggalKembali = tanggalKembali; }
    public StatusPeminjaman getStatus() { return status; }
    public void setStatus(StatusPeminjaman status) { this.status = status; }
    public boolean isTerlambat() { return status == StatusPeminjaman.DIPINJAM && tanggalJatuhTempo.isBefore(LocalDate.now()); }
}
