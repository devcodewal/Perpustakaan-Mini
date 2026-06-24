package com.perpustakaan.controller;

import com.perpustakaan.model.Buku;
import com.perpustakaan.repository.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/buku")
public class BukuController {
    private final BukuRepository repository;
    private final PeminjamanRepository peminjamanRepository;
    public BukuController(BukuRepository r, PeminjamanRepository p) { repository = r; peminjamanRepository = p; }

    @GetMapping
    public String daftar(@RequestParam(defaultValue = "") String q, Model model) {
        model.addAttribute("daftarBuku", q.isBlank() ? repository.findAll() : repository.findByJudulContainingIgnoreCaseOrPenulisContainingIgnoreCase(q, q));
        model.addAttribute("q", q); return "buku/list";
    }
    @GetMapping("/tambah") public String tambah(Model m) { m.addAttribute("buku", new Buku()); return "buku/form"; }
    @GetMapping("/edit/{id}") public String edit(@PathVariable Long id, Model m) {
        m.addAttribute("buku", repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Buku tidak ditemukan")));
        return "buku/form";
    }
    @PostMapping("/simpan")
    public String simpan(@Valid @ModelAttribute Buku buku, BindingResult hasil, RedirectAttributes ra) {
        if (hasil.hasErrors()) return "buku/form";
        repository.save(buku); ra.addFlashAttribute("sukses", "Data buku berhasil disimpan"); return "redirect:/buku";
    }
    @PostMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id, RedirectAttributes ra) {
        if (peminjamanRepository.existsByBukuId(id)) ra.addFlashAttribute("error", "Buku tidak dapat dihapus karena memiliki riwayat peminjaman");
        else { repository.deleteById(id); ra.addFlashAttribute("sukses", "Buku berhasil dihapus"); }
        return "redirect:/buku";
    }
}
