package AskedQuestions;

public class SelectionSortOnPairs {
	public static void main(String[] args) {
		
		pair[] arr = {new pair(3, 4),
	            new pair(1, 2),
	            new pair(3, 1),
	            new pair(2, 5),
	            new pair(1, 1)};
		
		for(pair p : arr) {
			System.out.println(p.first + " " + p.second);
		}
		
		selectionsort(arr);
		System.out.println();
		
		for(pair p : arr) {
			System.out.println(p.first + " " + p.second);
		}
		
		
	}

	static void selectionsort(pair[] arr) {
		for(int i=0; i<arr.length-1; i++) {
			int minIndex = i;
			
			for(int j=i+1; j<arr.length; j++) {
				if(arr[j].first < arr[minIndex].first || (arr[j].first == arr[minIndex].first && arr[j].second < arr[minIndex].second) ) {
					minIndex = j;
				}
			}
			
			pair temp = arr[i];
			arr[i] = arr[minIndex];
			arr[minIndex] = temp;
		}
		
	}

}

class pair{
	int first;
	int second;
	
	pair(int f, int s){
		this.first = f;
		this.second = s;
	}
}
