package com.pitstoredw.service.impl;

import com.pitstoredw.dao.CategoriaDao;
import com.pitstoredw.dao.ProductoDao;
import com.pitstoredw.domain.Producto;
import com.pitstoredw.service.ProductoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductoServiceImpl implements ProductoService {

    private final ProductoDao pdao;
    private final CategoriaDao cdao;

    public ProductoServiceImpl(ProductoDao pdao, CategoriaDao cdao) {
        this.pdao = pdao;
        this.cdao = cdao;
    }

    @Override
    public List<Producto> listarActivos() {
        return pdao.findByActivoTrue();
    }

    @Override
    public List<Producto> listarPorCategoria(Long idCategoria) {
        return cdao.findById(idCategoria)
                   .map(c -> pdao.findByCategoriaAndActivoTrue(c))
                   .orElseGet(Collections::emptyList);
    }

    @Override
    public Optional<Producto> buscarPorId(Long idProducto) {
        return pdao.findById(idProducto);
    }

    @Override
    public Producto guardar(Producto p) {
        return pdao.save(p);
    }

    @Override
    public void eliminar(Long idProducto) {
        pdao.deleteById(idProducto);
    }
}
