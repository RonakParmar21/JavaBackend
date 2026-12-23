package com.codingshuttle.prodreadyfeature.client.impl;

import com.codingshuttle.prodreadyfeature.advice.ApiResponse;
import com.codingshuttle.prodreadyfeature.client.EmployeeClient;
import com.codingshuttle.prodreadyfeature.dto.EmployeeDTO;
import com.codingshuttle.prodreadyfeature.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeClientImpl implements EmployeeClient {

    private final RestClient restClient;

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        try {
            ResponseEntity<ApiResponse<List<EmployeeDTO>>> employeeDTOList = restClient.get()
                    .uri("employees")
                    .retrieve()
                    .toEntity(new ParameterizedTypeReference<>() {
                    });
//                    .body(new ParameterizedTypeReference<>() {
//                    });

            return employeeDTOList.getBody().getData();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO getEmployeeById(Long employeeId) {
        try {
            ResponseEntity<ApiResponse<EmployeeDTO>> employeeResponse = restClient.get()
                    .uri("employees/{employeeId}", employeeId)
                    .retrieve()
                    .toEntity(new ParameterizedTypeReference<>() {
                    });
//                    .body(new ParameterizedTypeReference<>() {
//                    });

            return employeeResponse.getBody().getData();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO createNewEmployee(EmployeeDTO newEmployee) {
        try {

            ResponseEntity<ApiResponse<EmployeeDTO>> employeeDTOApiResponse = restClient.post()
                    .uri("employees")
                    .body(newEmployee)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        System.out.println("Error occurred: " + new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFoundException("Could not create employee.");
                    })
                    .toEntity(new ParameterizedTypeReference<>() {
                    });
            return employeeDTOApiResponse.getBody().getData();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
