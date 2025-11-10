import java.util.Scanner;
import java.util.regex.*;

public class reg1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Введи текст: ");
		String text = sc.nextLine();
		Pattern pattern = Pattern.compile("\"[А-Я].*?\"");
		Matcher matcher = pattern.matcher(text);

		while (matcher.find()) {
			System.out.println("Найдены цитаты: " + matcher.group());
		}
	}
}
