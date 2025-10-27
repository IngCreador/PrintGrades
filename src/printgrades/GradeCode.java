/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printgrades;

/**
 *
 * @author santi
 */
public enum GradeCode {
    A_PLUS("EXCELLENT"),
    A("VERY GOOD"),
    B("GOOD"),
    C("SATISFACTORY");

    private final String description;

    GradeCode(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
