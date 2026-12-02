import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
    Integer[] number1 = {6,3,5,1,7,2,9,10,8,4};    
    sort1(number1);
    Integer[] number2 = {6,3,11,5,1,7,2,9,10,8,4};    

    sort2(number2);
    System.out.println("===============Bubble Sort with acending order=================");
    System.out.println(Arrays.toString(number1)+" ");
    System.out.println("===============Bubble Sort with decending order================");
    System.out.println(Arrays.toString(number2)+" ");

    }
    //Accending order
    public static <T extends  Number> void sort1(T arr[]){
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {
                if (arr[j].doubleValue() > arr[j+1].doubleValue()  ) {
                    T temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                }
            }
            
        }
    
    }
    //Decending order
     public static <T extends  Number> void sort2(T arr[]){
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {
                if (arr[j].doubleValue() < arr[j+1].doubleValue()  ) {
                    T temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                }
            }
            
        }
    
    }
}
