package Collection.main;

import Collection.entities.Course;
import Collection.utils.ScannerUtil;
import Collection.utils.Constants;
import Collection.utils.Validator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CourseManagement {
    private final ArrayList<Course> courses = new ArrayList<>();

    public static void main(String[] args){
        new CourseManagement().run();
    }

    private void run(){
        while (true){
            showMenu();
            int choice = ScannerUtil.readMenuChoice();

            switch (choice){
                case Constants.MENU_CREATE -> createCourse();
                case Constants.MENU_SEARCH -> searchCourse();
                case Constants.MENU_DISPLAY_BY_FLAG -> displayByFlag();
                case Constants.MENU_QUIT -> { System.out.println("Bye!"); return; }
                default -> System.out.println("Invalid Choice.");
            }
        }
    }

    private void showMenu(){
        System.out.println("\n-----------------Course Management---------------\n");
        System.out.println("1.Create a course. ");
        System.out.println("2. Search courses by flag. ");
        System.out.println("3. Dispaly courses by flag");
        System.out.println("0. Quit");
    }

    private void createCourse(){
        String code = readValidateCode();
        String name = ScannerUtil.readNonEmpty("Enter name: ");
        boolean status = ScannerUtil.readBoolean("Enter Status: ");
        short duration = ScannerUtil.readPositiveShort("Enter duration > 0: ");
        String flag = readValidFlag();

        courses.add(new Course(code,name,status,duration,flag));
        System.out.println("Course create successfully");
    }

    private String readValidateCode(){
        while (true){
            String code = ScannerUtil.readNonEmpty("Enter course code (RAxxx):").toUpperCase(Locale.ROOT);

            if (!Validator.validateCode(code)){
                System.out.println("Pattern must be RAxxx");
                continue;
            }

            if (Validator.isDuplicateCode(code, courses)){
                System.out.println("Code already exists");
                continue;
            }
            return code;
        }
    }

    private String readValidFlag(){
        while (true){
            String flag = ScannerUtil.readNonEmpty("Enter flag (optional/prerequisite/N/A)");

            if (Validator.validateFlag(flag)) return flag.equalsIgnoreCase("n/a")? "N/A": flag.toLowerCase(Locale.ROOT);

            System.out.println("Invalid flag.");
        }
    }

    public void searchCourse(){
        String type = ScannerUtil.readNonEmpty("Search by (code/name/status/duration/flag)").toLowerCase(Locale.ROOT);
        String data =ScannerUtil.readNonEmpty("Enter value to search");

        var result = switch(type){
            case "code" -> courses.stream().filter(c->c.getCode().equalsIgnoreCase(data)).collect(Collectors.toList());
            case "name" -> courses.stream().filter(c-> c.getName().toLowerCase(Locale.ROOT).contains(data.toLowerCase(Locale.ROOT))).sorted(Comparator.comparing(Course::getName)).collect(Collectors.toList());
            case "status" -> {
                boolean wanted = "true".equalsIgnoreCase(data) || "active".equalsIgnoreCase(data);
                yield courses.stream().filter(c -> c.isStatus() == wanted).collect(Collectors.toList());
            }
            case "duration" -> {
                short d;
                try{
                    d = Short.parseShort(data);
                }catch (NumberFormatException e){
                    d = -1;
                }

                short dd = d;
                yield  courses.stream().filter(c -> c.getDuration() == dd).collect(Collectors.toList());
            }
            case "flag" -> courses.stream().filter(c -> c.getFlag().equalsIgnoreCase(data)).collect(Collectors.toList());
            default -> {
                System.out.println("Unsupported attribute.");
                yield  new ArrayList<Course>();
            }
        };
        printCourses(result);
    }

    private void displayByFlag(){
        String flag = readValidFlag();
        var result = courses.stream().filter(c->c.getFlag().equalsIgnoreCase(flag)).collect(Collectors.toList());

        printCourses(result);
    }

    private void printCourses(java.util.List<Course> list){
        if(list.isEmpty()){
            System.out.println("No data");
            return;
        }
        System.out.println(Constants.TABLE_HEADER);
        list.forEach(c->System.out.println(c.toString()));
    }
}
