import java.util.Scanner;
import java.util.regex.*;

public class StatisticAnalyzator {
	public static void main(String[] args){
		//Scanner sc = new Scanner(System.in);
		//System.out.println("Введи произвольный текст(обязательно нужен пробел после любого знака препинания,кроме последнего): ");
		String text = "A ya ystal. Kogda yshe chillit? Маил usera: akhma_9@mail.ru. Togo ebal ebal ystal.";
		System.out.println("1. Статистика слов");
		System.out.println("Общее количество слов: " + countW(text));
		System.out.println("Самое длинное слово: " + longWord(text));
		System.out.println("Количество уникальных слов: " + unicalca(text));
		System.out.println();
		System.out.println("2. Cтатистики чисел");
		System.out.println("Все числа: " + numbers(text));
		System.out.println("Cумма продаж: " + sumP(text));
		System.out.println("Cреднее значение: " + meanVal(text));
		System.out.println();
		System.out.println("3. Статистика контактов");
		System.out.println("Emails: " + emails(text));
		System.out.println("Телефонные номера: " + telnum(text));
		System.out.println();
		System.out.println("4. Cтатистики символов");
		System.out.println("Общее количество символов: " + text.length());
		System.out.println("Количество букв + цифр + пробелов: "+charWDP(text));
		System.out.println("Количество специальных символов: " + special(text));
		System.out.println();
		System.out.println("5. Статистика предложений");
		System.out.println("Количество предложений: " + cntSentence(text));
	}
	public static int countW(String text) {
		int cnt = 1;
		for (int i = 0; i<text.length();i++){
			if (text.charAt(i)==' '){
				cnt++;
			}
		}
		return cnt;
	}
	public static String[] mySplit(String text){
		String str = ubrat(text);
		String newS = str.toLowerCase();
		String[] array = new String[countW(newS)];
		String word ="";
		int ind = 0;
		for (int i = 0; i<newS.length();i++){
			if (newS.charAt(i)!=' '){
				word += newS.charAt(i);
			} else {
				array[ind]=word;
				word="";
				ind++;
			}
			if (i == newS.length()-1) {
				array[ind]=word;
			}
		}
		return array;
	}
	public static String ubrat(String text) {
		String newStr = "";
		for (int i = 0; i < text.length(); i++){
			if (text.charAt(i)!='.' && text.charAt(i)!=',' && text.charAt(i)!='!' && text.charAt(i)!='?' && text.charAt(i)!='(' && text.charAt(i)!=')' ){
				newStr+=text.charAt(i);
			}
		}
		return newStr;
	}
	public static String longWord(String text){
		String[] x = mySplit(text);
		int maxW = 0;
		int curr=0;
		String answer = "";
		for (int i = 0; i<x.length; i++) {
			curr=x[i].length();
			if (curr>maxW) {
				maxW=curr;
				answer = x[i];
			}
		}
		return answer;
	}
	public static int unicalca(String text) {
		String[] x = mySplit(text);
		int count = 0;
		for (int i = 0; i<x.length-1;i++){
			boolean tf = false;
			for (int j = 0; j<x.length;j++){
				if (i == j) continue;
				String s1 = x[i];
				String s2 = x[j];
				if (s1.length()==s2.length()) {
					for (int k = 0; k<s1.length();k++){
						if (s1.charAt(k)==s2.charAt(k)){
							tf = true;
						} else {
							tf = false;
							continue;
						}
					}
				}else {
					tf = false;
				}
			}
			if (tf) {
			count++;
			}
		}
		return countW(text)-count;
	}
	public static String numbers(String text){
		String str = "";
		Pattern pattern = Pattern.compile("[0-9]+\\.?[0-9]*");;
		Matcher matcher = pattern.matcher(text);

		while (matcher.find()){
			str+=(matcher.group()+" ");
		}
		return str;
	}
	public static double sumP(String text){
		double sum=0;
		Pattern pattern = Pattern.compile("\\d+\\.?\\d*\\$");
		Matcher matcher = pattern.matcher(text);

		while (matcher.find()){
			String str = matcher.group();
			String newStr="";
			for (int i = 0; i<str.length();i++){
				if (str.charAt(i)!='$'){
					newStr+=str.charAt(i);
				}
			}
			double num = Double.parseDouble(newStr);
			sum+=num;
		}
		return sum;
	}
	public static double meanVal(String text){
		double sum=0;
		int cnt=0;
		Pattern pattern = Pattern.compile("\\d+\\.?\\d*\\$*");
		Matcher matcher = pattern.matcher(text);

		while (matcher.find()){
			String str = matcher.group();
			String newStr="";
			for (int i = 0; i<str.length();i++){
				if (str.charAt(i)!='$' && str.charAt(i)!=' '){
					newStr+=str.charAt(i);
				}
			}
			double num = Double.parseDouble(newStr);
			sum+=num;
			cnt++;
		}
		return sum/cnt;
	}
	public static String emails(String text){
		String str = "";
		Pattern pattern = Pattern.compile("[a-z0-9._-]+[@]+[a-z0-9._-]+\\.[a-z]{2,}");
		Matcher matcher = pattern.matcher(text);

		while (matcher.find()){
			str+=(matcher.group()+" ");
		}
		return str;
	}
	public static String telnum(String text){
		String str = "";
		Pattern pattern = Pattern.compile("[0-9]{11}");
		Matcher matcher = pattern.matcher(text);

		while (matcher.find()){
			str+=(matcher.group()+" ");
		}
		return str;
	}
	public static int charWDP(String text){
		int cnt=0;
		Pattern pattern1 = Pattern.compile("[A-ZА-Яа-яa-z]{1}");
		Pattern pattern2 = Pattern.compile("[0-9]{1}");
		Matcher matcher1 = pattern1.matcher(text);

		while (matcher1.find()){
			cnt++;;
		}
		Matcher matcher2 = pattern2.matcher(text);

		while (matcher2.find()){
			cnt++;;
		}
		return cnt+countW(text)-1;
	}
	public static int special(String text){
		int cnt=0;
		Pattern pattern1 = Pattern.compile("[\\.,!:\\?\\+\\-=()@#\\$%^&\\*_]{1}");
		Matcher matcher1 = pattern1.matcher(text);

		while (matcher1.find()){
			cnt++;;
		}
		return cnt;
	}
	public static int cntSentence(String text){
		int cnt=1;
		Pattern pattern1 = Pattern.compile("\\.*\\?*!* [A-ZА-Я]{1}");
		Matcher matcher1 = pattern1.matcher(text);

		while (matcher1.find()){
			cnt++;;
		}
		return cnt;
	}
}





