package org.example.controller;

import com.example.demo.entity.Warehoused;
import com.example.demo.repository.WarehousedRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/warehoused")
public class WarehousedController {

    private final WarehousedRepository warehousedRepository;

    public WarehousedController(WarehousedRepository warehousedRepository) {
        this.warehousedRepository = warehousedRepository;
    }

    @GetMapping
    public ResponseEntity<List<Warehoused>> getAllWarehoused() {
        List<Warehoused> items = warehousedRepository.findAll();
        return new ResponseEntity<>(items, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehoused> getWarehousedById(@PathVariable("id") Long id) {
        return warehousedRepository.findById(id)
                .map(warehoused -> new ResponseEntity<>(warehoused, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Warehoused> createWarehoused(@RequestBody Warehoused warehoused) {
        Warehoused savedItem = warehousedRepository.save(warehoused);
        return new ResponseEntity<>(savedItem, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehoused> updateWarehoused(@PathVariable("id") Long id, @RequestBody Warehoused updatedItem) {
        return warehousedRepository.findById(id)
                .map(warehoused -> {
                    warehoused.setQuantity(updatedItem.getQuantity());
                    Warehoused updated = warehousedRepository.save(warehoused);
                    return new ResponseEntity<>(updated, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteWarehoused(@PathVariable("id") Long id) {
        return warehousedRepository.findById(id)
                .map(warehoused -> {
                    warehousedRepository.delete(warehoused);
                    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}

