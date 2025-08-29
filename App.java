// String reversal
class Reverse{
    public static void main(String[] args) {
        String str="hello";
        char[]arr =str.toCharArray();
        int left =0;
        int right=arr.length-1;
        while(left<right){
            char temp = arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        String reversed = new String(arr);
        // get reversed print for the reverse string 
        if (reversed.equals(str)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
       
    }

}

// Valid paraenthesis
class valid{
    public static boolean isValid(String s){
        Stack<Character> stack=new Stack<>();
        for(char c: s.toCharArray()){
            if(c=='('){
                stack.push(')');
            }
            else if(c=='{'){
                stack.push('}');
            }
            else if(c=='['){
                stack.push(']');
            }
            else if(stack.isEmpty() || stack.pop()!=c) return false;// no any element in the stack and the sdtack is empty
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {
            String str ="{[()]}";
            System.out.println(isValid(str)? "balanced" : "Not balanced");
        }
    
}
//string Anagrams
class Anagram{
    public static void main(String[] args) {
        String str1 ="listen";
        String str2="silent";
        char[] arr1=str1.toCharArray();
        char[] arr2=str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if(Arrays.equals(arr1,arr2)){
            System.out.println("the strings are anagram");
        }
        else{
            System.out.println("Not anagram");
        }
    }
}
//String compression
class Compression{
    public static void main(String[] args) {
        String str ="aaabbcccc";
        StringBuilder sb = new StringBuilder();
        int count =1;
        for(int i=1;i<str.length();i++){
            if(i<str.length() && str.charAt(i)==str.charAt(i-1)){
                count++;
            }
            else{
                sb.append(str.charAt(i-1));
                sb.append(count);
                count =1;
            }
            
        }
        sb.append(str.charAt(str.length()-1));
        sb.append(count);
        System.out.println(sb.toString());
    }

}
// duplicates in the string
import java.util.HashSet;
import java.util.Set;

class Duplicates {
    public static void main(String[] args) {
        String str = "programming";
        Set<Character> set = new HashSet<>();
        boolean hasDuplicate = false;

        for (char c : str.toCharArray()) {
            if (!set.add(c)) {
                hasDuplicate = true;
                break;
            }
        }

        if (hasDuplicate) {
            System.out.println("The string has duplicates");
        } else {
            System.out.println("No duplicates found");
        }
    }
}
// hashset 
import java.util.HashSet;
import java.util.Set;

class DetectDuplicates {
    public static void main(String[] args) {
        String str = "programming";
        Set<Character> set = new HashSet<>();
        boolean hasDuplicate = false;

        for (char c : str.toCharArray()) {
            if (!set.add(c)) { // add() returns false if element already exists
                hasDuplicate = true;
                break;
            }
        }

        if (hasDuplicate) {
            System.out.println("The string has duplicates");
        } else {
            System.out.println("No duplicates found");
        }
    }
}
// first non repeating character in the string 
class Reapeating{
    public static void main(String[] args) {
        String str ="swiss";
        int[]freq =new int[256];
        for(char c : str.toCharArray())freq[c]++;{
            for (char c : str.toCharArray()) {
         if(freq[c]==1){
            System.out.println(c);
            break;
         }
        }
    }
    }
}
// longest substring without any repeating character 
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[]index=new int[128];
     int left =0;
     int maxlen=0;
     for(int right =0;right<s.length();right++) {
        char ch =s.charAt(right);
        left = Math.max(left,index[ch]);
        maxlen=Math.max(maxlen,right-left+1);
        index[ch]=right+1;
     }  
     return maxlen;


    }
} 
 class Count{
    public static void main(String[] args) {
        String str = "hello world123??#";
        int v=0;
        int c=0;
        int d=0;
        int s=0;
        char[]chars=str.toCharArray();
        for(char ch : chars){//character.isletter(ch)
            if("aeiou".indexof(ch)!==-1){
                v++;
            }
            else{
                c++;
            }
            if(ch>='0' && ch<='9'){     //ch.isdigit(ch)
                d++;
            }
            else{
                s++;
            }
        }
        System.out.println("vowels" +v);
            System.out.println("consonants" +c);
            System.out.println("digits" +d);
            System.out.println("special" +s);
        
    }
 }   
 // Math problems 
// divisors of N in range of [l,r]   
class Divisors{
    public static void main(String[] args) {
        // n is give there ;
        // l is also given there;
        // r is also given there;
        for(int i=L;i<=R;i++){
            
            if(i!==0 && N%i ==0){
                System.out.println(i);
            }
        }
        
    }
    // if you need the multiples of N in nthe range of L and R then just change the condition to i%n==0

    //1952 three divisors 
    class ThreeDivisors {
    public boolean isThree(int n) {
        int sqrt = (int)Math.sqrt(n);
        if (sqrt * sqrt != n) return false; // not a perfect square
        
        // Check if sqrt is prime
        for (int i = 2; i * i <= sqrt; i++) {
            if (sqrt % i == 0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) {
        ThreeDivisors obj = new ThreeDivisors();
        System.out.println(obj.isThree(9));  // true (3^2)
        System.out.println(obj.isThree(16)); // false
    }
}
 // 2427 Number of common Factors 
 class CommonFactors {
    public int commonFactors(int a, int b) {
        int count = 0;
        int min = Math.min(a, b);
        for (int i = 1; i <= min; i++) {
            if (a % i == 0 && b % i == 0) count++;
        }
        return count;
    }
    
    public static void main(String[] args) {
        CommonFactors obj = new CommonFactors();
        System.out.println(obj.commonFactors(12, 18)); // Output: 4 (1,2,3,6)
        System.out.println(obj.commonFactors(25, 30)); // Output: 2 (1,5)
    }
}
// 1281 Count the digit that divide the number 
class CountDigitsDivide {
    public int countDigits(int n) {
        int original = n;
        int count = 0;
        
        while (n > 0) {
            int digit = n % 10;
            n /= 10;
            if (digit != 0 && original % digit == 0) count++;
        }
        
        return count;
    }
    
    public static void main(String[] args) {
        CountDigitsDivide obj = new CountDigitsDivide();
        System.out.println(obj.countDigits(1012)); // Output: 3 (1,1,2)
        System.out.println(obj.countDigits(123));  // Output: 2 (1,3)
    }
}
// 2180 Count Inteher with Even digit sum 
class Solution {
    public int sumofdigits(int n){
        int sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
    public int countEven(int num) {
        int count=0;
        for(int i =1;i<=num;i++){
            if(sumofdigits(i)%2==0){
                count++;
                
            }
        }
        return count;
    }
      
}
// reverse an integer 
class Reverse{
     public static void main(String[] args) {
        int num=121;
        int reversed = 0;
        while(num>0){
            int digit =num%10;
            reversed = reversed*10+digit;
            num/=10;
        }
        System.out.println(reversed);
    }
}
// Factorial of Large Number (Result as String)
class BigFactorial{
    public static void main(String[] args) {
        int num=100;
        BigInteger fact=BigInteger.ONE;// new concept
        for(int i= 2;i<=n;i++){
            fact=fact.multiply(BigInteger.valueof(i));
        }
        System.out.println("Factorial of " +n+ "is"+ fact);

        
    }
}
// sum of digits until it become the unit digit 
class Sum{
    public static void main(String[] args) {
        int num=9876;
        while(num>10){
            int sum=0;
            while(num>0){
                sum+=num%10;
                num/=10;
            }
            num=sum;
        }
        System.out.println(num);
    }
}
// prime 
class PrimeCheck {
    public static void main(String[] args) {
        int n = 29;
        boolean prime = true;
        if (n < 2) prime = false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) { prime = false; break; }
        }
        System.out.println(prime ? "Prime" : "Not Prime");
    }
}
//GCD and LCM 
class GCD{
    public int gcd(int a , int b){
        if(b==0) return a;
        return gcd(b, a%b);
    }
    public static void main(String[] args) {
        int a =10;
        int b=90;
        int g=gcd(a,b);
        int l=a*b/g;
        System.out.println("gcd" +g+ , "lcm" +l);
        
    }
}
// perfect number 
class Perfect {
    
    public static boolean checkPerfect(int n) {
        int sum = 0;
        
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        return sum == n;
    }

    public static void main(String[] args) {
        int num = 28;
        if (checkPerfect(num)) {
            System.out.println(num + " is a perfect number");
        } else {
            System.out.println(num + " is not a perfect number");
        }
    }
}
// array problems 
// Maximum difference in the array 
class Difference{
    public static void main(String[] args) {
        int[] arr = {2, 3, 10, 6, 4, 8, 1};
        int minval=  arr[0];
        int maxdiff= 0;
        for(int i=0;i<arr.length;i++){
        maxdiff = Math.max(maxdiff,arr[i]-minval);
        minval=Math.min(minval,arr[i]);
        }
        System.out.println(maxdiff);
    }
}
// rotate the array by right and left  by k
// right
class Rotate{
    public static void rotateright(int[]arr, int k){
        int n=arr.length;
        k=k%n;
        reverse(arr,0,n-1);
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
    }
    public static void left(int[]arr, int k){
        int n=arr.length;
        k=k%n;
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);

    }
    public static void reverse(int[]arr,int l, int r){
        while(l<r){
            int temp=arr[l];
            arr[l]=arr[r];
            arr[r]=temp;
            l++;
            r--;
        }
    }
    public static void main(String[] args){
    // Main function
    }
}
// find the missing number in the array
class Missing{
    public static void main(String[] args) {
        int [] arr={1,2,4,5,6};
        int n = arr.length+1;
        int total=n*(n+1)/2;
        int sum=0;
        for(int i=0;i< arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(total-sum);
    }
}
// place positive and then negative 
class Sorted{
    public static void main(String[] args) {
        int []arr={-1,-3,2,5,8,-10,-6};
        int left=0;
        int right=arr.length-1;
        int n= arr.length-1;
        while(left<right){
        
            if(arr[left]<0){
                left++;
            }
            else if(arr[right]>0){
                right--;
            }
            else{
                
                int temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right--;
                
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
// intersection of two array 
class Intersection{
    public static void main(String[] args) {
        int[]arr1={1,2,3,4};
        int[]arr2={2,4,6,7};
        HashSet<Integer> set=new Hashset<>();
        HashSet<Integer> res=new Hashset<>(); 
        for(int i:arr1){
            set.add(i);
        }
        for(int j:arr2){
            if(set.contains(j)){
                res.add(j);
            }
        }
        System.out,println(res);
    }
}
// duplicates in the array
class Duplicates{
    public static void main(String[] args) {
        int[]arr={1,2,3,4,2,6};
        HashSet<Integer>set=new HashSet<>();//HashSet<Integer>duplicates=new HashSet<>();
        for(int i:arr){
            if(!set.add(i)){// duplicates.add(i) if there are more than 1 duplicates 
            System.out.println("First duplicate: " + i);// print(duplicates);
            return;
        
            }
        }
    }

}
// Unique elements - the elements that are not getting repeated in the array
class Unique{
    public static void main(String[] args) {
        int[] arr={1,4,2,5,2,1,6,7};
        HashSet<Integer>set=new HashSet<>();// if you need to maintain the order then use LinkedHashSet insted of HashSet
        for(int i:arr){
            set.add(i)
        }
        System.out.println("unique elemenst are "+set);
    }
}
// extra space without
import java.util.Arrays;

class UniqueWithoutExtraSpace {
    public static void main(String[] args) {
        int[] arr = {1, 4, 2, 5, 2, 1, 6, 7};

        
        Arrays.sort(arr);

        System.out.print("Unique elements are: ");
        
        System.out.print(arr[0] + " ");

        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1]) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
// first unique
class FirstUnique {
    public static void main(String[] args) {
        int[] arr = {1, 4, 2, 5, 2, 1, 6, 7};
        int n = arr.length;
        int firstUnique = -1; // default if no unique element found

        for (int i = 0; i < n; i++) {
            boolean isUnique = true;
            for (int j = 0; j < n; j++) {
                if (i != j && arr[i] == arr[j]) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                firstUnique = arr[i];
                break;
            }
        }

        if (firstUnique != -1)
            System.out.println("First unique element: " + firstUnique);
        else
            System.out.println("No unique element found");
    }
}
// sort 0s,1's and 2's
class Sort{
    public static void main(String[] args){
        int [] arr={1,2,0,1,2,1,1,0};
        int mid=0;
        int low=0;
        int high=arr.length-1;
        while(mid<=high){
            if(arr[mid]==0){
                int temp=arr[low];
                arr[low]=arr[mid];
                arr[mid]=temp;
                mid++;
                low++;
            }
            else if(arr[mid]==1){
                mid++;
            }
            else{
                int temp=arr[mid];
                arr[mid]=arr[high];
                arr[high]=temp;
                high--;
            }
            
        }
        System.out.println(Arrays.toString(arr));

    }
}
// Move Zero to end
class Move{
    public static void main(String[] args) {
        int[]arr={0,1,3,0,4,6};//{1,3,4,6,0,0}
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
// to front 
import java.util.Arrays;

class Move {
    public static void main(String[] args) {
        int[] arr = {0, 1, 3, 0, 4, 6}; // expected: [0, 0, 1, 3, 4, 6]
        int right = arr.length - 1; // pointer for placing non-zeros from right side

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] != 0) {
                arr[right] = arr[i];
                right--;
            }
        }

        // fill the rest with zeros
        for (int i = right; i >= 0; i--) {
            arr[i] = 0;
        }

        System.out.println(Arrays.toString(arr));
    }
}
// two sum 
class Solution{
    public int[] twoSum(int[] nums,int target){
        Map<Integer,Integer>map=new HashMap<>();
            for(int i=0;i<nums.length;i++){
                int complement=target-nums[i];
                if(map.containsKey(complement)){
                    return new int[]{map.get(complement),i};
                }
                map.put(nums[i],i);
            }
            return new int[]{};
        
    }  
}
// remaining Merge two sorted array 
// power of x to n
class Power{
    public static long power(long x, int n){
        if(n==0){
            return 1;
        }
        long half=power(x,n/2);
        if(n%2==0) return half*half;
        else return x*half*half;
    }
    // main class
    System.out.println(+power(2,10));
}
// merge two sorted array 
class Sorted{

    public static int[] sorted(int[]arr, int[]b){
        int n=a.length;
        int m =b.length;
        int i=0;
        intj=0;
        int k=0;
        int[]result = new int[n+m];
        while(i<n && j<m){
            if(a[i]<b[j]){
                result[k++]=a[i++];
            }
            else{
                result[k++]=b[j++];
            }
        }
        while(i<n) result[k++]=a[i++];
        while(j<m) result[k++]=b[j++];  
        return result;
     }
    
        
    }
}
// group anagrams
//on;y logic 
Map<String,list<String>> map=new HashMap<>();
for(String word:words){
    char[] chars=word.toCharArray();
    Arrays.sort(chars);
    String key=new String(chars);

    map.computeifAbsent(key.k-> new ArrayList<>());.add(word);
}
return new ArrayList<>(map.values());
// maximum subarray sum 
class KadaneAlgo {
    public static int maxSubArraySum(int[] arr) {
       int Maxsofar = arr[0];
       int Currmax = arr[0];
       for (int i: arr){
        Maxsofar= Math.max(arr[i],Currmax-arr[i]);
        Currmax= Math.max(Currmax,Maxsofar);
       }

    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Maximum Subarray Sum: " + maxSubArraySum(arr));
    }
}
// largest kth 
import java.util.*;

class KthLargest {
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 1, 5, 6, 4};
        int k = 2;
        System.out.println("Kth Largest Element: " + findKthLargest(arr, k));
    }
}
// largest 
class LargestElement {
    public static int findLargest(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) max = num;
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 4, 45, 99};
        System.out.println("Largest Element: " + findLargest(arr));
    }
}
// second largest number
class SecondLargest {
    public static int findSecondLargest(int[] arr) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;

        for(int i :arr){
            if(arr[i]>first){
                arr[i]=first;
                second=first;
            }
            else if(num>second && num!=first){
                second=num;
            }
        }
        return second;

     

    public static void main(String[] args) {
        int[] arr = {10, 20, 4, 45, 99, 99};
        System.out.println("Second Largest Element: " + findSecondLargest(arr));
    }
}
