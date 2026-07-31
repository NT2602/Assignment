package EncapsulationAndInheritance;

import java.util.Scanner;

public class Item {
    protected String id;
    protected int value;
    protected String creator;

    public Item(){}

    public Item(String id, int value, String creator){
        this.id = id;
        this.value = value;
        this.creator = creator;
    }

    public String getId() {
        return id;
    }

    public int getValue() {
        return value;
    }

    public String getCreator() {
        return creator;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your id:");
        id = sc.nextLine().trim();

        System.out.println("Enter value: ");
        value = Integer.parseInt(sc.nextLine());

        System.out.println("Enter creator:");
        creator = sc.nextLine().trim();
    }

    public String toString() {
        return String.format("ID: %s, Value: %d, Creator: %s", id, value, creator);
    }
}
