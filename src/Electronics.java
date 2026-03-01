public class Electronics extends Cargo{

    private String type;

    public Electronics(String name, int height, String type) {
        super(name,height);
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Некорректный тип");
        } else {
            this.type = type;
        }
    }

    public void setType(String type){
        if (type==null || type.isEmpty()){
            throw new IllegalArgumentException("Некорректный тип");
        }
        this.type=type;
    }

    public String getType(){return type;}
}
