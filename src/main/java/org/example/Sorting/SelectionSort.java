package org.example.Sorting;

public class SelectionSort {
    public static void main(String[] args) {
        int nums[] = {3,2,6,1,9,5,6};
        int size = nums.length;
        int minIndex = -1; // default value
        int temp = 0;

        // Before Sorting
         for(int num : nums){
             System.out.print(num +" ");
         }

        // first loop is for swapping
        for(int i=0; i<size-1; i++){
            minIndex = i;
            // second loop is to find the smallest element in the array
            for(int j=i+1; j<size; j++){
                if(nums[minIndex]>nums[j])
                    minIndex = j;
            }
            temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i]= temp;

            System.out.println();
            for(int num : nums){
                System.out.print(num +" ");
            }
            System.out.println();
        }

        System.out.println();
        // After Sorting
        for(int num : nums){
            System.out.print(num +" ");
        }
    }
}
