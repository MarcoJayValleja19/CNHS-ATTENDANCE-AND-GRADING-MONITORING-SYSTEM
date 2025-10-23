/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AdminDashboard_btn;

/**
 * Simple helper to keep an id + display name for combo boxes.
 */
public class TeacherItem {
    private final int id;
    private final String name;

    public TeacherItem(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name; // shown in JComboBox
    }
}