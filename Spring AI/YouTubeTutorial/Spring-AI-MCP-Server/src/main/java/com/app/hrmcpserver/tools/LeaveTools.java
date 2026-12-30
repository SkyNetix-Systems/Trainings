package com.app.hrmcpserver.tools;

import com.app.hrmcpserver.dto.LeaveApplicationResult;
import com.app.hrmcpserver.dto.LeaveBalanceResponse;
import com.app.hrmcpserver.service.LeaveService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class LeaveTools {

    private static final Logger log =
            LoggerFactory.getLogger(LeaveTools.class);

    private final LeaveService leaveService;

    public LeaveTools(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @McpTool(
            name="get_remaining_casual_leaves",
            description = """
                    Get the number of remaining casual leaves for an employee. 
                    Use this tool when the user asks about their current casual leave balance. 
                    An employee ID is required.
                    """
    )
    public LeaveBalanceResponse getRemainingCasualLeaves(
            @McpToolParam(
                    description = "unique employee Id, for example EMP 101",
                    required = true
            )
            String employeeId
    ) {

        log.info(""" 
               ============ MCP SERVER TOOL CALLED =============
                Tool: get_remaining_casual_leaves Employee ID: {}
                """, employeeId );

        int remainingLeaves = leaveService.getRemainingCasualLeaves(employeeId);

        return new LeaveBalanceResponse(
                employeeId,
                "CASUAL_LEAVE",
                remainingLeaves
        );

    }

    @McpTool(
            name = "apply_leave",
            description = """
                    Submit a leave request for an employee.
                    Use this tool only when the user explicitly asks to apply or submit leave.
                    """
    )
    public LeaveApplicationResult applyLeave(
            @McpToolParam( description = "Unique employee ID, for example EMP101",
                    required = true )
            String employeeId,

            @McpToolParam( description =
                    """ 
                        Type of leave. Supported examples are CASUAL_LEAVE, 
                        SICK_LEAVE and EARNED_LEAVE 
                        """, required = true )
             String leaveType,

            @McpToolParam( description = "Leave start date in yyyy-MM-dd format", required = true )
            LocalDate startDate,
            @McpToolParam( description = "Leave end date in yyyy-MM-dd format", required = true )
            LocalDate endDate,
            @McpToolParam( description = "Reason for requesting leave", required = true )
            String reason
    ) {

        log.info(""" 
               ============ MCP SERVER TOOL CALLED =============
                Tool: apply_leave Employee ID: {}
                """, employeeId );
        return leaveService.applyLeave( employeeId, leaveType, startDate, endDate, reason );
    }

}
