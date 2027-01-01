import java.util.*;
class Main{
	
	//public static int [][] numberCollection = new int[0][0];
	public static int [][] numberCollection = new int[][]{{20,10},{468,100}};
	
	public static void main(String args[]){
		Scanner in=new Scanner(System.in);
	
		while (true){
			System.out.print("Input a positive integer (Press -1 to terminate) : ");		
			int positiveNo=in.nextInt();
			
			int digitCount = String.valueOf(positiveNo).length();
			
			if (positiveNo != -1){
				if (positiveNo > 0){
					int[] rowIndex=new int[1];
					if (isDigitCountAlreadyExistInArray(digitCount,rowIndex)){
						if (isNotDuplicate(positiveNo,rowIndex[0])){
							extendColumnInArray(rowIndex[0]);
							storeNumberInArray(positiveNo,rowIndex[0]);
							continue;
						}else{
							System.out.println(positiveNo+"is duplicate.Try again ...");
							continue;
						}

					}else{
						extendRowInArray();
						extendColumnInArray(rowIndex[0]);
						storeNumberInArray(positiveNo,rowIndex[0]);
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
	
	public static boolean isNotDuplicate(int positiveNo,int rowIndex){
		for (int i = 0; i < numberCollection[rowIndex].length  ; i++){
			if (positiveNo==numberCollection[rowIndex][i]){
				return false;
			}
		}
		
	return true;
	}
	
	public static boolean isDigitCountAlreadyExistInArray(int digitCount,int[] rowIndex){
		for (int i = 0; i < numberCollection.length; i++){
			if (digitCount == String.valueOf(numberCollection[i][0]).length()){
				rowIndex[0]=i;
				return true;
			}
		}
		rowIndex[0]=numberCollection.length;
		return false;
	}
	
	public static void extendColumnInArray(int index){
		
		int[] tempNumberCollection = new int[numberCollection[index].length+1];
		
		for (int i = 0; i < numberCollection[index].length ; i++){
			tempNumberCollection[i]=numberCollection[index][i];
		}
		numberCollection[index]=tempNumberCollection;
		
	}
	
	public static void extendRowInArray(){
		
		int [][] tempNumberCollection = new int[numberCollection.length+1][0];
		
		for (int i = 0; i < numberCollection.length; i++){
			tempNumberCollection[i]=numberCollection[i];
		}
		
		numberCollection=tempNumberCollection;
		
	}
	
	public static void storeNumberInArray(int positiveNo,int index ){
		int finalIndex=numberCollection[index].length-1;
		numberCollection[index][finalIndex]=positiveNo;
	}
	
	public static void printResults(){
		System.out.println("--------------------------------------------------------------------------------");
		System.out.println("Print Results (Insertion Order)");
		System.out.println("--------------------------------------------------------------------------------");
		printResultInsertionOrder();
		
		System.out.println("\n");
		
		System.out.println("--------------------------------------------------------------------------------");
		System.out.println("Print Sorted Results");
		System.out.println("--------------------------------------------------------------------------------");
		printResultSortingOrder();
		
	}
	
	public static void printResultInsertionOrder(){
		for (int i = 0; i < numberCollection.length; i++){
			int columnLength=numberCollection[i].length;
			for (int j = 0; j < columnLength ; j++){
				System.out.print("\t"+numberCollection[i][j]);
			}
			System.out.println();
		}
	}
	
	public static void printResultSortingOrder(){
		for (int i = 0; i < numberCollection.length ; i++){
			for (int j = 0; j < numberCollection[i].length; j++){
				for (int t = 0; t < numberCollection[i].length-1-j ; t++){
					if (numberCollection[i][t]>numberCollection[i][t+1]){
						int maxValue = numberCollection[i][t];
						numberCollection[i][t]=numberCollection[i][t+1];
						numberCollection[i][t+1]=maxValue;
					}
				}
			}
		}
		
		for (int i = 0; i < numberCollection.length; i++){
			int columnLength=numberCollection[i].length;
			for (int j = 0; j < columnLength ; j++){
				System.out.print("\t"+numberCollection[i][j]);
			}
			System.out.println();
		}
		
	}
	
	//public static void copyValuesToTempArray(){}
	
}
//isNotDuplicate(positiveNo)

