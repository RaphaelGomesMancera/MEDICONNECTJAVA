package br.com.fiap.medicconnect.service;

import br.com.fiap.medicconnect.dao.MedicoDao;
import br.com.fiap.medicconnect.dao.EspecialidadeDao;
import br.com.fiap.medicconnect.model.Medico;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class MedicoService {
    private final MedicoDao dao;
    private final EspecialidadeDao especialidadeDao;
    public MedicoService(MedicoDao dao, EspecialidadeDao especialidadeDao){
        this.dao = dao; this.especialidadeDao = especialidadeDao;
    }

    public List<Medico> listar(){ return dao.findAll(); }
    public Medico buscar(Long id){ return dao.findById(id).orElseThrow(NoSuchElementException::new); }
    public Medico criar(Medico m){
        especialidadeDao.findById(m.getEspecialidadeId()).orElseThrow(NoSuchElementException::new);
        Long id = dao.nextId();
        m.setId(id); dao.put(id, m); return m;
    }
    public Medico atualizar(Long id, Medico m){
        Medico atual = buscar(id);
        especialidadeDao.findById(m.getEspecialidadeId()).orElseThrow(NoSuchElementException::new);
        atual.setNome(m.getNome());
        atual.setCrm(m.getCrm());
        atual.setEspecialidadeId(m.getEspecialidadeId());
        dao.put(id, atual);
        return atual;
    }
    public boolean remover(Long id){ return dao.delete(id); }
}
