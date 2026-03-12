package br.com.fiap.localtec.demo.controllers;

import br.com.fiap.localtec.demo.dtos.AluguelRequestDTO;
import br.com.fiap.localtec.demo.entities.Aluguel;
import br.com.fiap.localtec.demo.entities.Pessoa;
import br.com.fiap.localtec.demo.services.AluguelService;
import br.com.fiap.localtec.demo.services.PessoaService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/alugueis")
public class AluguelController {
    private static final Logger logger = LoggerFactory.getLogger(VeiculoController.class);

    private final AluguelService aluguelService;

    public AluguelController(AluguelService aluguelService) {
        this.aluguelService = aluguelService;
    }


    @GetMapping
    public ResponseEntity<List<Aluguel>> findAll(@RequestParam("page") int page, @RequestParam("size") int size){
        logger.info("/alugueis");
        var alugueis = this. aluguelService.getAll(page,size);
        return ResponseEntity.ok(alugueis);
    }

    @GetMapping({"/{id}"})
    public ResponseEntity<Optional<Aluguel>> findById(@PathVariable("id") Long id){
        logger.info("/alugueis"+ id);
        var alugueis = this.aluguelService.getById(id);
        return ResponseEntity.ok(alugueis);
    }


    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody AluguelRequestDTO aluguel){
        logger.info("POST -> /alugueis");
        this.aluguelService.save(aluguel);
        return ResponseEntity.status(201).build();
    }

    @PutMapping({"/{id}"})
    public ResponseEntity<Void> update(@Valid @RequestBody AluguelRequestDTO aluguel, @PathVariable("id") Long id){
        logger.info("PUT -> /alugueis"+ id);
        this.aluguelService.update(aluguel, id);
        return ResponseEntity.status(204).build();
    }

    @DeleteMapping({"/{id}"})
    public ResponseEntity<Void> deleteById(@PathVariable("id") Long id){
        logger.info("DELETE -> /alugueis"+ id);
        this.aluguelService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
