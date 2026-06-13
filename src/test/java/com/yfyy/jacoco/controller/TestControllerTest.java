package com.yfyy.jacoco.controller;

import com.yfyy.jacoco.model.Order;
import com.yfyy.jacoco.model.User;
import com.yfyy.jacoco.service.MockDataService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TestController.class)
class TestControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private MockDataService mockDataService;

	@Test
	void listUsers_shouldReturnUsers() throws Exception {
		when(mockDataService.findAllUsers()).thenReturn(
				List.of(new User(1L, "张三", "zhangsan@example.com", 28, "研发部"))
		);

		mockMvc.perform(get("/api/test/users"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].name").value("张三"));
	}

	@Test
	void getUserById_shouldReturnUserWhenExists() throws Exception {
		when(mockDataService.findUserById(1L))
				.thenReturn(Optional.of(new User(1L, "张三", "zhangsan@example.com", 28, "研发部")));

		mockMvc.perform(get("/api/test/users/1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1));
	}

	@Test
	void getUserById_shouldReturnNotFoundWhenMissing() throws Exception {
		when(mockDataService.findUserById(99L)).thenReturn(Optional.empty());

		mockMvc.perform(get("/api/test/users/99"))
				.andExpect(status().isNotFound());
	}

	@Test
	void listOrders_shouldReturnOrders() throws Exception {
		when(mockDataService.findAllOrders()).thenReturn(
				List.of(new Order(1001L, 1L, "MacBook Pro", new BigDecimal("12999.00"), "已完成"))
		);

		mockMvc.perform(get("/api/test/orders"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].productName").value("MacBook Pro"));
	}

	@Test
	void health_shouldReturnOk() throws Exception {
		mockMvc.perform(get("/api/test/health"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status").value("ok"));
	}
}
