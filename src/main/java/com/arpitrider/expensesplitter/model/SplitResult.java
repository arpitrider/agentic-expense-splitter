package com.arpitrider.expensesplitter.model;

import java.util.List;

public record SplitResult(List<Allocation> allocations, String note) {
}
