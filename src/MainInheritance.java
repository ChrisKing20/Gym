import model.Trainer;
import model.TrainingStaff;
public class MainInheritance{
    public static void main(String[] args) {
        Trainer t=  new TrainingStaff();
        t.setId(true);
        System.out.println(t.getId());
    }
}