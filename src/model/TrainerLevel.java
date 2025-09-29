package model;

import java.io.BufferedReader;
import java.io.IOException;
public class TrainerLevel {
    public enum TrainerType {
        BEGINNER,
        INTERMEDIATE,
        ADVANCED
    }
    public static TrainerType getTrainerType(BufferedReader br) throws IOException {
        while (true) {
            try {
                String type = br.readLine().trim().toUpperCase();
                return TrainerType.valueOf(type);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input. Please enter BEGINNER, INTERMEDIATE, or ADVANCED:");
            }
        }
    }
}
