package com.perpustakaan.repository;
import com.perpustakaan.model.Peminjam;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PeminjamRepository extends JpaRepository<Peminjam, Long> {
    List<Peminjam> findByNamaContainingIgnoreCaseOrEmailContainingIgnoreCase(String nama, String email);
    boolean existsByEmailAndIdNot(String email, Long id);
}
