package com.perpustakaan.controller;

import com.perpustakaan.model.Peminjam;
import com.perpustakaan.repository.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/peminjam")
public class PeminjamController {
    private final PeminjamRepository repository;
    private final PeminjamanRepository peminjamanRepository;
    public PeminjamController(PeminjamRepository r, PeminjamanRepository p) { repository = r; peminjamanRepository = p; }
    @GetMapping
    public String daftar(@RequestParam(defaultValue = "") String q, Model model) {
        model.addAttribute("daftarPeminjam", q.isBlank() ? repository.findAll() : repository.findByNamaContainingIgnoreCaseOrEmailContainingIgnoreCase(q, q));
        model.addAttribute("q", q); return "peminjam/list";
    }
    @GetMapping("/tambah") public String tambah(Model m) { m.addAttribute("peminjam", new Peminjam()); return "peminjam/form"; }
    @GetMapping("/edit/{id}") public String edit(@PathVariable Long id, Model m) {
        m.addAttribute("peminjam", repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Peminjam tidak ditemukan")));
        return "peminjam/form";
    }
    @PostMapping("/simpan")
    public String simpan(@Valid @ModelAttribute Peminjam peminjam, BindingResult hasil, RedirectAttributes ra) {
        if (peminjam.getId() != null && repository.existsByEmailAndIdNot(peminjam.getEmail(), peminjam.getId()))
            hasil.rejectValue("email", "duplikat", "Email sudah digunakan");
        if (peminjam.getId() == null && repository.findAll().stream().anyMatch(p -> p.getEmail().equalsIgnoreCase(peminjam.getEmail())))
            hasil.rejectValue("email", "duplikat", "Email sudah digunakan");
        if (hasil.hasErrors()) return "peminjam/form";
        repository.save(peminjam); ra.addFlashAttribute("sukses", "Data peminjam berhasil disimpan"); return "redirect:/peminjam";
    }
    @PostMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id, RedirectAttributes ra) {
        if (peminjamanRepository.existsByPeminjamId(id)) ra.addFlashAttribute("error", "Peminjam tidak dapat dihapus karena memiliki riwayat peminjaman");
        else { repository.deleteById(id); ra.addFlashAttribute("sukses", "Peminjam berhasil dihapus"); }
        return "redirect:/peminjam";
    }
}
