package in.aashuit.demo;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class BubbleSort {
    public static void main(String[] args) {
        //int [] arr={31,5,7,45,60,4};
        int [] arr ={1,0,2,0,1,2};
        BubbleSort bs = new BubbleSort();
        bs.bubbleSort(arr);

    }
        /*ArrayList<Integer> arrylst = new ArrayList<>();
        arrylst.add(31);
        arrylst.add(5);
        arrylst.add(7);
        arrylst.add(45);
        arrylst.add(60);
        arrylst.add(4);
        System.out.println("Before Sorting :"+arrylst);
        Collections.sort(arrylst);
        System.out.println("After Sorting :"+ arrylst);

        */
        /*
        int [] arr={31,5,7,45,60,4};
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

        }
        for(int p: arr){
            System.out.print(p+", ");
        }
    }
    */
    public void bubbleSort(int [] arr){
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-1; j++) {
                if (arr[j] > arr[j+1]) {.i
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        Arrays.stream(arr).forEach(System.out::println);
    }
}
