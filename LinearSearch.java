import java.util.*;
class LinearSearch {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int key=input.nextInt();
        int[] arr = {10, 20, 30, 40, 50};
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }
}
