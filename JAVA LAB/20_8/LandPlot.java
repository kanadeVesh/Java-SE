/*
Q13. Land Measurement – Perfect Square Check
A real estate software checks if a land area (in square meters) is a perfect square
so it can form a square plot.
Write a program to check whether a given number is a perfect square.
Class Name: LandPlot
Method Name: isPerfectSquare(int number)
Return Type: void
Variable Suggestion: sqrt

*/

class LandPlot {
    public static void isPerfectSquare(int n) {
        int sqrt = (int)Math.sqrt(n);   
        int square = sqrt * sqrt;       

        if(square == n) {
            System.out.println("Perfect Square");
        } else {
            System.out.println("Not a Perfect Square");
        }
    }
    public static void main(String[] args) {
        isPerfectSquare(25); 
        isPerfectSquare(20);  
    }
}
