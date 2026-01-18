/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package waterintakecalculator;

/**
 *
 * @author joyce
 */
public class WaterIntakeCalculator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    public class WaterCalculator {

    private int age;
    private double weight;
    private String gender;

    // Constructor
    public WaterCalculator(int age, double weight, String gender) {
        this.age = age;
        this.weight = weight;
        this.gender = gender.toLowerCase();
    }

    // Method to calculate daily water intake
    public double calculateWaterIntake() {
        double water = weight * 0.033; // base formula

        // Age condition
        if (age < 18) {
            water += 0.3;
        } else if (age > 55) {
            water -= 0.2;
        }

        // Gender condition
        if (gender.equals("male")) {
            water += 0.2;
        } else if (gender.equals("female")) {
            water += 0.1;
        }

        return water;
    }

    // Uses array + loop (requirement)
    public String getSummary() {
        String[] data = {
                "Age: " + age,
                "Weight: " + weight + " kg",
                "Gender: " + gender
        };

        String summary = "";
        for (String info : data) {
            summary += info + "\n";
        }
        return summary;
    }
    }
}
