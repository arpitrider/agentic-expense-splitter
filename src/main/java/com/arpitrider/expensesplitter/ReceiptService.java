package com.arpitrider.expensesplitter;

import com.arpitrider.expensesplitter.model.Allocation;
import com.arpitrider.expensesplitter.model.LineItem;
import com.arpitrider.expensesplitter.model.SplitRequest;
import com.arpitrider.expensesplitter.model.SplitResult;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class ReceiptService {

    public SplitResult split(SplitRequest request) {
        int participantCount = request.participants().size();
        if (participantCount == 0) {
            return new SplitResult(List.of(), "No participants provided.");
        }

        BigDecimal total = request.total();
        BigDecimal perPerson = total.divide(BigDecimal.valueOf(participantCount), 2, BigDecimal.ROUND_HALF_UP);

        List<Allocation> allocations = new ArrayList<>();
        for (String participant : request.participants()) {
            allocations.add(new Allocation(participant, perPerson, List.of()));
        }

        String note = request.items().isEmpty() ? "Split evenly." : "Split evenly; itemization ignored in MVP.";
        return new SplitResult(allocations, note);
    }
}
