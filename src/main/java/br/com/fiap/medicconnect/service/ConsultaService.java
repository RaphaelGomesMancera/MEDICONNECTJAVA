package br.com.fiap.medicconnect.service;

import br.com.fiap.medicconnect.dao.ConsultaDao;
import br.com.fiap.medicconnect.dao.MedicoDao;
import br.com.fiap.medicconnect.model.Consulta;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ConsultaService {
    private final ConsultaDao dao;
    private final MedicoDao medicoDao;
    public ConsultaService(ConsultaDao dao, MedicoDao medicoDao){ this.dao=dao; this.medicoDao=medicoDao; }

    public List<Consulta> listar(){ return dao.findAll(); }
    public Consulta buscar(Long id){ return dao.findById(id).orElseThrow(NoSuchElementException::new); }
    public Consulta criar(Consulta c){
        medicoDao.findById(c.getMedicoId()).orElseThrow(NoSuchElementException::new);
        Long id = dao.nextId();
        c.setId(id); dao.put(id, c); return c;
    }
    public Consulta atualizar(Long id, Consulta c){
        Consulta atual = buscar(id);
        medicoDao.findById(c.getMedicoId()).orElseThrow(NoSuchElementException::new);
        atual.setMedicoId(c.getMedicoId());
        atual.setPaciente(c.getPaciente());
        atual.setData(c.getData());
        dao.put(id, atual);
        return atual;
    }
    public boolean remover(Long id){ return dao.delete(id); }
}
