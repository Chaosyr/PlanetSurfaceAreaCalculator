import java.text.Format;
import java.util.Scanner;

/**
 * Purpose: Calculate Gravity
 *
 * @ author SaxbyMod
 * @ version 1.0.0 - Date 11/06/2025
 */

public class Main {
    // Define a Reader
    public static Scanner Reader = new Scanner(System.in);

    // Simple Function for reading Console Input
    public static String readInputStr () {
        return Reader.nextLine();
    }

    // Define the Gravitational Constant
    public static final float GravitationalConstant = (float)6.67* ((float)Math.pow(10, -11));
    public static float Mass = 0.0f;
    public static float Radius = 0.0f;
    public static float RadiusSquared = 0.0f;
    public static float SurfaceArea = 0.0f;
    public static String PlanetName = "";

    public static void CalcMass (float mass) {
        Mass = mass * ((float)Math.pow(10,24));
    }

    public static void CalcRadius (float radius) {
        Radius = radius * ((float)Math.pow(10, 6));
    }

    public static void RadiusSquared (float radius) {
        RadiusSquared = ((float)Math.pow(radius,2));
    }

    public static void GetSurfaceArea (float mass, float radius) {
        SurfaceArea = (GravitationalConstant * mass)/radius;
    }
    public static void DisplayHeader() {
        System.out.println("                     PLANETARY METRICS                     ");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
    }

    public static void DisplayPlanetInformation() {
        System.out.println(String.format("%s Mass: %f                                                          ", PlanetName, Mass));
        System.out.println(String.format("%s Radius: %f                                                          ", PlanetName, RadiusSquared));
        System.out.println(String.format("%s Surface Area: %f                                                          ", PlanetName, SurfaceArea));
    }

    public static void DisplayResults() {
        DisplayHeader();
        DisplayPlanetInformation();
    }

    public static void main() {
        System.out.println("Tell me your planets name and we can keep going.");
        PlanetName = readInputStr();
        System.out.println("What is your planets Mass in kilograms?");
        float mass = Float.parseFloat(readInputStr());
        System.out.println("What is your planets Radius in meters?");
        float radius = Float.parseFloat(readInputStr());
        CalcMass(mass);
        CalcRadius(radius);
        RadiusSquared(Radius);
        GetSurfaceArea(Mass, RadiusSquared);
        DisplayResults();
    }
}