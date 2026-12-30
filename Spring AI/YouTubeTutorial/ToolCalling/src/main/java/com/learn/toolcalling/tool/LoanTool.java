package com.learn.toolcalling.tool;

import com.learn.toolcalling.dto.LoanStatusResponse;
import com.learn.toolcalling.service.LoanService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class LoanTool {

    private final LoanService loanService;
    private static final Logger log =
            LoggerFactory.getLogger(LoanTool.class);

    public LoanTool(LoanService loanService) {
        this.loanService = loanService;
    }

    @Tool(description = "Get current loan application status using loan application id")
    public LoanStatusResponse getLoanStatus (
            @ToolParam(description = "Loan application id") String applicationId
    ) {

        log.info("Tool selected by model");
        log.info(" applicationId={}", applicationId);

        return loanService.getLoanStatus(applicationId);

    }
}
