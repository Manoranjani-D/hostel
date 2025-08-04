package com.hostel.model;

import java.sql.Timestamp;

public class Student {

    private String fullName;
    private String rollNumber;
    private String gender;
    private String contact;
    private String email;
    private String roomNumber;
    private String guardianName;
    private String guardianContact;

    private int departmentId;
    private String department; // For JOIN result

    private int hostelId;
    private String hostel;

    private int yearId;
    private String year;

    private int foodId;
    private String food;

    private Timestamp checkIn;
    private Timestamp checkOut; 
    private int studentId; // ✅ Add this if missing

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }


    // === Getters and Setters ===

    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRollNumber() {
        return rollNumber;
    }
    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getContact() {
        return contact;
    }
    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getRoomNumber() {
        return roomNumber;
    }
    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getGuardianName() {
        return guardianName;
    }
    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }

    public String getGuardianContact() {
        return guardianContact;
    }
    public void setGuardianContact(String guardianContact) {
        this.guardianContact = guardianContact;
    }

    public int getDepartmentId() {
        return departmentId;
    }
    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

    public int getHostelId() {
        return hostelId;
    }
    public void setHostelId(int hostelId) {
        this.hostelId = hostelId;
    }

    public String getHostel() {
        return hostel;
    }
    public void setHostel(String hostel) {
        this.hostel = hostel;
    }

    public int getYearId() {
        return yearId;
    }
    public void setYearId(int yearId) {
        this.yearId = yearId;
    }

    public String getYear() {
        return year;
    }
    public void setYear(String year) {
        this.year = year;
    }

    public int getFoodId() {
        return foodId;
    }
    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public String getFood() {
        return food;
    }
    public void setFood(String food) {
        this.food = food;
    }

    public Timestamp getCheckIn() {
        return checkIn;
    }
    public void setCheckIn(Timestamp checkIn) {
        this.checkIn = checkIn;
    }

    public Timestamp getCheckOut() {
        return checkOut;
    }
    public void setCheckOut(Timestamp checkOut) {
        this.checkOut = checkOut;
    }
}
