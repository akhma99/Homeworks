import java.util.regex.*;

public class reg4 {
	public static void main(String[] args){
		String csv = "Вика,18,Альметьевск;Анна,24,Казань;Аскар,6,Бугульма";
		Pattern pattern = Pattern.compile("[А-Я][а-я]*,[0-9]+,[А-Я][а-я]*");
		Matcher matcher = pattern.matcher(csv);

		while (matcher.find()){
			System.out.println("Запись: "+ matcher.group());
		}
	}
}