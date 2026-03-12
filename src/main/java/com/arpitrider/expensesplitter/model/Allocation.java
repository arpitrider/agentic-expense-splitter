package com.arpitrider.expensesplitter.model;

import java.math.BigDecimal;
import java.util.List;

public record Allocation(String participant, BigDecimal amount, List<LineItem> items) {
}
