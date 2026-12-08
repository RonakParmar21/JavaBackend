package com.restapipractice.services.Impl;

import com.restapipractice.dto.LaptopDTO;
import com.restapipractice.entities.LaptopEntity;
import com.restapipractice.exceptions.ResourceNotFoundException;
import com.restapipractice.repositories.LaptopRepository;
import com.restapipractice.services.LaptopService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class LaptopServiceImpl implements LaptopService {
    private final LaptopRepository laptopRepository;
    private final ModelMapper modelMapper;

    public LaptopServiceImpl(ModelMapper modelMapper, LaptopRepository laptopRepository) {
        this.modelMapper = modelMapper;
        this.laptopRepository = laptopRepository;
    }

    @Override
    public List<LaptopDTO> getAllLaptops() {
        return laptopRepository.findAll()
                .stream()
                .map(laptopEntity -> modelMapper.map(laptopEntity, LaptopDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public LaptopDTO getLaptopById(Long id) {
        return laptopRepository.findById(id)
                .map(laptopEntity -> modelMapper.map(laptopEntity, LaptopDTO.class))
                .orElseThrow(() -> new ResourceNotFoundException("Laptop not found with id: " + id));
    }

    @Override
    public LaptopDTO createNewLaptop(LaptopDTO inputLaptop) {
        LaptopEntity toSaveLaptop = modelMapper.map(inputLaptop, LaptopEntity.class);
        toSaveLaptop.setId(null);
        LaptopEntity savedLaptop = laptopRepository.save(toSaveLaptop);
        return modelMapper.map(savedLaptop, LaptopDTO.class);
    }

    @Override
    public void deleteLaptopById(Long id) {
        boolean isExists = laptopRepository.existsById(id);
        if (!isExists) throw new ResourceNotFoundException("Laptop is not found with id: " + id);
        laptopRepository.deleteById(id);
    }

    @Override
    public LaptopDTO updateLaptopById(Long id, LaptopDTO newLaptopDetails) {
        LaptopEntity existingLaptopDetails = laptopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laptop not found with id: " + id));

        newLaptopDetails.setId(existingLaptopDetails.getId());
        modelMapper.map(newLaptopDetails, existingLaptopDetails);
        LaptopEntity savedLaptop = laptopRepository.save(existingLaptopDetails);

        return modelMapper.map(savedLaptop, LaptopDTO.class);
    }

//    @Override
//    public LaptopDTO partialUpdateLaptopById(Long id, Map<String, Object> newLaptopDetails) {
//        LaptopEntity existingLaptopDetails = laptopRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Laptop not found with id: " + id));
//
//        newLaptopDetails.forEach((field, val) -> {
//            switch (field) {
//                case "brand" -> existingLaptopDetails.setBrand((String) val);
//                case "modelName" -> existingLaptopDetails.setModelName((String) val);
//                case "processor" -> existingLaptopDetails.setProcessor((String) val);
//                case "ramSize" -> existingLaptopDetails.setRamSize((Integer) val);
//                case "storageSize" -> existingLaptopDetails.setStorageSize((Integer) val);
//                case "storageType" -> existingLaptopDetails.setStorageType((String) val);
//                case "screenSize" -> existingLaptopDetails.setScreenSize((Double) val);
//                case "operatingSystem" -> existingLaptopDetails.setOperatingSystem((String) val);
//                case "graphicsCard" -> existingLaptopDetails.setGraphicsCard((String) val);
//                case "batteryCapacity" -> existingLaptopDetails.setBatteryCapacity((Integer) val);
//                case "weight" -> existingLaptopDetails.setWeight((Double) val);
//                case "color" -> existingLaptopDetails.setColor((String) val);
//                case "price" -> existingLaptopDetails.setPrice((BigDecimal) val);
//                case "stockQuantity" -> existingLaptopDetails.setStockQuantity((Integer) val);
//                case "releaseDate" -> existingLaptopDetails.setReleaseDate((LocalDate) val);
//                case "warrantyMonth" -> existingLaptopDetails.setWarrantyMonth((Integer) val);
//                case "isAvailable" -> existingLaptopDetails.setIsAvailable((Boolean) val);
//                default -> {}
//            }
//        });
//
//        LaptopEntity savedLaptop = laptopRepository.save(existingLaptopDetails);
//        return modelMapper.map(savedLaptop, LaptopDTO.class);
//    }

    @Override
    public LaptopDTO partialUpdateLaptopById(Long id, Map<String, Object> newLaptopDetails) {
        LaptopEntity existingLaptopDetails = laptopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laptop not found with id: " + id));

        newLaptopDetails.forEach((field, val) -> {
            if (val == null) return;

            switch (field) {
                case "brand" -> existingLaptopDetails.setBrand(val.toString());
                case "modelName" -> existingLaptopDetails.setModelName(val.toString());
                case "processor" -> existingLaptopDetails.setProcessor(val.toString());
                case "ramSize" -> existingLaptopDetails.setRamSize(((Number) val).intValue());
                case "storageSize" -> existingLaptopDetails.setStorageSize(((Number) val).intValue());
                case "storageType" -> existingLaptopDetails.setStorageType(val.toString());
                case "screenSize" -> existingLaptopDetails.setScreenSize(((Number) val).doubleValue());
                case "operatingSystem" -> existingLaptopDetails.setOperatingSystem(val.toString());
                case "graphicsCard" -> existingLaptopDetails.setGraphicsCard(val.toString());
                case "batteryCapacity" -> existingLaptopDetails.setBatteryCapacity(((Number) val).intValue());
                case "weight" -> existingLaptopDetails.setWeight(((Number) val).doubleValue());
                case "color" -> existingLaptopDetails.setColor(val.toString());
                case "price" -> existingLaptopDetails.setPrice(new BigDecimal(val.toString()));
                case "stockQuantity" -> existingLaptopDetails.setStockQuantity(((Number) val).intValue());
                case "releaseDate" -> existingLaptopDetails.setReleaseDate(LocalDate.parse(val.toString()));
                case "warrantyMonth" -> existingLaptopDetails.setWarrantyMonth(((Number) val).intValue());
                case "isAvailable" -> existingLaptopDetails.setIsAvailable((Boolean) val);
                default -> {}
            }
        });

        LaptopEntity savedLaptop = laptopRepository.save(existingLaptopDetails);
        return modelMapper.map(savedLaptop, LaptopDTO.class);
    }
}
