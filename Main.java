public class Main {
    public static void main(String[] args) {
        ItemStorage<Integer> firstItem = new ItemStorage<>(100);
        ItemStorage<Integer> secondItem = new ItemStorage<>(200);
        Fraction dr = new Fraction(1,2);
        Fraction otherDr = new Fraction(1,2);
        ItemStorage<Fraction> thirdItem = new ItemStorage<>(dr);
        //жесткий тест драйв 1 случая:
        firstItem.compareWith(100);
        //выводит true(ну типо значения идентичны) потому что в хэшкоде зафиксированы значения
        // от -128 до 127, а наше значение находится в этом пределе(что через ==,что через equals будет true)
        //жесткий тест драйв 2 случая:
        secondItem.compareWith(200);
        //в этом случае уже выводится false(ну типо значения не равны) потому что
        // мы уже вышли за рамки предела и объект создается
        // заново(а через equals было бы true, так как сравнивались бы значения)
        thirdItem.compareWith(otherDr); //выдает false, потому что мы сравниваем ссылки, а не значения

    }
}