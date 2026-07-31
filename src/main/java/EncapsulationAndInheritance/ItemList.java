package EncapsulationAndInheritance;

public class ItemList {
    private Item[] list;
    private int numOfItem;
    private final int MAX = 100;

    public ItemList(){
        list = new Item[MAX];
    }

    public boolean addItem(Item item){
        if(item == null || numOfItem >= MAX){
            return false;
        }

        list[numOfItem] = item;
        numOfItem++;

        return true;
    }

    public void displayAll(){
        if(numOfItem == 0){
            System.out.println("List is empty!!!");
            return;
        }

        for (int i = 0; i <= numOfItem; i++){
            System.out.println(list[i]);
        }
    }

    public Item findItem(String creator){
        for (int i = 0; i < numOfItem; i++) {
            if (list[i].getCreator().equalsIgnoreCase(creator)) {
                return list[i];
            }
        }

        return null;
    }

    public void displayItemByType(String type){
        if(type.equals("VASE")){
            for(int i = 0; i < numOfItem; i++){
                if(list[i] instanceof Vase){
                    System.out.println(list[i]);
                }
            }
        }else if(type.equals("Statue")){
            for(int i = 0; i < numOfItem; i++){
                if(list[i] instanceof Statue){
                    System.out.println(list[i]);
                }
            }
        } else{
            for(int i = 0; i < numOfItem; i++){
                if(list[i] instanceof Painting){
                    System.out.println(list[i]);
                }
            }
        }
    }
}
