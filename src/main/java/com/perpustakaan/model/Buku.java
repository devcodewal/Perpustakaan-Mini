package com.perpustakaan.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "buku")
public class Buku {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Judul wajib diisi")
    @Size(max = 150, message = "Judul maksimal 150 karakter")
    private String judul;

    @NotBlank(message = "Penulis wajib diisi")
    @Size(max = 100, message = "Penulis maksimal 100 karakter")
    private String penulis;

    @NotBlank(message = "Penerbit wajib diisi")
    @Size(max = 100, message = "Penerbit maksimal 100 karakter")
    private String penerbit;

    @NotNull(message = "Tahun terbit wajib diisi")
    @Min(value = 1000, message = "Tahun terbit tidak valid")
    @Max(value = 2100, message = "Tahun terbit tidak valid")
    private Integer tahunTerbit;

    @NotNull(message = "Stok wajib diisi")
    @Min(value = 0, message = "Stok tidak boleh negatif")
    private Integer stok = 0;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }
    public String getPenulis() { return penulis; }
    public void setPenulis(String penulis) { this.penulis = penulis; }
    public String getPenerbit() { return penerbit; }
    public void setPenerbit(String penerbit) { this.penerbit = penerbit; }
    public Integer getTahunTerbit() { return tahunTerbit; }
    public void setTahunTerbit(Integer tahunTerbit) { this.tahunTerbit = tahunTerbit; }
    public Integer getStok() { return stok; }
    public void setStok(Integer stok) { this.stok = stok; }
}
