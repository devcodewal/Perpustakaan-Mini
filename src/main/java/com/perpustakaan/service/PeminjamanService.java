package com.perpustakaan.service;

import com.perpustakaan.dto.PeminjamanForm;
import com.perpustakaan.model.*;
import com.perpustakaan.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

@Service
public class PeminjamanService {
    private final PeminjamanRepository peminjamanRepository;
    private final BukuRepository bukuRepository;
    private final PeminjamRepository peminjamRepository;

    public PeminjamanService(PeminjamanRepository p, BukuRepository b, PeminjamRepository anggota) {
        this.peminjamanRepository = p;
        this.bukuRepository = b;
        this.peminjamRepository = anggota;
    }

    @Transactional
    public void pinjam(PeminjamanForm form) {
        Buku buku = bukuRepository.findById(form.getBukuId())
                .orElseThrow(() -> new IllegalArgumentException("Buku tidak ditemukan"));
        Peminjam peminjam = peminjamRepository.findById(form.getPeminjamId())
                .orElseThrow(() -> new IllegalArgumentException("Peminjam tidak ditemukan"));
        if (buku.getStok() <= 0) throw new IllegalStateException("Stok buku sedang kosong");
        if (form.getTanggalJatuhTempo().isBefore(form.getTanggalPinjam()))
            throw new IllegalArgumentException("Tanggal jatuh tempo harus setelah tanggal pinjam");

        buku.setStok(buku.getStok() - 1);
        Peminjaman transaksi = new Peminjaman();
        transaksi.setBuku(buku);
        transaksi.setPeminjam(peminjam);
        transaksi.setTanggalPinjam(form.getTanggalPinjam());
        transaksi.setTanggalJatuhTempo(form.getTanggalJatuhTempo());
        peminjamanRepository.save(transaksi);
    }

    @Transactional
    public void kembalikan(Long id) {
        Peminjaman transaksi = peminjamanRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transaksi tidak ditemukan"));
        if (transaksi.getStatus() == StatusPeminjaman.DIKEMBALIKAN)
            throw new IllegalStateException("Buku ini sudah dikembalikan");
        transaksi.setStatus(StatusPeminjaman.DIKEMBALIKAN);
        transaksi.setTanggalKembali(LocalDate.now());
        Buku buku = transaksi.getBuku();
        buku.setStok(buku.getStok() + 1);
    }
}
