import java.util.*;
public class bubble{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter array size :");
		int size = scanner.nextInt();
		System.out.println("Enter" + size + " elements in the array :");
		int a[] = new int[size];
		for (int i =0;i < size;i++) {
			a[i] = scanner.nextInt();
				}
		System.out.println("Array before sorting :");
		for(int i = 0;i < size;i ++) {
			System.out.print(a[i] +" ");
				}
		for(int i = 0;i < size - 1;i++) {
			for(int j = 0;j < size - i - 1;j++){
				if (a[j] > a[j+1]){
				//swap a[j] and a[j+1]
				int temp = a[j];
				a[j]  = a[j+1];
				a[j+1] = temp;
					}
				}
			}
		System.out.println("\n array after sorting:");
		for (int i = 0;i < size;i++){
			System.out.print(a[i] +" ");
			}
	scanner.close();
	}
}												
																																																																									
			