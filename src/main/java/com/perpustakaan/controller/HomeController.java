package com.perpustakaan.controller;

import com.perpustakaan.model.StatusPeminjaman;
import com.perpustakaan.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final BukuRepository buku;
    private final PeminjamRepository peminjam;
    private final PeminjamanRepository transaksi;
    public HomeController(BukuRepository b, PeminjamRepository p, PeminjamanRepository t) {
        buku = b; peminjam = p; transaksi = t;
    }
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("jumlahBuku", buku.count());
        model.addAttribute("bukuTersedia", buku.countByStokGreaterThan(0));
        model.addAttribute("jumlahPeminjam", peminjam.count());
        model.addAttribute("sedangDipinjam", transaksi.countByStatus(StatusPeminjaman.DIPINJAM));
        return "index";
    }
}
