import java.util.*;
class Main{
	
	public static int [][] numberCollection = new int[][]{{10,20},{30,40}};
	
	public static void main(String args[]){
		Scanner in=new Scanner(System.in);
		
		System.out.println(numberCollection[1].length);
		for (int i = 0; i < numberCollection[1].length; i++){
			System.out.println(numberCollection[1][i]);
		}
		extendColumnInArray(1);
		System.out.println("\n"+numberCollection[1].length);
		for (int i = 0; i < numberCollection[1].length; i++){
			System.out.println(numberCollection[1][i]);
		}
		
		System.out.println("\n"+numberCollection.length);
		for (int i = 0; i < numberCollection.length; i++){
			System.out.println(numberCollection[i]);
		}
		extendRowInArray();
		System.out.println(numberCollection.length);
		for (int i = 0; i < numberCollection.length; i++){
			System.out.println(numberCollection[i]);
		}
	
	
		//~ while (true){
			//~ System.out.print("Input a positive integer (Press -1 to terminate) : ");
			//~ int positiveNo=in.nextInt();
			
			//~ int digitCount =0;
			//~ int index=0;
			
			//~ if (positiveNo != -1){
				//~ if (positiveNo > 0){
					//~ if (isNotDuplicate(positiveNo)){
						//~ if (isDigitCountAlreadyExistInArray(digitCount)){
							//~ extendColumnInArray(index);
							//~ storeNumberInArray(positiveNo);
							//~ continue;
						//~ }else{
							//~ extendRowInArray();
							//~ storeNumberInArray(positiveNo);
							//~ continue;					
						//~ }

			
					//~ }else{
						//~ System.out.println(positiveNo+"is duplicate.Try again ...");
						//~ continue;
					//~ }
					
				//~ }else{
					//~ System.out.println("Inavalid Input . Try again ...");
					//~ continue;
				//~ }
			//~ }else{
				//~ printResults();
				//~ break;
			//~ }
		//~ }
	}
	
	public static boolean isNotDuplicate(int positiveNo){return true;}
	public static boolean isDigitCountAlreadyExistInArray(int digitCount){return true;}
	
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
	
	public static void storeNumberInArray(int positiveNo){}
	public static void printResults(){}
	
}


