public class LinearSearch {
    public static int linearSearch(int []arr,int key){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                //return i;
                System.out.println("key is found at index " + i);
            }

        }
        return -1;
    }
    public static void main(String[] args) {
        int []arr={2,4,6,8,10};
        int key=10;
       // System.out.println( " key is found at index " + linearSearch(arr,key));
        linearSearch(arr,key);
    }
}
