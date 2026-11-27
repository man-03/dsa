import java.util.Arrays;

public class DynamicArray {
    int count=0;
    int[] arr;

    public DynamicArray(int size) {arr=new int[size];}

    public void length() {
        System.out.println(arr.length);
    }

    public void getArray() {
        System.out.print("[ ");
        for(int i=0; i<count; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(" ]");
    }

    public void get(int p) {
        if(p<count) {
            System.out.println(arr[p]);
        }
    }

    public void add(int e) {
        if(count == arr.length) {
//            int[] temp = new int[arr.length*2];
//            System.arraycopy(arr, 0, temp, 0, arr.length);
            int[] temp = Arrays.copyOf(arr, arr.length * 2);
            arr=temp;
        }
        arr[count++]=e;
        getArray();
    }

    public void insertAt(int p, int e) {
        if(p>=0 && p<=count && count<arr.length) {
            count++;
            for (int j = count - 1; j > p; j--) {
                arr[j] = arr[j - 1];
            }
            arr[p]=e;
            getArray();
        } else System.out.println("skipped");
    }

    public void set(int p, int e) throws ArrayIndexOutOfBoundsException{
        if(p<count) {
            arr[p] = e;
            getArray();
        }
    }

    public void removeAt(int p) {
        if(p>=0 && p<count) {
            while(p<count-1) {
                arr[p] = arr[p+1];
                p++;
            }
            count--;
            getArray();
        }
    }

    public static void main(String[] args) {
        DynamicArray da = new DynamicArray(5);
        da.add(10);
        da.add(20);
        da.add(30);
        da.add(40);
        da.add(50);
        da.length();
        da.insertAt(5, 60);
        da.length();
        da.add(60);
        da.length();
        da.insertAt(5, 100);
        da.length();
        da.removeAt(5);
        da.add(60);
        da.get(6);
        da.add(70);
        da.add(80);
        da.add(90);
        da.add(100);
        da.set(9, 200);
        da.getArray();
        da.length();
    }
}
