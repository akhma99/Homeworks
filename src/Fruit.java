public class Fruit extends Food{

    private String colour;

    public Fruit(String name, int height, String type, String colour){
        super(name,height,type);
        if (colour.isEmpty() || colour==null){
            throw new IllegalArgumentException("Некорректный цвет");
        } else {
            this.colour=colour;
        }
    }

    public void setColour(String colour){
        if (colour.isEmpty() || colour==null){
            throw new IllegalArgumentException("Некорректный цвет");
        } else {
            this.colour=colour;
        }
    }

    public String getColour(){return colour;}
}
