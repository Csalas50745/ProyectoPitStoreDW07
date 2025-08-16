package com.pitstoredw.service;
import com.pitstoredw.domain.Producto;
import java.util.*;
public interface ProductoService{
  List<Producto> listarActivos();
  List<Producto> listarPorCategoria(Long idCategoria);
  Optional<Producto> buscarPorId(Long idProducto);
  Producto guardar(Producto p);
  void eliminar(Long idProducto);
}
