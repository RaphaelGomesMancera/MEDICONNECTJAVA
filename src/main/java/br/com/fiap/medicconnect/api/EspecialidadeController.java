package br.com.fiap.medicconnect.api;

import br.com.fiap.medicconnect.dto.EspecialidadeCreateDTO;
import br.com.fiap.medicconnect.dto.EspecialidadeUpdateDTO;
import br.com.fiap.medicconnect.model.Especialidade;
import br.com.fiap.medicconnect.service.EspecialidadeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/especialidades")
public class EspecialidadeController {

    private final EspecialidadeService service;

    public EspecialidadeController(EspecialidadeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Especialidade> listar(){ return service.listar(); }

    @GetMapping("/{id}")
    public Especialidade buscar(@PathVariable Long id){ return service.buscar(id); }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Especialidade criar(@RequestBody @Valid EspecialidadeCreateDTO dto){
        return service.criar(new Especialidade(null, dto.nome));
    }

    @PutMapping("/{id}")
    public Especialidade atualizar(@PathVariable Long id, @RequestBody @Valid EspecialidadeUpdateDTO dto){
        return service.atualizar(id, new Especialidade(id, dto.nome));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id){ service.remover(id); }
}
