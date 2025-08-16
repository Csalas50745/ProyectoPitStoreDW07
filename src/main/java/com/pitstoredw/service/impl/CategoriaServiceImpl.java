package com.pitstoredw.service.impl;

import com.pitstoredw.dao.CategoriaDao;
import com.pitstoredw.domain.Categoria;
import com.pitstoredw.service.CategoriaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaDao cdao;

    public CategoriaServiceImpl(CategoriaDao cdao) {
        this.cdao = cdao;
    }

    @Override
    public List<Categoria> listar() {
        return cdao.findAll();
    }

    @Override
    public Optional<Categoria> buscarPorId(Long idCategoria) {
        return cdao.findById(idCategoria);
    }

    @Override
    public Categoria guardar(Categoria c) {
        return cdao.save(c);
    }

    @Override
    public void eliminar(Long idCategoria) {
        cdao.deleteById(idCategoria);
    }
}
