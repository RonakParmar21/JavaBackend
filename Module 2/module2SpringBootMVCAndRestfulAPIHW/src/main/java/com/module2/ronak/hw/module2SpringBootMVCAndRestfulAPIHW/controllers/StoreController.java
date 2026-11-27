package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.controllers;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.StoreDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services.StoreService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/stores")
public class StoreController {
    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @GetMapping(path = "/{storeId}")
    public ResponseEntity<StoreDTO> getStoreDetailsById(@PathVariable(name = "storeId") Long id) {
        return ResponseEntity.ok(storeService.getStoreById(id));
    }

    @GetMapping
    public ResponseEntity<List<StoreDTO>> getAllStoreDetails() {
        return ResponseEntity.ok(storeService.getAllStore());
    }

    @PostMapping
    public ResponseEntity<StoreDTO> createNewStore(@RequestBody @Valid StoreDTO inputStoreDetails) {
        return new ResponseEntity<>(storeService.createNewStore(inputStoreDetails), HttpStatus.CREATED);
    }

    @PutMapping(path = "/{storeId}")
    public ResponseEntity<StoreDTO> updateStoreById(@PathVariable(name = "storeId") Long id, @RequestBody @Valid StoreDTO inputStoreDetails) {
        return ResponseEntity.ok(storeService.updateStoreById(id, inputStoreDetails));
    }

    @DeleteMapping(path = "/{storeId}")
    public ResponseEntity<Void> deleteStoreById(@PathVariable(name = "storeId") Long id) {
        storeService.deleteStoreById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping(path = "/{storeId}")
    public ResponseEntity<StoreDTO> partialStoreUpdates(@PathVariable(name = "storeId") Long id, Map<String, Object> inputs) {
        return ResponseEntity.ok(storeService.partialUpdateStore(id, inputs));
    }
}
