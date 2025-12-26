class Bubblesortwithcount {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 4, 2};
        int n=arr.length;
        int count=0;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    count++;
                }
            }
        }
        for(int i=0;i<n;i++)
        System.out.println(arr[i]+"");
        System.out.println("total swaps="+count);
    }
}
