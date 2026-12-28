import java.util.*;
class Main{
	public static void main(String args[]){
		Scanner in=new Scanner(System.in);
		
		int [][] numberCollection = new int[0][0];
		
		while (true){
			System.out.print("Input a positive integer (Press -1 to terminate) : ");
			int positiveNo=in.nextInt();
			
			int digitCount =0;
			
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
	
	public static boolean isNotDuplicate(int positiveNo){return true;}
	public static boolean isDigitCountAlreadyExistInArray(int digitCount){return true;}
	public static void extendColumnInArray(){}
	public static void extendRowInArray(){}
	public static void storeNumberInArray(int positiveNo){}
	public static void printResults(){}
	
}


