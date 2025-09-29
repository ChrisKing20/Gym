package write;
import model.Trainer;
import java.io.*;
import java.util.HashMap;
public class TrainerWriter {
    private static final String FILE_NAME = "trainerList.txt";
    public void writeTrainer(Trainer t) throws IOException {
        HashMap<String, Trainer> currentList = readTrainers();
        currentList.put(t.getId(), t);
        writeTrainers(currentList);
    }
    public Trainer readTrainer() throws IOException, ClassNotFoundException {
        FileInputStream fileInputStream = new FileInputStream("trainer.txt");
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        Trainer trainer = (Trainer) objectInputStream.readObject();
        fileInputStream.close();
        objectInputStream.close();
        return trainer;
    }
    public void writeTrainers(HashMap<String, Trainer> trainerList) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(FILE_NAME);
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
        objectOutputStream.writeObject(trainerList);
        fileOutputStream.close();
        objectOutputStream.close();
    }
    @SuppressWarnings("unchecked")
    public HashMap<String, Trainer> readTrainers() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new HashMap<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (HashMap<String, Trainer>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not read trainer data: " + e.getMessage());
            return new HashMap<>();
        }
    }
}
