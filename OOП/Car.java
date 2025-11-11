import java.util.Scanner;

public class Car{

	private static Scanner sc = new Scanner(System.in);
	private String brand;
	private String model;
	private int year;
	private String color;
	private double price;
	private boolean isRunning;
	private double mileage;

	public Car(){
		this.brand="brand";
		this.model="model";
		this.year=0;
		this.color="white";
		this.price=0;
		this.isRunning=true;
		this.mileage=0;
	}

	public Car(String brand,String model,int year){
		this.brand=brand;
		this.model=model;
		this.year=year;
		this.color="white";
		this.price=0;
		this.isRunning=true;
		this.mileage=0;
	}

	public Car(String brand,String model,int year, String color, double price, boolean isRunning, double mileage){
		this.brand=brand;
		this.model=model;
		this.year=year;
		this.color=color;
		this.price=price;
		this.isRunning=isRunning;
		this.mileage=mileage;
	}

	public void setYear(int newYear){
		while(newYear < 1885 || newYear > 2025){
			System.out.println("Пиши нормально биля!");
			newYear=sc.nextInt(); 

		}
		year = newYear;
	}

	public int getYear(){
		return year;
	}

	public void displayInfo(){
		System.out.println("Марка: "+this.brand);
		System.out.println("Модель"+this.model);
		System.out.println("Год: "+this.year);
		System.out.println("Цвет: "+this.color);
		System.out.println("Цена: "+this.price);
		System.out.println("Работа двигателя: "+this.isRunning);
		System.out.println("Пробег: "+this.mileage);
	}

	public boolean startEngine(){
		this.isRunning=true;
		return this.isRunning;
	}

	public boolean stopEngine(){
		this.isRunning=false;
		return this.isRunning;
	}

	public double drive(double distance){
		this.mileage+=distance;
		return this.mileage;
	}

	public String repaint(String newColor){
		this.color=newColor;
		return this.color;
	}

	public double updatePrice(double newPrice){
		this.price=newPrice;
		return this.price;
	}
}