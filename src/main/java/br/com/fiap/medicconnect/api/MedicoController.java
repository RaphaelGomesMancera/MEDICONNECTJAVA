package br.com.fiap.medicconnect.api;

import br.com.fiap.medicconnect.dto.MedicoCreateDTO;
import br.com.fiap.medicconnect.dto.MedicoUpdateDTO;
import br.com.fiap.medicconnect.model.Medico;
import br.com.fiap.medicconnect.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    private final MedicoService service;

    public MedicoController(MedicoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Medico> listar(){ return service.listar(); }

    @GetMapping("/{id}")
    public Medico buscar(@PathVariable Long id){ return service.buscar(id); }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Medico criar(@RequestBody @Valid MedicoCreateDTO dto){
        return service.criar(new Medico(null, dto.nome, dto.crm, dto.especialidadeId));
    }

    @PutMapping("/{id}")
    public Medico atualizar(@PathVariable Long id, @RequestBody @Valid MedicoUpdateDTO dto){
        return service.atualizar(id, new Medico(id, dto.nome, dto.crm, dto.especialidadeId));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id){ service.remover(id); }
}
