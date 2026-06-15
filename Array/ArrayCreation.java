public class ArrayCreation{
    public static void main(String args[]){

        Array a=new Array(5);
        

    }
}

class Array{
    private int arr[];
    private int capacity;
    private int size;

    public Array(int capacity){
        this .capacity=capacity;
        arr=new int[capacity];
        size=0;
        
    }
}