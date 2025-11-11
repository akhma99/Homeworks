public class MobilePhone {

	private String brand;
	private String model;
	private int storageGB;
	private int batteryLevel;
	private boolean isPoweredOn;

	public MobilePhone(){
		this("mp","model",0,0,false);
	}

	public MobilePhone(String brand,String model,int storageGB){
		this(brand,model,storageGB,0,false);
	}

	public MobilePhone(String brand,String model,int storageGB,int batteryLevel,boolean isPoweredOn){
		this.brand=brand;
		this.model=model;
		this.storageGB=storageGB;
		this.batteryLevel=batteryLevel;
		this.isPoweredOn=isPoweredOn;
	}

	public void displayInfo(){
		System.out.println("Брэнд: "+this.brand);
		System.out.println("Модель: "+this.model);
		System.out.println("Объем памяти: "+this.storageGB);
		System.out.println("Уровень заряда: "+this.batteryLevel);
		System.out.println("Активность: "+this.isPoweredOn);
	}

	public void powerOn(){
		this.isPoweredOn=true;
		System.out.println(isPoweredOn);
	}

	public void powerOff(){
		this.isPoweredOn=false;
		System.out.println(isPoweredOn);
	}

	public void chargeBattery(int percent){
		if ((this.batteryLevel+percent)>=100){
			this.batteryLevel=100;
		} else {
			this.batteryLevel+=percent;
		}
		System.out.println(this.batteryLevel);
	}

	public void useBattery(int percent){
		if ((this.batteryLevel-percent)<=0){
			this.batteryLevel=0;
		} else {
			this.batteryLevel-=percent;
		}
		System.out.println(this.batteryLevel);
	}
}