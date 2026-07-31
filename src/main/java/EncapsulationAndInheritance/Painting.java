package EncapsulationAndInheritance;

import java.util.Scanner;

public class Painting extends Item{
    private int height;
    private int width;
    private boolean isWaterColor;
    private boolean isFramed;

    public Painting(){}

    public Painting(String id, int value, String creator, int height, int width, boolean isWaterColor, boolean isFramed) {
        super(id, value, creator);
        this.height = height;
        this.width = width;
        this.isWaterColor = isWaterColor;
        this.isFramed = isFramed;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public boolean isWaterColor() {
        return isWaterColor;
    }

    public boolean isFramed() {
        return isFramed;
    }

    public void setHeight(int height) {
        if( height < 0 || height >2000){
            throw new IllegalArgumentException("Height must be >= 0 and <= 2000");
        }
        this.height = height;
    }

    public void setWidth(int width) {
        if( width < 0 || width >3000){
            throw new IllegalArgumentException("Weight must be >= 0 and <= 3000");
        }
        this.width = width;
    }

    public void setWaterColor(boolean waterColor) {
        isWaterColor = waterColor;
    }

    public void setFramed(boolean framed) {
        isFramed = framed;
    }

    public void input(){
        super.input();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Height: ");
        height = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Width: ");
        width = Integer.parseInt(sc.nextLine());

        System.out.print("Is Water Color (true/false): ");
        isWaterColor = Boolean.parseBoolean(sc.nextLine());

        System.out.print("Is Framed (true/false): ");
        isFramed = Boolean.parseBoolean(sc.nextLine());
    }

    public String toString(){
        return String.format(super.toString()+ "Height: %d, Width: %d",height,width+ ",WaterColor: "+isWaterColor+", Framed: "+isFramed);
    }
}
