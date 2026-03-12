package br.com.fiap.localtec.demo.controllers;

import br.com.fiap.localtec.demo.dtos.PessoaRequestDTO;
import br.com.fiap.localtec.demo.entities.Pessoa;
import br.com.fiap.localtec.demo.services.PessoaService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {
    private static final Logger logger = LoggerFactory.getLogger(VeiculoController.class);

    private final PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }


    @GetMapping
    public ResponseEntity<List<Pessoa>> findAll(@RequestParam("page") int page, @RequestParam("size") int size){
        logger.info("/pessoas");
        var pessoas = this. pessoaService.getAll(page,size);
        return ResponseEntity.ok(pessoas);
    }

    @GetMapping({"/{id}"})
    public ResponseEntity<Optional<Pessoa>> findById(@PathVariable("id") Long id){
        logger.info("/pessoas"+ id);
        var pessoas = this.pessoaService.getById(id);
        return ResponseEntity.ok(pessoas);
    }


    @PostMapping
    public ResponseEntity<Void> save(@RequestBody @Valid PessoaRequestDTO pessoa){
        logger.info("POST -> /pessoas");
        this.pessoaService.save(pessoa);
        return ResponseEntity.status(201).build();
    }

    @PutMapping({"/{id}"})
    public ResponseEntity<Void> update(@RequestBody @Valid PessoaRequestDTO pessoa, @PathVariable("id") Long id){
        logger.info("PUT -> /pessoas"+ id);
        this.pessoaService.update(pessoa, id);
        return ResponseEntity.status(204).build();
    }

    @DeleteMapping({"/{id}"})
    public ResponseEntity<Void> deleteById(@PathVariable("id") Long id){
        logger.info("DELETE -> /pessoas"+ id);
        this.pessoaService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
