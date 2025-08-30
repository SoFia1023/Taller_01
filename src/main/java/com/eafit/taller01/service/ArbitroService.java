package com.eafit.taller01.service;

import com.eafit.taller01.model.Arbitro;
import com.eafit.taller01.repository.ArbitroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ArbitroService {

    private final ArbitroRepository repo;

    public ArbitroService(ArbitroRepository repo) {
        this.repo = repo;
    }

    public Arbitro crear(Arbitro a) {
        return repo.save(a);
    }

    @Transactional(readOnly = true)
    public List<Arbitro> listar() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Arbitro ver(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("No existe el árbitro con id " + id));
    }

    public void borrar(Long id) {
        repo.deleteById(id);
    }
}
 
