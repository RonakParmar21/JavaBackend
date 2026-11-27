package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.StoreDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.StoreEntity;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.exceptions.ResourceNotFoundException;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories.StoreRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StoreService {

    private final ModelMapper modelMapper;
    private final StoreRepository storeRepository;

    public StoreService(ModelMapper modelMapper, StoreRepository storeRepository) {
        this.modelMapper = modelMapper;
        this.storeRepository = storeRepository;
    }

    public StoreDTO getStoreById(Long id) {
        return storeRepository.findById(id)
                .map(storeEntity -> modelMapper.map(storeEntity, StoreDTO.class))
                .orElseThrow(() -> new ResourceNotFoundException("Store ID : " + id + " does not exists."));
    }

    public List<StoreDTO> getAllStore() {
        return storeRepository.findAll()
                .stream().map(storeEntity -> modelMapper.map(storeEntity, StoreDTO.class))
                .collect(Collectors.toList());
    }

    public StoreDTO createNewStore(StoreDTO inputStore) {
        StoreEntity toSaveStore = modelMapper.map(inputStore, StoreEntity.class);
        toSaveStore.setId(null);
        StoreEntity savedStore = storeRepository.save(toSaveStore);
        return modelMapper.map(savedStore, StoreDTO.class);
    }

    public void deleteStoreById(Long id) {
        boolean exists = storeRepository.existsById(id);
        if (!exists) throw new ResourceNotFoundException("Store does not exists with id : " + id);
        storeRepository.deleteById(id);
    }

    public StoreDTO updateStoreById(Long id, StoreDTO inputStore) {
        StoreEntity existingStore = storeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Store id: " + id + " does not exists."));

        inputStore.setId(id);
        modelMapper.map(inputStore, existingStore);

        StoreEntity saveStore = storeRepository.save(existingStore);
        return modelMapper.map(saveStore, StoreDTO.class);
    }

    public StoreDTO partialUpdateStore(Long id, Map<String, Object> inputs) {
        StoreEntity existingStore = storeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Store id: " + id + " does not exists."));

        inputs.forEach((field, val) -> {
            switch (field){
                case "storeName" -> existingStore.setStoreName((String) val);
                case "storeEmail" -> existingStore.setStoreEmail((String) val);
                case "staffNo" -> existingStore.setStaffNo((Integer) val);
                case "city" -> existingStore.setCity((String) val);
            }
        });

        StoreEntity savedStore = storeRepository.save(existingStore);
        return modelMapper.map(savedStore, StoreDTO.class);
    }
}
