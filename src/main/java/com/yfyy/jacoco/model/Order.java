package com.yfyy.jacoco.model;

import java.math.BigDecimal;

public record Order(Long id, Long userId, String productName, BigDecimal amount, String status) {
}
