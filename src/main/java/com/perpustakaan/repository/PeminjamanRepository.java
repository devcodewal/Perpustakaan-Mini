package com.perpustakaan.repository;
import com.perpustakaan.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface PeminjamanRepository extends JpaRepository<Peminjaman, Long> {
    List<Peminjaman> findAllByOrderByTanggalPinjamDescIdDesc();
    @Query("select p from Peminjaman p where lower(p.buku.judul) like lower(concat('%', :q, '%')) " +
           "or lower(p.peminjam.nama) like lower(concat('%', :q, '%')) order by p.tanggalPinjam desc, p.id desc")
    List<Peminjaman> cari(@Param("q") String q);
    long countByStatus(StatusPeminjaman status);
    boolean existsByBukuId(Long bukuId);
    boolean existsByPeminjamId(Long peminjamId);
}
