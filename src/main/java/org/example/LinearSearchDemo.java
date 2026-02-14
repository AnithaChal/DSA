package org.example;


public class LinearSearchDemo {
    public static void main(String[] args) {

        int [] numbers = new int[100];
        int target = 100;
        int target1 = 100;
        int result = linearSearch(numbers, target); // Linear Search
        int result1 = binarySearch(numbers, target1); // Binary Search

        System.out.println("The element found at the index in the Linear Search" +result);
        System.out.println("The element found at the index in the Binary Search" +result1);
    }

    public static int binarySearch(int[] numbers, int target1) {
        int left = 0;
        int right = numbers.length-1;
        int steps=0;

        while (left<right){
            steps++;
            int mid = (left+right)/2;
            if(numbers[mid] == target1) {
                System.out.println("Number of steps taken in Binary" +steps); // To find the number of the steps taken of an algorithm
                return mid;
            }
            else if (numbers[mid]<target1){
                left = mid+1;
            }
            else
                right = mid-1;

        }
        System.out.println("Number of steps taken in Binary" +steps);
        return -1;
    }

    public static int linearSearch(int[] numbers, int target) {
        int steps= 0;
        for (int i =0; i<numbers.length; i++){
            steps++;
            if(numbers[i]==target){
                System.out.println("Number of steps taken in Linear" +steps);
                return i;
            }
        }
        System.out.println("Number of steps taken in Linear" +steps);
        return -1;
    }
}
