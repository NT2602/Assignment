package EncapsulationAndInheritance;

import java.util.Scanner;

public class Vase extends Item {
    private int height;
    private String material;

    public Vase (){}

    public Vase(String id, int value, String creator, int height, String material){
        super(id, value, creator);
        this.height = height;
        this.material = material;
    }

    public int getHeight() {
        return height;
    }

    public String getMaterial() {
        return material;
    }

    public void setHeight(int height) {
        if(height < 0 || height >2000){
            throw new IllegalArgumentException("Height must be <= 0 and <= 2000");
        }
        this.height = height;
    }


    public void setMaterial(String material) {
        if(material == null || material.trim().isEmpty()){
            throw new IllegalArgumentException("Material cannot be empty");
        }
        this.material = material;
    }
    public void input(){
        Scanner sc = new Scanner(System.in);

        super.input();

        System.out.println("Enter height: ");
        height = Integer.parseInt(sc.nextLine());

        System.out.println("Enter material: ");
        material = sc.nextLine();
    }

    public String toString(){
        return String.format(super.toString() + "Height: %d, Material: %s",height,material);
    }
}
