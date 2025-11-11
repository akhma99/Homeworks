public class Product{

	private String name;
	private double price;
	private String category;
	private boolean inStock;
	private int quantity;

	public Product(){
		this("name",0.0,"category",false,0);
	}

	public Product(String name, double price,String category){
		this(name,price,category,false,0);
	}

	public Product(String name, double price,String category,boolean inStock, int quantity){
		this.name=name;
		this.price=price;
		this.category=category;
		this.inStock=inStock;
		this.quantity=quantity;
	}

	public void displayInfo(){
		System.out.println("Название товара: "+this.name);
		System.out.println("Цена: "+this.price);
		System.out.println("Категория: "+this.category);
		System.out.println("Наличие: "+this.inStock);
		System.out.println("Количество: "+ this.quantity);
	}

	public void applyDiscount(double percent){
		this.price=this.price-(this.price*(percent/100));
		System.out.println(this.price);
	}

	public void restock(int amount){
		this.quantity+=amount;
		System.out.println(this.quantity);
	}

	public void sell(int amount){
		if ((this.quantity-amount)>=0){
			this.quantity-=amount;
			System.out.println(this.quantity);
		} else {
			System.out.println("На складе не осталость такого количества. Если хотите можем сделать заказ.");
		}
	}
}