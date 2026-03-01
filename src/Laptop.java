public class Laptop extends Electronics{

    private String model;

    public Laptop(String name, int height, String type, String model){
        super(name,height,type);
        if (model==null || model.isEmpty()){
            throw new IllegalArgumentException("Некорректная модель");
        } else {
            this.model = model;
        }
    }

    public void setModel(String model){
        if (model==null || model.isEmpty()){
            throw new IllegalArgumentException("Некорректеая модель");
        } else {
            this.model=model;
        }
    }

    public String getModel(){return model;}

}
