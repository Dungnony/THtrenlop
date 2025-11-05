
public class Block<T> {
    private T item; 


    public void addItem(T newItem) {
        item = newItem;
    }

    public T getItem() {
        return item;
    }

    public void displayInfo() {
        System.out.println(item.toString());
    }
}
