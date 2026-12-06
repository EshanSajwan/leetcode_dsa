class Solution {
    public boolean checkIfCanBreak(String s1, String s2) {
        char[] arr1 = s1.toCharArray() , arr2 = s2.toCharArray();
        Arrays.sort(arr1); Arrays.sort(arr2);
        int i;
        for(i = 0 ; i < arr1.length ; i++){
            if(arr1[i] > arr2[i]) break;
        }
        if(i == arr1.length) return true;
        for(i = 0 ; i < arr1.length ; i++){
            if(arr1[i] < arr2[i]) break;
        }
        return i == arr1.length;
    }
}