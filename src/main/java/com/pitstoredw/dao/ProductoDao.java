package com.pitstoredw.dao;
import com.pitstoredw.domain.Producto;
import com.pitstoredw.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProductoDao extends JpaRepository<Producto, Long>{
  List<Producto> findByActivoTrue();
  List<Producto> findByCategoriaAndActivoTrue(Categoria c);
}
