public class CannedMeat extends Food{

    private boolean isHalal;

    public CannedMeat(String name,int height, String type, boolean isHalal){
        super(name,height,type);
        this.isHalal=isHalal;
    }

    public void setIsHalal(boolean isHalal){
        this.isHalal=isHalal;
    }

    public boolean getIsHalal(){return isHalal;}
}
