package day_14;

public class search {
    public static void main(String[] args) {
        /*
        int[] arr = {11,22,33,44,55,66};
        int num=222;
        System.out.println(basicSearch(arr,num));
         */

        int[] arr = {11,22,33,44,55,66};
        int num=33;
        System.out.println(binarySearch(arr,num));
    }

    //基本查找
    public static boolean basicSearch(int[] arr,int num){
        for (int i=0;i<arr.length;i++){
            if (arr[i]==num)
                return true;
        }
        return false;
    }

    //二分查找
    public static int binarySearch(int[] arr,int num){
        int min=0;
        int max=arr.length-1;
        while (true){
            if (min>max){
                return -1;
            }

            int mid=(min+max)/2;

            if (arr[mid]>num){
                max=mid-1;
            }
            else if(arr[mid]<num){
                min=mid+1;
            }
            else {
                return mid;
            }
        }
    }
}
