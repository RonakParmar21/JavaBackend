package com.restapipractice.services;

import com.restapipractice.dto.LaptopDTO;

import java.util.List;
import java.util.Map;

public interface LaptopService {
    List<LaptopDTO> getAllLaptops();
    LaptopDTO getLaptopById(Long id);
    LaptopDTO createNewLaptop(LaptopDTO inputLaptop);
    void deleteLaptopById(Long id);
    LaptopDTO updateLaptopById(Long id, LaptopDTO newLaptopDetails);
    LaptopDTO partialUpdateLaptopById(Long id, Map<String, Object> newLaptopDetails);
}
