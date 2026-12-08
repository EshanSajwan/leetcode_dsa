class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int i = 0 , j = people.length - 1 , boats = 0;
        while( j > -1 && limit - people[j] < people[i]) {
            boats++;
            j--;
        }
        while(i <= j){
            boats++;
            if(i == j){
                break;
            }
            else if( limit - people[j] < people[i]) {
                j--;
            }
            else if(people[i] + people[j] <= limit){
                i++;
                j--;
            }
            else if(i + 1 < j && people[i] + people[i + 1] <= limit) i += 2;
            else if(j - 1 > i && people[j - 1] + people[j] <= limit) j -= 2;
            else i++;
        }
        return boats;
    }
}