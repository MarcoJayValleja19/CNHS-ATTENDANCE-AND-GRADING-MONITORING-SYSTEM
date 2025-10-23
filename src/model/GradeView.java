/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class GradeView {
    private int subjectId;
    private String subjectName;
    private Double q1;
    private Double q2;
    private Double q3;
    private Double q4;
    private Double average;
    private String remarks;

    public GradeView(int subjectId, String subjectName,
                     Double q1, Double q2, Double q3, Double q4,
                     Double average, String remarks) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.q1 = q1;
        this.q2 = q2;
        this.q3 = q3;
        this.q4 = q4;
        this.average = average;
        this.remarks = remarks;
    }

    public int getSubjectId() { return subjectId; }
    public String getSubjectName() { return subjectName; }
    public Double getQ1() { return q1; }
    public Double getQ2() { return q2; }
    public Double getQ3() { return q3; }
    public Double getQ4() { return q4; }
    public Double getAverage() { return average; }
    public String getRemarks() { return remarks; }
}
