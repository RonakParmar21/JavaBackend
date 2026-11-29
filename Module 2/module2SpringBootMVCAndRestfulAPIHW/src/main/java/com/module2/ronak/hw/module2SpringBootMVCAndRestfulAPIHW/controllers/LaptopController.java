package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.controllers;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.LaptopDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services.LaptopService;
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
    public ResponseEntity<List<LaptopDTO>> getAllLaptop() {
        return ResponseEntity.ok(laptopService.getAllLaptop());
    }

    @GetMapping(path = "/{laptopId}")
    public ResponseEntity<LaptopDTO> getLaptopById(@PathVariable(name = "laptopId") Long id) {
        return ResponseEntity.ok(laptopService.getLaptopById(id));
    }

    @PostMapping
    public ResponseEntity<LaptopDTO> createNewLaptop(@RequestBody @Valid LaptopDTO inputLaptop) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(laptopService.createNewLaptop(inputLaptop));
    }

    @DeleteMapping(path = "/{laptopId}")
    public ResponseEntity<Void> deleteLaptopById(@PathVariable(name = "laptopId") Long id) {
        laptopService.deleteLaptopById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{laptopId}")
    public ResponseEntity<LaptopDTO> updateExistingLaptop(@RequestBody @Valid LaptopDTO inputLaptop, @PathVariable(name = "laptopId") Long id) {
        return ResponseEntity.ok(laptopService.updateLaptopById(id, inputLaptop));
    }

    @PatchMapping(path = "/{laptopId}")
    public ResponseEntity<LaptopDTO> partialUpdateLaptop(@RequestBody Map<String, Object> inputs, @PathVariable(name = "laptopId") Long id) {
        return ResponseEntity.ok(laptopService.partialLaptopUpdateById(id, inputs));
    }
}
