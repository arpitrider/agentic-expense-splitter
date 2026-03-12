package com.arpitrider.expensesplitter;

import com.arpitrider.expensesplitter.model.SplitRequest;
import com.arpitrider.expensesplitter.model.SplitResult;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/receipts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReceiptResource {

    @Inject
    ReceiptService receiptService;

    @POST
    @Path("/split")
    public SplitResult splitReceipt(SplitRequest request) {
        return receiptService.split(request);
    }
}
