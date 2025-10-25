package sorting;

public class quickSort {

    public static void main(String[] args) {
		int[] numbers = {-1,-56,-9,9,78,67,-8,-90,109};
		
		quicksort(numbers, 0, numbers.length-1);
		
		System.out.println("Sorted Array:");
		for(int number:numbers) {
			System.out.println(number + " ");
		}
	}
    
    public static void quicksort(int[]arr, int low, int high) {
    	if(low < high) {
    		int pi = partition(arr,low,high);
    				quicksort(arr,low,pi - 1);
    				quicksort(arr,pi+1, high);
    	}
    }
    
    public static int partition(int[]arr, int low, int high) {
    	int pivot = arr[high];
    	int i = low-1;
    	for(int j = low; j<high; j++) {
    		if(arr[j] < pivot) {
    			i++;
    			
    			int temp = arr[i];
    			arr[i] = arr[j];
    			arr[j] = temp;
    		}
    	}
    	
    	int temp = arr[i+1];
    	arr[i+1] = arr[high];
    	arr[high] = temp;
    	
    	return i + 1;
    }
}
