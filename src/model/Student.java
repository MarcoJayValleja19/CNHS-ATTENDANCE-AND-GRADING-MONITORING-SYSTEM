/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Student {

    private int studentID;
    private String firstName;
    private String lastName;
    private int sectionID;

    public Student() {
    }

    public Student(int id, String first, String last) {
        this.studentID = id;
        this.firstName = first;
        this.lastName = last;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getSectionID() {
        return sectionID;
    }

    public void setSectionID(int sectionID) {
        this.sectionID = sectionID;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
    private int parentUserID;

    public int getParentUserID() {
        return parentUserID;
    }

    public void setParentUserID(int parentUserID) {
        this.parentUserID = parentUserID;
    }

}
