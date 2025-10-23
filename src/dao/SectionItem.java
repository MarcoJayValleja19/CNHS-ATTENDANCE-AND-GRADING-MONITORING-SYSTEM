/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;



public class SectionItem {
    private final int id;
    private final String name;

    public SectionItem(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    @Override
    public String toString() { return name; }
}
// Helper class for subject combo items
