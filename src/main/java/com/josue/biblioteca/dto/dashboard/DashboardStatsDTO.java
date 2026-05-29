package com.josue.biblioteca.dto.dashboard;

import lombok.Data;

@Data
public class DashboardStatsDTO {

    private long totalBooks;
    private long totalStudents;
    private long totalUsers;
    private long activeLoans;
    private long overdueLoans;
    private long pendingFines;

}