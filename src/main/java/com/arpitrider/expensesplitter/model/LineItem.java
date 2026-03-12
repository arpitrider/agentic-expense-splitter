package com.arpitrider.expensesplitter.model;

import java.math.BigDecimal;

public record LineItem(String description, BigDecimal amount, String category) {
}
