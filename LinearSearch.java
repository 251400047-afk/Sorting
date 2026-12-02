/**
 * LinearSearch
 */
public class LinearSearch {

    public static void main(String[] args) {
        Integer[] num = {20,10,40,30,100,50,80,60,70};
        Integer target = 50;
        int result = search(num, target);
        System.out.println("===============Linear Search==================");
        System.out.println(result+" ");

    }

    public static <T extends Number> int search(T[] arr, int key){
        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }
}