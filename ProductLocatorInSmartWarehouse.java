public class ProductLocatorInSmartWarehouse {
    static boolean searchProductID(int[][] warehouse, int searchID){
        int row = 0, col = warehouse[0].length - 1;
        while(row < warehouse.length && col >= 0){
            if (warehouse[row][col] == searchID){
                return true;
            } 
            else if (warehouse[row][col] > searchID){
                col--;
            }
            else {
                row++;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[][] warehouse1 = {
            {10, 20, 30, 40},
            {5, 9, 12, 18},
            {13, 17, 24, 50},
            {1, 3, 4, 42}
        };
        int[][] warehouse2 = {
            {10, 20, 30, 40},
            {15, 29, 32, 38},
            {23, 37, 24, 50},
            {31, 39, 45, 52}
        };
        int search1 = 24;
        int search2 = 36;
        System.out.println("Locating Product ID:" + search1);
        boolean found1 = searchProductID(warehouse1, search1);
        System.out.println("Status:" + found1);
        System.out.println("Locating Product ID:" + search2);
        boolean found2 = searchProductID(warehouse2, search2);
        System.out.println("Status:" + found2);

    }
} 
