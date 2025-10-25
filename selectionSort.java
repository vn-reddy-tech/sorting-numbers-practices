package sorting;

public class selectionSort {

	public static void main(String[] args) {
		int[] numbers = {123,456,734,567,234,678,909};
		
		for(int i = 0; i < numbers.length; i++) {
			int mixIndex = i;
			for(int j = i+1; j< numbers.length; j++ ) {
				if(numbers[j] < numbers[mixIndex]) {
					mixIndex = j;
				}
			}
			
			if(mixIndex != i) {
				int temp = numbers[i];
				numbers[i] =numbers[mixIndex];
				numbers[mixIndex] = temp;
			}
		}
		
		System.out.println("selectional Sorted:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
	}
	
}
