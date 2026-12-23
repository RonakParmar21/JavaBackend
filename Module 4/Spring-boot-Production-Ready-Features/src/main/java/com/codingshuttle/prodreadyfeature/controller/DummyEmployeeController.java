package com.codingshuttle.prodreadyfeature.controller;

import com.codingshuttle.prodreadyfeature.client.EmployeeClient;
import com.codingshuttle.prodreadyfeature.dto.EmployeeDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/dummy-employee")
@RequiredArgsConstructor
public class DummyEmployeeController {
    private final EmployeeClient employeeClient;

    @PostMapping
    public ResponseEntity<EmployeeDTO> createNewEmployee(@RequestBody EmployeeDTO newEmployeeData) {
        return new ResponseEntity<>(employeeClient.createNewEmployee(newEmployeeData), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployee() {
        return ResponseEntity.ok(employeeClient.getAllEmployees());
    }

    @GetMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        return ResponseEntity.ok(employeeClient.getEmployeeById(id));
    }
}
