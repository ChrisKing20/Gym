package model;

import java.util.UUID;

public class TrainingStaff extends Trainer {
    private TrainerLevel.TrainerType trainerType;

    public TrainerLevel.TrainerType getTrainerType() {
        return trainerType;
    }

    public void setTrainerType(String trainerType) {
        this.trainerType = TrainerLevel.TrainerType.valueOf(trainerType.toUpperCase());
    }

    public void setTrainerType(TrainerLevel.TrainerType trainerType) {
        this.trainerType = trainerType;
    }

    @Override
    public void setId(boolean shouldAutoGenerate) {
        if (shouldAutoGenerate) {
            super.setId(UUID.randomUUID().toString());
        }
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Trainer Level: " + trainerType);
    }
}
