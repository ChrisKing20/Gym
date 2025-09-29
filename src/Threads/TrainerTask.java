package Threads;
import model.Trainer;
import java.util.HashMap;
public class TrainerTask implements Runnable {
    private final HashMap<String, Trainer> trainers;
    private final Trainer trainer;
    public TrainerTask(HashMap<String, Trainer> trainers, Trainer trainer) {
        this.trainers = trainers;
        this.trainer = trainer;
    }
    @Override
    public void run() {
        addTrainerSafely(trainer);
    }
    private synchronized void addTrainerSafely(Trainer t) {
        if (!trainers.containsKey(t.getId())) {
            trainers.put(t.getId(), t);
            System.out.println(Thread.currentThread().getName() +
                    " added trainer: " + t.getName());
        } else {
            System.out.println(Thread.currentThread().getName() +
                    " tried to add duplicate trainer: " + t.getName());
        }
    }
}

