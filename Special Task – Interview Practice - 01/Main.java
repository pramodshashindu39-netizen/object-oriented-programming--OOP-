import java.util.*;
class Main{
	public static void main(String args[]){
		Scanner in=new Scanner(System.in);
		
		int [][] numberCollection = new int[0][0];
		
		while (true){
			System.out.print("Input a positive integer (Press -1 to terminate) : ");
			int positiveNo=in.nextInt();
			
			if (positiveNo != -1){
				if (positiveNo > 0){
					if (isNotDuplicate(positiveNo)){
						if (isDigitCountAlreadyExistInArray(digitCount)){
							extendColumnInArray();
							storeNumberInArray(positiveNo);
							continue;
						}else{
							extendRowInArray();
							storeNumberInArray(positiveNo);
							continue;					
						}

			
					}else{
						System.out.println(positiveNo+"is duplicate.Try again ...");
						continue;
					}
					
				}else{
					System.out.println("Inavalid Input . Try again ...");
					continue;
				}
			}else{
				printResults();
				break;
			}
		}
	}
}


