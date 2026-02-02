public class Question2 {
    public static void main(String[] args) {
        int i;
        int arr[] = { 1, 2, 3, 4 };
        System.out.println("Original Array : ");
        for (i = 0; i <= arr.length - 1; i++) {
            System.out.println(arr[i]);

        }
        int temp;
        System.out.println("After Changing Positions : ");
        for(i=0;i<=arr.length-1;i++){
            if (arr[0]<arr[3]) {
                temp=arr[0];
                arr[0]=arr[3];
                arr[3]=temp;
                
            }
            System.out.println(arr[i]);
        }
    }

}
