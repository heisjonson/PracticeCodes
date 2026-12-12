import java.util.Arrays;
	
	public class SortingNumber{	
		public static void main(String[] args){
			
			
			int arrays[] = {6, 8, 9, 7, 5, 4, 3, 1, 2, 10};
			
			System.out.println(Arrays.toString(bulleSort(arrays)));
		}
		public static int [] bulleSort(int[] array){
			
		
			for(int index =0; index < array.length-1; index++){
				for(int newIndex =0; newIndex < array.length-index -1; newIndex++){
					if (array[newIndex] < array[newIndex+1]){
						int temp = array[newIndex+1];
						array[newIndex+1] =array[newIndex];
						array[newIndex] = temp;
						
					}
				}
			}
		
		return array;
	}
}