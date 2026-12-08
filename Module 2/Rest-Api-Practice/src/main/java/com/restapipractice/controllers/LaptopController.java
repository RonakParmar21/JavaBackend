package com.restapipractice.controllers;

import com.restapipractice.dto.LaptopDTO;
import com.restapipractice.services.LaptopService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/api/v1/laptops")
public class LaptopController {
    private final LaptopService laptopService;

    public LaptopController(LaptopService laptopService) {
        this.laptopService = laptopService;
    }

    @GetMapping
    public ResponseEntity<List<LaptopDTO>> getAllLaptops() {
        return ResponseEntity.ok(laptopService.getAllLaptops());
    }

    @GetMapping(path = "/{laptopId}")
    public ResponseEntity<LaptopDTO> getLaptopById(@PathVariable(name = "laptopId") Long id) {
        return ResponseEntity.ok(laptopService.getLaptopById(id));
    }

    @PostMapping
    public ResponseEntity<LaptopDTO> createNewLaptop(@RequestBody @Valid LaptopDTO laptopDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(laptopService.createNewLaptop(laptopDTO));
    }

    @DeleteMapping(path = "/{laptopId}")
    public ResponseEntity<Void> deleteLaptopById(@PathVariable(name = "laptopId") Long id) {
        laptopService.deleteLaptopById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{laptopId}")
    public ResponseEntity<LaptopDTO> updateLaptopById(@PathVariable(name = "laptopId") Long id, @RequestBody @Valid LaptopDTO laptopDTO) {
        return ResponseEntity.ok(laptopService.updateLaptopById(id, laptopDTO));
    }

    @PatchMapping(path = "/{laptopId}")
    public ResponseEntity<LaptopDTO> partialUpdateLaptop(
            @PathVariable(name = "laptopId") Long id,
            @RequestBody Map<String, Object> inputs) {
        return ResponseEntity.ok(laptopService.partialUpdateLaptopById(id, inputs));
    }
}
