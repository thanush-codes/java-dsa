public class ArrayOperations {

    private int[] arr;
    private int size;
    private int capacity;

    public ArrayOperations(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }

    public boolean insert(int index, int element) {
        if (size >= capacity || index < 0 || index > size) {
            System.out.println("Insert failed: Invalid index or array is full");
            return false;
        }

        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }

        arr[index] = element;
        size++;
        return true;
    }

    public boolean delete(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Delete failed: Invalid index");
            return false;
        }

        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }

        size--;
        return true;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Get failed: Invalid index");
            return -1;
        }

        return arr[index];
    }

    public boolean set(int index, int value) {
        if (index < 0 || index >= size) {
            System.out.println("Set failed: Invalid index");
            return false;
        }

        arr[index] = value;
        return true;
    }

    public int search(int target) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public void display() {
        System.out.print("Array: ");

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    public static void main(String[] args) {

        ArrayOperations array = new ArrayOperations(10);

        array.insert(0, 10);
        array.insert(1, 20);
        array.insert(2, 30);
        array.insert(1, 15);

        array.display();

        array.set(2, 25);

        System.out.println("Element at index 2: " + array.get(2));

        array.delete(1);

        array.display();

        System.out.println("Index of 30: " + array.search(30));
    }
}