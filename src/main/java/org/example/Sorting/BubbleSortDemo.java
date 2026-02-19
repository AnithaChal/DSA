package org.example.Sorting;

import java.util.Arrays;

public class BubbleSortDemo {
    public static void main(String[] args) {

        int numbers[] = {5, 3, 8, 1, 2, 9, 11};
        int size = numbers.length;
        int temp =0;
        System.out.println("Before Sorting:");
        // Before Sorting
        for (int n : numbers){
            System.out.print(n + " ");
        }

        System.out.println();

        System.out.println("After Sorting:");
        // Bubble Sorting
        // Iteration loop
        for (int i =0; i<size; i++){
            // swapping loop
            for (int j =0; j<size-i-1; j++){ // to save time we are checking second to last element since last elements already sorted. just to save the time in the iteration.
                if ((numbers[j] > numbers[j+1])){
                    temp= numbers[j];
                    numbers[j] = numbers[j+1];
                    numbers[j+1] = temp;
                    System.out.println(Arrays.toString(numbers));
                }
            }
        }

        // After Sorting
        for(int n : numbers){
            System.out.print(n + " ");
        }
    }
}
