/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Helper;

public class ParentSession {
    private static int parentUserID;

    public static void setParentUserID(int userID) {
        parentUserID = userID;
    }

    public static int getParentUserID() {
        return parentUserID;
    }
}