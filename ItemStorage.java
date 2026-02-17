public class ItemStorage<T> {

    private T value;

    public ItemStorage(T value) {
        this.value = value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void compareWith(T otherValue) {
        if (getValue() == null || otherValue == null) {
            throw new NullPointerException("Опачки! Ревизия невозможна, объект не найден");
        } else if (getValue()==otherValue) {
            System.out.println("Значения идентичны. Контроль качества пройден");
        } else {
            System.out.println("Значения не равны. Контроль качества требует дополнительной проверки");
        }
    }
}
