package ContructorAndAccessModifier.lab2;

import java.util.Arrays;
import java.util.Scanner;

public class TrainingManagement {
    private final TraineeForm traineeForm;
    private final Scanner scanner;
    private final Trainee[] listOfTrainees = new Trainee[100];
    private byte count = 0;

    public TrainingManagement() {
        this.scanner = new Scanner(System.in);
        this.traineeForm = new TraineeForm(scanner);

    }

    public static void main(String[] args){
        new TrainingManagement().runMenu();
    }


    private void runMenu(){
        int choice;
        while (true){
            System.out.println("-----------Trainee Menu---------");
            System.out.println("1. Add Trainee");
            System.out.println("2. Display All");
            System.out.println("3. Find Trainee By ID");
            System.out.println("4. Find Trainee By Name");
            System.out.println("5. Update Trainee");
            System.out.println("6. Exit");

            System.out.println("Enter your choose: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice){
                case 1:
                    addTrainee();
                    break;
                case 2:
                    displayAll();
                    break;
                case 3:
                    System.out.println("Enter ID");
                    String id = scanner.nextLine().trim();

                    Trainee trainee = findTraineeById(id);
                    System.out.println(trainee != null ? header()+"\n"+trainee : "Not found.");
                    break;
                case 4:
                    System.out.println("Enter name");
                    String name = scanner.nextLine().trim();

                    Trainee[] result = findTraineeByName(name);
                    if (result.length == 0) System.out.println("Not found");
                    else{
                        System.out.println(header());
                        for (Trainee t : result) System.out.println(t);
                    }
                    break;
                case 5:
                    System.out.println("Enter your ID");
                    String id1 = scanner.nextLine().trim();

                    updateTrainee(id1);
                    break;
                case 6:
                    System.out.println("Program exited!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public void addTrainee(){
        if(count >= listOfTrainees.length) {
            System.out.println("Full");
            return;
        }

        String id;

        while (true){
            id = traineeForm.getId();
            if(indexOfId(id) == -1) break;
            System.out.println("ID already exists. Enter another");
        }
        Trainee trainee = traineeForm.getTrainee();
        trainee.setId(id);
        listOfTrainees[count++] = trainee;

        System.out.println("Create successfully");

    }

    public void displayAll(){
        if(count == 0){
            System.out.println("No Trainee Yet");
            return;
        }

        System.out.println(header());
        for(int i = 0; i < count; i++){
            System.out.println(listOfTrainees[i]);
        }

    }

    public Trainee findTraineeById(String id){
        int idx = indexOfId(id);
        return idx == -1 ? null : listOfTrainees[idx];
    }

    public Trainee[] findTraineeByName(String name){
        String keyword = name.toLowerCase();
        Trainee[] temp = new Trainee[count];

        int k = 0;
        for(int i = 0; i < count; i++ ){
            if(listOfTrainees[i].getName().toLowerCase().contains(keyword)){
                temp[k++] = listOfTrainees[i];
            }
        }
        return Arrays.copyOf(temp,k);
    }

    public void updateTrainee(String id){
        int idx = indexOfId(id);
        if (idx == -1) {
            System.out.println("ID Not found");
            return;
        }
        Trainee newTrainee = traineeForm.getTrainee();
        listOfTrainees[idx].setName(newTrainee.getName());
        listOfTrainees[idx].setAge(newTrainee.getAge());
        listOfTrainees[idx].setGender(newTrainee.getGender());

        System.out.println("Updated!");
    }
    private int indexOfId(String id){
        for (int i = 0; i < count; i++){
            if (listOfTrainees[i].getId().equalsIgnoreCase(id)) return i;
        }
        return -1;
    }

    private String header(){
        return String.format("%-8s | %-18s | %-6s | %3s", "ID", "NAME", "SEX", "AGE");
    }
}
