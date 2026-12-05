// read many numbers from KB and find sum of all those numbers

public class Add{

	public static void main(String[] args) {
		
		int sum = 0;

		for(int i=0; i<args.length; i++){

			sum = sum + Integer.parseInt(args[i]);
		}

		System.out.println("Sum of all the "+args.length+ " numbers :"+sum);

	}
}