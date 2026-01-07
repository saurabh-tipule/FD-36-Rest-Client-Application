package com.cjc.app;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.cjc.app.model.Employee;

@SpringBootApplication
public class Application {

	@Bean
	public RestTemplate template() {
		return new RestTemplate();
	}

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);

		RestTemplate template = context.getBean(RestTemplate.class);

	}

	private static void UpdateData(RestTemplate template) {
		String url = "http://localhost:8080/api/v2/employees/{id}";

		Employee emp = new Employee();
		emp.setName("Saurabh");
		emp.setDesignation("Tester");
		emp.setAddress("Nagar");
		emp.setSalary(75000.0);

		Map<String, Integer> urivariables = new HashMap<String, Integer>();

		urivariables.put("id", 5);

		template.put(url, emp, urivariables);
	}

	private static void deleteRecord(RestTemplate template) {
		String url = "http://localhost:8080/api/v2/employees/{id}";

		Map<String, Integer> map = new HashMap<String, Integer>();

		map.put("id", 3);

		template.delete(url, map);
	}

	private static void postForEntity(RestTemplate template) {
		Employee emp = new Employee();
		emp.setName("Saurabh");
		emp.setDesignation("Tester");
		emp.setAddress("Mumbai");
		emp.setSalary(75000.0);

		String url = "http://localhost:8080/api/v2/employees";

		// Employee savedEmployee = template.postForObject(url, emp, Employee.class);
		// System.out.println(savedEmployee);

		ResponseEntity<Employee> responseEntity = template.postForEntity(url, emp, Employee.class);

		Employee savedEmployee = responseEntity.getBody();

		System.out.println(savedEmployee);
		System.out.println(responseEntity.getStatusCode());
		System.out.println(responseEntity.getStatusCodeValue());
	}

	private static void getEmployeeByUsingurivariables(RestTemplate template) {
		String url = "http://localhost:8080/api/v2/employees/{id}";

		Map<String, Integer> uriVariables = new HashMap<String, Integer>();

		uriVariables.put("id", 3);

		Employee employee = template.getForObject(url, Employee.class, uriVariables);

		System.out.println(employee);
	}

	private static void getDataUsingEntity(RestTemplate template) {
		String url = "http://localhost:8080/api/v2/employees/1";

		ResponseEntity<Employee> responseEntity = template.getForEntity(url, Employee.class);

		System.out.println(responseEntity.getBody());
		System.out.println(responseEntity.getStatusCode());
		System.out.println(responseEntity.getStatusCodeValue());
	}

	private static void getAllDataInEmployee(RestTemplate template) {
		String url = "http://localhost:8080/api/v2/employees";

		Employee[] emparray = template.getForObject(url, Employee[].class);

		for (Employee emp : emparray) {
			System.out.println(emp);
		}
	}

	private static void getSingleDataInEmployee(RestTemplate template) {
		String url = "http://localhost:8080/api/v2/employees/1";

		Employee employee = template.getForObject(url, Employee.class);

		System.out.println(employee);
	}

	private static void getSingleDataInString(RestTemplate template) {
		String url = "http://localhost:8080/api/v2/employees/3";

		String msg = template.getForObject(url, String.class);

		System.out.println(msg);
	}

	private static void getAllDataInString(RestTemplate template) {
		String url = "http://localhost:8080/api/v2/employees";

		String msg = template.getForObject(url, String.class);

		System.out.println(msg);
	}

}
