public class Main {

    public static double findRatio(int[] a) {
        // set starting values for biggest and smallest numbers
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;

        for (int x : a) {
            // Find largest two
            if (x > max1) {
                max2 = max1;
                max1 = x;
            } else if (x > max2) {
                max2 = x;
            }

            // Find smallest two
            if (x < min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }
        }

        return (max1 + max2) / (double)(min1 + min2);
    }

    public static void main(String[] args) {
        int[] a = {3,5,12,450,1,1,5,6,23,6,8,9,321,2,3};
        double ratio = findRatio(a);

        System.out.println(ratio); // prints result
    }
}
