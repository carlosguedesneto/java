package br.com.fiap.service;

import br.com.fiap.dao.RotinaDao;
import br.com.fiap.model.Rotina;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.*;

@ApplicationScoped
public class RotinaService {

    @Inject
    RotinaDao dao;

    public List<Rotina> listar(){
        return dao.listar();
    }
}
