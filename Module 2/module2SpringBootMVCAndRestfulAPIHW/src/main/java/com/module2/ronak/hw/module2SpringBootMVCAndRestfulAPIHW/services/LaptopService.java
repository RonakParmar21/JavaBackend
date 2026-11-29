package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.LaptopDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.LaptopEntity;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.exceptions.ResourceNotFoundException;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories.LaptopRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class LaptopService {
    private final ModelMapper modelMapper;
    private final LaptopRepository laptopRepository;

    public LaptopService(ModelMapper modelMapper, LaptopRepository laptopRepository) {
        this.modelMapper = modelMapper;
        this.laptopRepository = laptopRepository;
    }

    public List<LaptopDTO> getAllLaptop() {
        return laptopRepository.findAll()
                .stream()
                .map(laptopEntity -> modelMapper.map(laptopEntity, LaptopDTO.class))
                .collect(Collectors.toList());
    }

    public LaptopDTO getLaptopById(Long id) {
        return laptopRepository.findById(id)
                .map(laptopEntity -> modelMapper.map(laptopEntity, LaptopDTO.class))
                .orElseThrow(() -> new ResourceNotFoundException("Laptop not found with id: " + id));
    }

    public LaptopDTO createNewLaptop(LaptopDTO newLaptop) {
        LaptopEntity toSaveLaptop = modelMapper.map(newLaptop, LaptopEntity.class);
        toSaveLaptop.setId(null);
        LaptopEntity savedLaptop = laptopRepository.save(toSaveLaptop);
        return modelMapper.map(savedLaptop, LaptopDTO.class);
    }

    public void deleteLaptopById(Long id) {
        boolean isExists = laptopRepository.existsById(id);
        if (!isExists) throw new ResourceNotFoundException("Laptop not found with id: " + id);
        laptopRepository.deleteById(id);
    }

    public LaptopDTO updateLaptopById(Long id, LaptopDTO newLaptopDetails) {
        LaptopEntity existingLaptop = laptopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laptop not found with id: " + id));
        newLaptopDetails.setId(existingLaptop.getId());

        modelMapper.map(newLaptopDetails, existingLaptop);
        LaptopEntity savedLaptop = laptopRepository.save(existingLaptop);

        return modelMapper.map(savedLaptop, LaptopDTO.class);
    }

    public LaptopDTO partialLaptopUpdateById(Long id, Map<String, Object> newLaptopDetails) {
        LaptopEntity existingLaptop = laptopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laptop not found with id: " + id));

        newLaptopDetails.forEach((field, val) -> {
            switch (field) {
                case "brand" -> existingLaptop.setBrand((String) val);
                case "modelName" -> existingLaptop.setModelName((String) val);
                case "processor" -> existingLaptop.setProcessor((String) val);
                case "ramSize" -> existingLaptop.setRamSize((Integer) val);
                case "storageSize" -> existingLaptop.setStorageSize((Integer) val);
                case "storageType" -> existingLaptop.setStorageType((String) val);
                case "screenSize" -> existingLaptop.setScreenSize((Double) val);
                case "operatingSystem" -> existingLaptop.setOperatingSystem((String) val);
                case "graphicsCard" -> existingLaptop.setGraphicsCard((String) val);
                case "batteryCapacity" -> existingLaptop.setBatteryCapacity((Integer) val);
                case "weight" -> existingLaptop.setWeight((Double) val);
                case "color" -> existingLaptop.setColor((String) val);
                case "price" -> existingLaptop.setPrice((BigDecimal) val);
                case "stockQuantity" -> existingLaptop.setStockQuantity((Integer) val);
                case "releaseDate" -> existingLaptop.setReleaseDate((LocalDate) val);
                case "warrantyMonth" -> existingLaptop.setWarrantyMonth((Integer) val);
                case "isAvailable" -> existingLaptop.setIsAvailable((Boolean) val);
                default -> {}
            }
        });

        LaptopEntity savedLaptop = laptopRepository.save(existingLaptop);
        return modelMapper.map(savedLaptop, LaptopDTO.class);
    }
}
