public class Book {

	private String title;
	private String author;
	private int year;
	private boolean isAvailable;
	private int pageCount;

	public Book() {
        this.title = "Неизвестно";
        this.author = "Неизвестно";
        this.year = 0;
        this.isAvailable = false;
        this.pageCount = 0;
    }
	public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isAvailable = true; 
        this.pageCount = 0; 
    }
	public Book(String title, String author, int year, boolean isAvailable, int pageCount) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isAvailable = isAvailable;
        this.pageCount = pageCount;
    }


	public String displayInfo(){
		String result = title + "\n" + author;
		return result;
	}
	public boolean borrowBook(){
		this.isAvailable = false;
		return isAvailable;
	}
	public boolean returnBook(){
		this.isAvailable = true;
		return isAvailable;
	}
	public int updateYear(int newYear){
		this.year=newYear;
		return year;
	}
}