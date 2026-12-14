// class Solution {
//     public int countOperations(int num1, int num2) {
//         int count =0;
//         // base case
//         if(num1 == 0 || num2 == 0){
//             return 0;
//         }
//         //num1>=num2
//         if(num1>=num2){
//             return 1+countOperations(num1-num2, num2);
//             // if num2 is greater
//         } else {
//            return  1+countOperations(num1, num2-num1);
//         }
       
//     }
// }


// optimization
class Solution {
    public int countOperations(int num1, int num2) {

        int count=0;
        while(num1 !=0 && num2 !=0){
            if(num1>=num2){
                num1 = num1-num2;
            } else{
                num2 = num2-num1;
            }
            count++;
        }
        return count;
    }
}