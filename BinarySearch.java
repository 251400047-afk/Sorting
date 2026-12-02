public class BinarySearch {
    public static void main(String[] args) {
        String[] name = {"Raza","Munir","Kashif","Ali","Bilal","Tajmal"};
        String target = "Kashif";
        int result = search(name, target);
        System.out.println("===================Binary Search===================");
        System.out.println(result+"  ");
    
    }
    //searching method
    public  static <T extends Comparable<T>> int search(T arr[], T key){
        int start = 0;
        int end = arr.length-1;
        for (int i = 0; i < arr.length; i++) {
            int mid = (start+end)/2;
            if (arr[i].compareTo(key) == mid) {
                return i;
            }
            else if (arr[i].compareTo(key) > mid) {
                end = mid-1;
            }
            else{
                start = mid+1;

            }
            
        }
        return -1;
    
    }
}
