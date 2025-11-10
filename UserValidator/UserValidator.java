import java.util.Scanner;
public class UserValidator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Введи имя: ");
		String Name = sc.next();
		System.out.println(ValidName(Name));
	}
	public static boolean ValidName(String Name) {
		boolean answer = Name.matches("[А-ЯЁ][а-яё]{1,14}");
	return answer;
	}
}	