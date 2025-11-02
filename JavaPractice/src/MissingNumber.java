public class MissingNumber {
    public static int findingMissingNumber(int[] array){
        int totalNumber=array.length +1;
        int totalSumOfAllElementInArray=(totalNumber*(totalNumber+1))/2;
        int actualSumOfAllElementInArray=0;
        for(int element: array){
            actualSumOfAllElementInArray=actualSumOfAllElementInArray + element;
        }
        return totalSumOfAllElementInArray-actualSumOfAllElementInArray;
    }
}
