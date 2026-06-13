package com.yfyy.jacoco.controller;

import com.yfyy.jacoco.model.Order;
import com.yfyy.jacoco.model.User;
import com.yfyy.jacoco.service.MockDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController {

	private final MockDataService mockDataService;

	public TestController(MockDataService mockDataService) {
		this.mockDataService = mockDataService;
	}

	@GetMapping("/users")
	public List<User> listUsers() {
		return mockDataService.findAllUsers();
	}

	@GetMapping("/users/{id}")
	public ResponseEntity<User> getUserById(@PathVariable Long id) {
		return mockDataService.findUserById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/users/search")
	public List<User> searchUsers(@RequestParam String name) {
		return mockDataService.findUsersByName(name);
	}

	@GetMapping("/orders")
	public List<Order> listOrders() {
		return mockDataService.findAllOrders();
	}

	@GetMapping("/orders/{id}")
	public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
		return mockDataService.findOrderById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/orders/user/{userId}")
	public List<Order> getOrdersByUserId(@PathVariable Long userId) {
		return mockDataService.findOrdersByUserId(userId);
	}

	@GetMapping("/health")
	public Map<String, String> health() {
		return Map.of("status", "ok", "message", "测试接口运行正常");
	}
}
