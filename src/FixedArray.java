import java.util.Scanner;

class FixedArray{
    int count=0;
    int[] arr;

    public FixedArray(int size) {
        arr=new int[size];
    }

    //time O(count), space O(1)
    public void getArray() {
        System.out.print("[ ");
        for(int i=0; i<count; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(" ]");
    }

    //time O(1), space O(1)
    public void get(int p) {
        if(p<count) {
            System.out.println(arr[p]);
        }
    }

    //time O(count), space O(1)
    public void add(int e) throws ArrayIndexOutOfBoundsException {
        arr[count] = e;
        count++;
        getArray();
    }

    // Inserts e at index p by appending e at the end,
    // then swapping it left one step at a time until it reaches p.
    //time O(n), space O(1)
//    public void insertAt(int p, int e) {
//        if(p>=0 && p<=count && count<arr.length) {
//            count++;
//            arr[count - 1] = e;
//            for (int j = count-1; j>p; j--) {
//                int temp = arr[j];
//                arr[j] = arr[j - 1];
//                arr[j - 1] = temp;
//            }
//            getArray();
//        }
//    }

    // Inserts e at index p by shifting elements p..count-1 one slot right (back to front),
    // then writing e into the gap.
    // time O(n), space O(1)
    public void insertAt(int p, int e) {
        if(p>=0 && p<=count && count<arr.length) {
            count++;
            for (int j = count - 1; j > p; j--) {
                arr[j] = arr[j - 1];
            }
            arr[p]=e;
            getArray();
        }
    }

    //time O(1), space O(1)
    public void set(int p, int e) throws ArrayIndexOutOfBoundsException{
        if(p<count) {
            arr[p] = e;
            getArray();
        }
    }

    // Swap version: bubbles arr[p] to the end with adjacent swaps, then count-- hides it.
    // Time O(n), 3 writes per step, no duplicate left. Space O(1).
    public void removeAt(int p) {
        if(p>=0 && p<count) {
            while(p<count-1) {
                int temp = arr[p];
                arr[p] = arr[p + 1];
                arr[p + 1] = temp;
                p++;
            }
            count--;
        }
        getArray();
    }
    // Shift version: copies arr[p+1..count-1] one slot left over arr[p],
    // then count-- drops the duplicate last slot. Time O(n), 1 write per step.
    // Space O(1).
//    public void removeAt(int p) {
//        if(p>=0 && p<count) {
//            while(p<count-1) {
//                arr[p] = arr[p+1];
//                p++;
//            }
//            count--;
//            getArray();
//        }
//    }

    public static void main(String[] args) {
        FixedArray fa = new FixedArray(5);
        fa.add(1);
        fa.add(2);
        fa.add(3);
        fa.insertAt(0,9);
        fa.insertAt(2,8);
        fa.removeAt(0);
        fa.insertAt(4,7);
        fa.removeAt(2);
        fa.set(1, 6);
        fa.get(1);
    }
}