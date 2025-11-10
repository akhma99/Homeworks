import java.util.regex.*;

public class reg5 {
	public static void main(String[] args) {
		String post =  "Сегодня был в #парке и #кино #отдых #выходные";
		Pattern pattern = Pattern.compile("#[а-я0-9А-Я]+");
		Matcher matcher = pattern.matcher(post);

		while (matcher.find()){
			System.out.println("Слово с хештегом: "+ matcher.group());
		}
	}
}