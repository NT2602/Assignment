package ContructorAndAccessModifier.lab2;

import java.util.Scanner;

public class TraineeForm {
    private Scanner scanner;

    public TraineeForm(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getId(){
        while (true){
            System.out.println("Enter Trainee ID: ");
            String id = scanner.nextLine().trim();

            if(!id.isEmpty()) return id;
            System.out.println("ID cannot be empty");
        }
    }
    public Trainee getTrainee() {
        String name = NotEmpty("Enter name: ");
        String gender = isGender("Enter gender (male/female): ");
        byte age = isAge("Enter age (>=6): ");
        return new Trainee("TEMP", name, age, gender); // id will be set by TrainingManagement
  }

   private String NotEmpty(String prompt) {
      while (true) {
          System.out.print(prompt);
          String value = scanner.nextLine().trim();

          if (! value.isEmpty()) return value;
          System.out.println("Value cannot be empty.");
       }
    }

   private String isGender(String prompt) {
       while (true) {
           System.out.print(prompt);
           String gender = scanner.nextLine().trim().toLowerCase();

           if (gender.equals("male") || gender.equals("female")) return gender;
           System.out.println("Gender must be 'male' or 'female'.");
}
   }

    private byte isAge(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = scanner.nextLine().trim();
                byte age = Byte.parseByte(line);

                if (age >= 6) return age;
                System.out.println("Age must be >= 6.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }
}