package com.yfyy.jacoco.service;

import com.yfyy.jacoco.model.Order;
import com.yfyy.jacoco.model.User;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class MockDataService {

	private final List<User> users = List.of(
			new User(1L, "张三", "zhangsan@example.com", 28, "研发部"),
			new User(2L, "李四", "lisi@example.com", 32, "产品部"),
			new User(3L, "王五", "wangwu@example.com", 25, "测试部"),
			new User(4L, "赵六", "zhaoliu@example.com", 30, "运维部")
	);

	private final List<Order> orders = List.of(
			new Order(1001L, 1L, "MacBook Pro", new BigDecimal("12999.00"), "已完成"),
			new Order(1002L, 1L, "机械键盘", new BigDecimal("599.00"), "已发货"),
			new Order(1003L, 2L, "显示器", new BigDecimal("2499.00"), "待支付"),
			new Order(1004L, 3L, "测试工具套件", new BigDecimal("899.00"), "已完成"),
			new Order(1005L, 4L, "服务器扩容", new BigDecimal("5600.00"), "处理中")
	);

	public List<User> findAllUsers() {
		return users;
	}

	public Optional<User> findUserById(Long id) {
		return users.stream()
				.filter(user -> user.id().equals(id))
				.findFirst();
	}

	public List<User> findUsersByName(String name) {
		return users.stream()
				.filter(user -> user.name().contains(name))
				.toList();
	}

	public List<Order> findAllOrders() {
		return orders;
	}

	public List<Order> findOrdersByUserId(Long userId) {
		return orders.stream()
				.filter(order -> order.userId().equals(userId))
				.toList();
	}

	public Optional<Order> findOrderById(Long id) {
		return orders.stream()
				.filter(order -> order.id().equals(id))
				.findFirst();
	}
}
