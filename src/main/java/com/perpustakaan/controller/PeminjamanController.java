package com.perpustakaan.controller;

import com.perpustakaan.dto.PeminjamanForm;
import com.perpustakaan.repository.*;
import com.perpustakaan.service.PeminjamanService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/peminjaman")
public class PeminjamanController {
    private final PeminjamanRepository repository;
    private final BukuRepository bukuRepository;
    private final PeminjamRepository peminjamRepository;
    private final PeminjamanService service;
    public PeminjamanController(PeminjamanRepository r, BukuRepository b, PeminjamRepository p, PeminjamanService s) {
        repository = r; bukuRepository = b; peminjamRepository = p; service = s;
    }
    @GetMapping
    public String daftar(@RequestParam(defaultValue = "") String q, Model m) {
        m.addAttribute("daftarPeminjaman", q.isBlank()
                ? repository.findAllByOrderByTanggalPinjamDescIdDesc()
                : repository.cari(q));
        m.addAttribute("q", q);
        return "peminjaman/list";
    }
    @GetMapping("/tambah") public String tambah(Model m) { m.addAttribute("peminjamanForm", new PeminjamanForm()); isiPilihan(m); return "peminjaman/form"; }
    @PostMapping("/simpan")
    public String simpan(@Valid @ModelAttribute PeminjamanForm peminjamanForm, BindingResult hasil, Model m, RedirectAttributes ra) {
        if (hasil.hasErrors()) { isiPilihan(m); return "peminjaman/form"; }
        try { service.pinjam(peminjamanForm); }
        catch (RuntimeException e) { m.addAttribute("error", e.getMessage()); isiPilihan(m); return "peminjaman/form"; }
        ra.addFlashAttribute("sukses", "Peminjaman berhasil dicatat"); return "redirect:/peminjaman";
    }
    @PostMapping("/{id}/kembalikan")
    public String kembalikan(@PathVariable Long id, RedirectAttributes ra) {
        try { service.kembalikan(id); ra.addFlashAttribute("sukses", "Buku berhasil dikembalikan"); }
        catch (RuntimeException e) { ra.addFlashAttribute("error", e.getMessage()); }
        return "redirect:/peminjaman";
    }
    private void isiPilihan(Model m) { m.addAttribute("daftarBuku", bukuRepository.findAll()); m.addAttribute("daftarPeminjam", peminjamRepository.findAll()); }
}
