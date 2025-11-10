package br.com.fiap.medicconnect.api;

import br.com.fiap.medicconnect.dto.ConsultaCreateDTO;
import br.com.fiap.medicconnect.dto.ConsultaUpdateDTO;
import br.com.fiap.medicconnect.model.Consulta;
import br.com.fiap.medicconnect.service.ConsultaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaService service;

    public ConsultaController(ConsultaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Consulta> listar(){ return service.listar(); }

    @GetMapping("/{id}")
    public Consulta buscar(@PathVariable Long id){ return service.buscar(id); }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Consulta criar(@RequestBody @Valid ConsultaCreateDTO dto){
        return service.criar(new Consulta(null, dto.medicoId, dto.paciente, dto.data));
    }

    @PutMapping("/{id}")
    public Consulta atualizar(@PathVariable Long id, @RequestBody @Valid ConsultaUpdateDTO dto){
        return service.atualizar(id, new Consulta(id, dto.medicoId, dto.paciente, dto.data));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id){ service.remover(id); }
}
