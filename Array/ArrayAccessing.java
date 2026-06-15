public class ArrayAccessing{
    public static void main(String args[]){

        Array a=new Array(5);

        
        System.out.println(a.get(1));
        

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


    public void add(int value){
        if(size<capacity){
            arr[size]=value;
            size++;
        }
    }

    public void insert(int index,int value){
        if(index>0 && index<capacity && size<capacity){
            
            for(int i=size;i>index;i--){
                arr[i]=arr[i-1];
            }

            arr[index]=value;
            size++;

        }
    }



    public int get(int index){
        if(index>=0 && index<size){
            return(arr[index]);
        }
        return -1;

    }


    public void set(int index,int value){
        if(index>=0 && index<=size){
            arr[index]=value;
            System.out.println("updated");
        }else{
            System.out.println("not Inserted");
        }
       
    }





}