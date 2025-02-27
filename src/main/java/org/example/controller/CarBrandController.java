package org.example.controller;

import com.example.demo.entity.CarBrand;
import com.example.demo.repository.CarBrandRepository;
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
@RequestMapping("/api/v1/car-brands")
public class CarBrandController {

    private final CarBrandRepository carBrandRepository;

    public CarBrandController(CarBrandRepository carBrandRepository) {
        this.carBrandRepository = carBrandRepository;
    }

    @GetMapping
    public ResponseEntity<List<CarBrand>> getAllCarBrands() {
        List<CarBrand> brands = carBrandRepository.findAll();
        return new ResponseEntity<>(brands, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarBrand> getCarBrandById(@PathVariable("id") Long id) {
        return carBrandRepository.findById(id)
                .map(carBrand -> new ResponseEntity<>(carBrand, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<CarBrand> createCarBrand(@RequestBody CarBrand carBrand) {
        CarBrand savedBrand = carBrandRepository.save(carBrand);
        return new ResponseEntity<>(savedBrand, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarBrand> updateCarBrand(@PathVariable("id") Long id, @RequestBody CarBrand updatedBrand) {
        return carBrandRepository.findById(id)
                .map(carBrand -> {
                    carBrand.setBrandName(updatedBrand.getBrandName());
                    CarBrand updated = carBrandRepository.save(carBrand);
                    return new ResponseEntity<>(updated, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCarBrand(@PathVariable("id") Long id) {
        return carBrandRepository.findById(id)
                .map(carBrand -> {
                    carBrandRepository.delete(carBrand);
                    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}

