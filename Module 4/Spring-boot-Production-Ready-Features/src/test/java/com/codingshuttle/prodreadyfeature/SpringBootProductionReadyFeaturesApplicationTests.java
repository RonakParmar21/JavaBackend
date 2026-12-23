package com.codingshuttle.prodreadyfeature;

import com.codingshuttle.prodreadyfeature.client.EmployeeClient;
import com.codingshuttle.prodreadyfeature.dto.EmployeeDTO;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SpringBootProductionReadyFeaturesApplicationTests {

	@Autowired
	private EmployeeClient employeeClient;

	@Test
	@Order(3)
	void getAllEmployees() {
		List<EmployeeDTO> employeeDTOList = employeeClient.getAllEmployees();
		System.out.println("Employee : " + employeeDTOList);
	}

	@Test
	@Order(2)
	void getEmployeeById() {
		EmployeeDTO employeeDTO = employeeClient.getEmployeeById(1L);
		System.out.println("Employee By ID" + employeeDTO);
	}

	@Test
	@Order(1)
	void createNewEmployeeTest() {
		EmployeeDTO employeeDTO = new EmployeeDTO(null, "Hiteshbhai", "hiteshbhai@gmail.com", 24, 5000.0, "USER", LocalDate.of(2020, 12,1), true);
		EmployeeDTO savedEmployeeDTO = employeeClient.createNewEmployee(employeeDTO);
		System.out.println("Saved employee : " + savedEmployeeDTO);
	}
}
