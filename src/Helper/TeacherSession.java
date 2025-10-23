/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Helper;

public class TeacherSession {
    private static int teacherID;

    public static void setTeacherID(int id) {
        teacherID = id;
    }

    public static int getTeacherID() {
        return teacherID;
    }

    public static void clearSession() {
        teacherID = 0;
    }
}

