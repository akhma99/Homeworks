public class CargoBay<T>{

    private Object[] items;
    private int countItem;
    private int capacity;

    public CargoBay(int capacity) {
        this.capacity = capacity;
        this.items = new Object[capacity];
        this.countItem = 0;
    }

    public void add(T item) {
        if (countItem < capacity) {
            items[countItem] = item;
            countItem++;
        }
    }

    T get(int index){
        if (index<0 || index>=items.length){
            throw new IllegalArgumentException("Нет такого индекса");
        }
        return (T) items[index];
    }

    T[] getAll() {
        T[] result = (T[]) new Object[countItem];
        for (int i = 0; i < countItem; i++) {
            result[i] = (T) items[i];
        }
        return result;
    }

    int getSize(){return countItem;}

}
