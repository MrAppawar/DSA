public class SelectionSorting {

    public static int[] selectionSorting(int[] array){
        for(int i=0;i<array.length;i++){
            int minimumNumIndex = i;
            for(int j=i+1;j<array.length;j++){
                if (array[j]<array[minimumNumIndex]){
                    minimumNumIndex=j;
                }
            }
            if(minimumNumIndex != i){
                int temp=array[i];
                array[i]=array[minimumNumIndex];
                array[minimumNumIndex]=temp;
            }
        }
        return array;
    }
}
