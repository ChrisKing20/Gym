import model.Trainer;
import model.TrainingStaff;
import model.TrainerLevel;
import write.TrainerWriter;
import Threads.TrainerTask;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
@FunctionalInterface
interface TrainerFilter {
    boolean test(Trainer trainer);
    default void printFiltered(HashMap<String, Trainer> trainers) {
        trainers.values().stream()
                .filter(this::test)
                .forEach(Trainer::printDetails);
    }
}
public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static TrainerWriter trainerWriter = new TrainerWriter();
    public static void main(String[] args) throws IOException {
        HashMap<String, Trainer> listOfTrainers = trainerWriter.readTrainers();
        System.out.println("Enter the number of trainers:");
        int n = Integer.parseInt(br.readLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Is this a Training Staff? (yes/no)");
            String isStaff = br.readLine().trim().toLowerCase();
            Trainer trainer;
            if (isStaff.equals("yes")) {
                trainer = createTrainingStaff();
            } else {
                trainer = createTrainer();
            }
            listOfTrainers.put(trainer.getId(), trainer);
        }
        trainerWriter.writeTrainers(listOfTrainers);
        searchTrainer(listOfTrainers);
        runThreadDemo(listOfTrainers);
        useStreamFunctions(listOfTrainers);
    }
    private static void searchTrainer(HashMap<String, Trainer> listOfTrainers) throws IOException {
        System.out.println("Enter the ID to be searched:");
        String searchId = br.readLine();
        Trainer trainer = listOfTrainers.get(searchId);
        if (trainer != null) {
            trainer.printDetails();
        } else {
            System.out.println("Trainer not found.");
        }
    }
    private static Trainer createTrainer() throws IOException {
        Trainer trainer = new Trainer();
        System.out.println("Do you want to auto generate the ID? (yes/no):");
        String auto = br.readLine().trim().toLowerCase();
        if (auto.equals("yes") || auto.equals("y")) {
            trainer.setId(true);
            System.out.println("Generated ID: " + trainer.getId());
        } else {
            System.out.println("Enter your custom ID:");
            trainer.setId(br.readLine());
        }
        System.out.println("Enter name:");
        trainer.setName(br.readLine());
        System.out.println("Enter date of birth:");
        trainer.setDateOfBirth(br.readLine());
        System.out.println("Enter salary:");
        trainer.setSalary(Integer.parseInt(br.readLine()));
        return trainer;
    }

    private static TrainingStaff createTrainingStaff() throws IOException {
        TrainingStaff staff = new TrainingStaff();
        System.out.println("Do you want to auto generate the ID? (yes/no):");
        String auto = br.readLine().trim().toLowerCase();
        if (auto.equals("yes") || auto.equals("y")) {
            staff.setId(true);
            System.out.println("Generated ID: " + staff.getId());
        } else {
            System.out.println("Enter your custom ID:");
            staff.setId(br.readLine());
        }
        System.out.println("Enter name:");
        staff.setName(br.readLine());
        System.out.println("Enter date of birth:");
        staff.setDateOfBirth(br.readLine());
        System.out.println("Enter salary:");
        staff.setSalary(Integer.parseInt(br.readLine()));
        System.out.println("Enter trainer level (BEGINNER, INTERMEDIATE, ADVANCED):");
        staff.setTrainerType(TrainerLevel.getTrainerType(br));
        return staff;
    }
    private static void runThreadDemo(HashMap<String, Trainer> listOfTrainers) throws IOException {
               if (listOfTrainers.size() < 2) {
            System.out.println("Need at least 2 trainers in the system to run the demo.");
            return;
        }
        System.out.println("Available trainer IDs:");
        listOfTrainers.keySet().forEach(System.out::println);
        System.out.println("Enter ID for Thread-1:");
        String id1 = br.readLine();
        System.out.println("Enter ID for Thread-2:");
        String id2 = br.readLine();
        System.out.println("Enter ID for Thread-3 (can reuse an ID to test duplicate case):");
        String id3 = br.readLine();
        Trainer t1 = listOfTrainers.get(id1);
        Trainer t2 = listOfTrainers.get(id2);
        Trainer t3 = listOfTrainers.get(id3);
        if (t1 == null || t2 == null || t3 == null) {
            System.out.println("Invalid ID(s). Cannot run synchronization demo.");
            return;
        }
        Thread th1 = new Thread(new TrainerTask(listOfTrainers, t1), "Thread-1");
        Thread th2 = new Thread(new TrainerTask(listOfTrainers, t2), "Thread-2");
        Thread th3 = new Thread(new TrainerTask(listOfTrainers, t3), "Thread-3");
        th1.start();
        th2.start();
        th3.start();
        try {
            th1.join();
            th2.join();
            th3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Final list of trainers after threads execution:");
        listOfTrainers.values().forEach(Trainer::printDetails);
    }
    private static void useStreamFunctions (HashMap < String, Trainer > listOfTrainers){
        System.out.println("Trainers sorted by salary:");
            listOfTrainers.values().stream()
                    .sorted((t1, t2) -> Integer.compare(t1.getSalary(), t2.getSalary()))
                    .forEach(Trainer::printDetails);
            long staffCount = listOfTrainers.values().stream()
                    .filter(t -> t instanceof TrainingStaff)
                    .count();
            System.out.println("Number of TrainingStaff: " + staffCount);
            System.out.println("List of trainer names:");
            listOfTrainers.values().stream()
                    .map(Trainer::getName)
                    .forEach(System.out::println);
            System.out.println("\nTrainers with salary > 10000:");
            TrainerFilter highSalaryFilter = t -> t.getSalary() > 10000;
            highSalaryFilter.printFiltered(listOfTrainers);
        }
    }
