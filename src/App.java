public class App {
    public static void main(String[] args) {
        // quick sort = moves smaller elements to left of a pivot.
        // recursively divide array in 2 partitions

        int[] array = {8,2,5,3,9,4,7,6,1 };

        for(int i : array){
            System.out.println(i + " ");
        }

        quickSort(array, 0, array.length - 1);

        for(int i : array){
            System.out.println(i + " ");
        }
    }

    private static void quickSort(int[] array, int start, int end){
        // TODO: implement method here

        // HINT: use helper method
        
    }
}
