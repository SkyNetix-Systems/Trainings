package com.app.hrmcpserver.dto;

public record LeaveBalanceResponse(
        String employeeId,
        String leaveType,
        int remainingLeaves
) {
}
