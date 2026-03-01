public abstract class Cargo {

    private String name;
    private int height;

    public Cargo(String name, int height){
        if (name==null || name.isEmpty() || height<0){
            throw new IllegalArgumentException("Некоректные данные объекта");
        } else {
            this.name=name;
            this.height=height;
        }
    }

    public String getName(){return name;}

    public int getHeight(){return height;}

    public void setName(String name){
        if (name==null || name.isEmpty()){
            throw new IllegalArgumentException("Некоректное имя");
        } else {
            this.name=name;
        }
    }

    public void setHeight(int height){
        if (height<0){
            throw new IllegalArgumentException("Некоректный вес");
        } else {
            this.height=height;
        }
    }

}
