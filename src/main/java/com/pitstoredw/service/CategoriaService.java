package com.pitstoredw.service;
import com.pitstoredw.domain.Categoria;
import java.util.*;
public interface CategoriaService{
  List<Categoria> listar();
  Optional<Categoria> buscarPorId(Long idCategoria);
  Categoria guardar(Categoria c);
  void eliminar(Long idCategoria);
}
