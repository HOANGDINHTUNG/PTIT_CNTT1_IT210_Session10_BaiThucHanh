package com.re.manager_device.model;

import java.time.LocalDate;

public class BorrowRequest {
    private Long id;

    private Long deviceId;
    private String deviceName;

    private String studentName;
    private String studentCode;
    private String email;

    private Integer quantity;

    private LocalDate borrowDate;
    private LocalDate returnDate;

    private String reason;

    public BorrowRequest() {
    }

    public BorrowRequest(Long id, Long deviceId, String deviceName, String studentCode, String studentName, String email, Integer quantity, LocalDate borrowDate, LocalDate returnDate, String reason) {
        this.id = id;
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.studentCode = studentCode;
        this.studentName = studentName;
        this.email = email;
        this.quantity = quantity;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.reason = reason;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
