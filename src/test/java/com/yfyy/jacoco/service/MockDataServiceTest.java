package com.yfyy.jacoco.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MockDataServiceTest {

	private MockDataService mockDataService;

	@BeforeEach
	void setUp() {
		mockDataService = new MockDataService();
	}

	@Test
	void findAllUsers_shouldReturnAllMockUsers() {
		assertThat(mockDataService.findAllUsers()).hasSize(4);
	}

	@Test
	void findUserById_shouldReturnUserWhenExists() {
		assertThat(mockDataService.findUserById(1L))
				.isPresent()
				.get()
				.satisfies(user -> assertThat(user.name()).isEqualTo("张三"));
	}

	@Test
	void findUserById_shouldReturnEmptyWhenNotExists() {
		assertThat(mockDataService.findUserById(99L)).isEmpty();
	}

	@Test
	void findUsersByName_shouldReturnMatchedUsers() {
		assertThat(mockDataService.findUsersByName("张")).hasSize(1);
	}

	@Test
	void findAllOrders_shouldReturnAllMockOrders() {
		assertThat(mockDataService.findAllOrders()).hasSize(5);
	}

	@Test
	void findOrdersByUserId_shouldReturnUserOrders() {
		assertThat(mockDataService.findOrdersByUserId(1L)).hasSize(2);
	}

	@Test
	void findOrderById_shouldReturnOrderWhenExists() {
		assertThat(mockDataService.findOrderById(1001L))
				.isPresent()
				.get()
				.satisfies(order -> assertThat(order.productName()).isEqualTo("MacBook Pro"));
	}

	@Test
	void findOrderById_shouldReturnEmptyWhenNotExists() {
		assertThat(mockDataService.findOrderById(9999L)).isEmpty();
	}
}
