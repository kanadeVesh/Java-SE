class UpdateDiscontinuedProduct {
    public static void main(String[] args) {
        int oldProductCode = 503;
        int newProductCode = 999;

        int arr[] = {501, 502, 503, 504, 505, 502, 503};

        // Loop through the array to find and replace the old product code
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == oldProductCode) {
                arr[i] = newProductCode;
            }
        }
        // Call the print method with the updated array
        print(arr);
    }

    // Method to print the elements of an integer array
    public static void print(int arr[]) { // Corrected method signature
        System.out.println("new Array");
        for (int j = 0; j < arr.length; j++) {
            System.out.println(arr[j]);
        }
    }
}