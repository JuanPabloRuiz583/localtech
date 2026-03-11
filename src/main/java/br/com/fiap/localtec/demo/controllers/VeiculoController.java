package br.com.fiap.localtec.demo.controllers;


import br.com.fiap.localtec.demo.entities.Veiculo;
import br.com.fiap.localtec.demo.services.VeiculoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private static final Logger logger = LoggerFactory.getLogger(VeiculoController.class);

    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }


    @GetMapping
    public ResponseEntity<List<Veiculo>> findAll(@RequestParam("page") int page, @RequestParam("size") int size){
 logger.info("/veiculos");
 var veiculos = this. veiculoService.getAll(page,size);
        return ResponseEntity.ok(veiculos);
    }

    @GetMapping({"/{id}"})
    public ResponseEntity<Optional<Veiculo>> findById(@PathVariable("id") Long id){
        logger.info("/veiculos"+ id);
        var veiculo = this.veiculoService.getById(id);
        return ResponseEntity.ok(veiculo);
    }


    @PostMapping
    public ResponseEntity<Void> save(@RequestBody Veiculo veiculo){
        logger.info("POST -> /veiculos");
        this.veiculoService.save(veiculo);
        return ResponseEntity.status(201).build();
    }

    @PutMapping({"/{id}"})
    public ResponseEntity<Void> update(@RequestBody Veiculo veiculo, @PathVariable("id") Long id){
        logger.info("PUT -> /veiculos"+ id);
        this.veiculoService.update(veiculo, id);
        return ResponseEntity.status(204).build();
    }

    @DeleteMapping({"/{id}"})
    public ResponseEntity<Void> deleteById(@PathVariable("id") Long id){
        logger.info("DELETE -> /veiculos"+ id);
        this.veiculoService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
