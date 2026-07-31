package EncapsulationAndInheritance;

import java.util.Scanner;

public class Statue extends Item{
    private int weight;
    private String color;

    public Statue(){}

    public Statue(String id, int value, String creator, int weight, String color){
        super(id, value, creator);
        this.weight = weight;
        this.color = color;
    }

    public int getWeight() {
        return weight;
    }

    public String getColor() {
        return color;
    }

    public void setWeight(int weight) {
        if( weight < 0 || weight >1000){
            throw new IllegalArgumentException("Weight must be >= 0 and <= 1000");
        }
        this.weight = weight;
    }

    public void setColor(String color) {
        if(color == null || color.trim().isEmpty()){
            throw new IllegalArgumentException("Color cannot empty!!!");
        }
        this.color = color;
    }

    public void input(){
        Scanner sc = new Scanner(System.in);

        super.input();

        System.out.println("Enter weight:");
        weight = Integer.parseInt(sc.nextLine());

        System.out.println("Enter color: ");
        color = sc.nextLine();
    }

    public String toString(){
        return String.format(super.toString() + "Weight: %d, Color: %s", weight,color);
    }
}

