package sorting;

public class insertionSort {

	public static void main(String[] args) {
		int[] numbers = {2,3,40,50,90,45,39,67,45,6,7};
		for(int i = 1; i < numbers.length; i++) {
			int key = numbers[i];
			int j = i - 1;
			while(j >=0 && numbers[j] > key) {
				numbers[j + 1] = numbers[j];
				j = j - 1;
			}
			numbers[j + 1] = key;
		}
		
		System.out.println("Insertion Sorted:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
	}
	
}
