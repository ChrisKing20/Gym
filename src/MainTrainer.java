import model.TrainingStaff;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class MainTrainer {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        TrainingStaff trainingStaff = new TrainingStaff();
         trainingStaff.setTrainerType(br.readLine());
        switch (trainingStaff.getTrainerType()) {
            case BEGINNER:
                System.out.println("Beginner Faculty");
                break;
                case INTERMEDIATE:
                System.out.println("Intermediate Faculty");
                break;
            case ADVANCED:
                System.out.println("Advanced Faculty");
                break;
            default:
                System.out.println("Unknown Trainer Type");
        }
    }
}
