package com.perpustakaan.repository;
import com.perpustakaan.model.Buku;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BukuRepository extends JpaRepository<Buku, Long> {
    List<Buku> findByJudulContainingIgnoreCaseOrPenulisContainingIgnoreCase(String judul, String penulis);
    long countByStokGreaterThan(int stok);
}
