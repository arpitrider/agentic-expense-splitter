package com.arpitrider.expensesplitter.model;

import java.math.BigDecimal;
import java.util.List;

public record SplitRequest(List<String> participants, List<LineItem> items, BigDecimal total) {
}
