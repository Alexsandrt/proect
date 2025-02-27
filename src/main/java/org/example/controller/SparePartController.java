package org.example.controller;

import com.example.demo.entity.SparePart;
import com.example.demo.repository.SparePartRepository;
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
@RequestMapping("/api/v1/spare-parts")
public class SparePartController {

    private final SparePartRepository sparePartRepository;

    public SparePartController(SparePartRepository sparePartRepository) {
        this.sparePartRepository = sparePartRepository;
    }

    @GetMapping
    public ResponseEntity<List<SparePart>> getAllSpareParts() {
        List<SparePart> parts = sparePartRepository.findAll();
        return new ResponseEntity<>(parts, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SparePart> getSparePartById(@PathVariable("id") Long id) {
        return sparePartRepository.findById(id)
                .map(sparePart -> new ResponseEntity<>(sparePart, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<SparePart> createSparePart(@RequestBody SparePart sparePart) {
        SparePart savedPart = sparePartRepository.save(sparePart);
        return new ResponseEntity<>(savedPart, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SparePart> updateSparePart(@PathVariable("id") Long id, @RequestBody SparePart updatedPart) {
        return sparePartRepository.findById(id)
                .map(sparePart -> {
                    sparePart.setPartName(updatedPart.getPartName());
                    sparePart.setPrice(updatedPart.getPrice());
                    SparePart updated = sparePartRepository.save(sparePart);
                    return new ResponseEntity<>(updated, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSparePart(@PathVariable("id") Long id) {
        return sparePartRepository.findById(id)
                .map(sparePart -> {
                    sparePartRepository.delete(sparePart);
                    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}

