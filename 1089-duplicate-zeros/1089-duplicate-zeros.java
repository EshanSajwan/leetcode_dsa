class Solution {
    public void duplicateZeros(int[] arr) {
        int[] temp = new int[arr.length];
        int i = 0;
        for(int j = 0 ; j < arr.length && i < temp.length ; j++){
            if(arr[j] == 0){
                i += 2;
            }
            else temp[i++] = arr[j];
        }
        for(i = 0 ; i < arr.length ; i++) arr[i] = temp[i];
    }
}