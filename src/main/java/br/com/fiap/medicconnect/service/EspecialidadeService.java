package br.com.fiap.medicconnect.service;

import br.com.fiap.medicconnect.dao.EspecialidadeDao;
import br.com.fiap.medicconnect.model.Especialidade;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EspecialidadeService {
    private final EspecialidadeDao dao;
    public EspecialidadeService(EspecialidadeDao dao){ this.dao = dao; }

    public List<Especialidade> listar(){ return dao.findAll(); }
    public Especialidade buscar(Long id){ return dao.findById(id).orElseThrow(NoSuchElementException::new); }
    public Especialidade criar(Especialidade e){
        Long id = dao.nextId();
        e.setId(id); dao.put(id, e); return e;
    }
    public Especialidade atualizar(Long id, Especialidade e){
        Especialidade atual = buscar(id);
        atual.setNome(e.getNome());
        dao.put(id, atual);
        return atual;
    }
    public boolean remover(Long id){ return dao.delete(id); }
}
