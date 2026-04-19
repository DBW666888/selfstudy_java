package day_14;

import java.util.Random;

public class sort {
    public static void main(String[] args) {
        //int[] arr={6,2,4,9,5,7,3,1,8};

        int[] arr=new int[100000];
        Random r=new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i]=r.nextInt();
        }


        //冒泡排序(4125ms)
        long startTime1=System.currentTimeMillis();
        for (int i=0;i<arr.length-1;i++){
            for (int j=0;j<arr.length-1-i;j++){
                if (arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        //printArr(arr);
        long endTime1=System.currentTimeMillis();
        System.out.println(endTime1-startTime1);


//        //选择排序(3228ms)
//        long startTime2=System.currentTimeMillis();
//        for (int i = 0; i < arr.length-1; i++) {
//            for (int j = i+1; j < arr.length-1; j++) {
//                if (arr[i]>arr[j])
//                {
//                    int temp=arr[i];
//                    arr[i]=arr[j];
//                    arr[j]=temp;
//                }
//            }
//        }
//        //printArr(arr);
//        long endTime2=System.currentTimeMillis();
//        System.out.println(endTime2-startTime2);




//        //插入排序(794ms)
//        long startTime3=System.currentTimeMillis();
//        int startIndex=-1;
//        for (int i = 0; i < arr.length-1; i++) {
//            if(arr[i]>arr[i+1]){
//                startIndex=i+1;
//                break;
//            }
//        }
//
//        for (int i = startIndex; i < arr.length-1; i++) {
//            int index=i;
//            while (index > 0 && arr[index] < arr[index-1]){
//                int temp=arr[index];
//                arr[index]=arr[index-1];
//                arr[index-1]=temp;
//                index--;
//            }
//        }
//        //printArr(arr);
//        long endTime3=System.currentTimeMillis();
//        System.out.println(endTime3-startTime3);


//        //递归求和
//        System.out.println(getSum(100));




//        //快速排序(12ms)
//        long startTime4=System.currentTimeMillis();
//        quickSort(arr,0, arr.length-1);
//        //printArr(arr);
//        long endTime4=System.currentTimeMillis();
//        System.out.println(endTime4-startTime4);

    }

    public static void printArr(int[] arr){
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static int getSum(int num){
        if(num==1)
            return 1;
        return num+getSum(num-1);
    }

    public static void quickSort(int[] arr,int i,int j){
        int start=i;
        int end=j;

        if (start > end){
            //递归的出口
            return ;
        }

        int baseNum=arr[i];//定义基准数为开始索引所指向的数

        while (start != end){
            while (true){
                if (start >= end || arr[end]<baseNum){//end往前找
                    break;
                }
                end--;
            }

            while (true){
                if(start >= end || arr[start]>baseNum){//start往后找
                    break;
                }
                start++;
            }

            //当开始索引的值大于基准数或结束索引的值大于基准数时，跳出循环并令其做交换
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
        }

        //当开始和结束索引相等时，跳出循环并令基准数归位
        int temp=arr[i];
        arr[i]=arr[start];
        arr[start]=temp;

        //确定基准数右边的范围并重复
        quickSort(arr,i,start-1);
        //确定基准数左边的范围并重复
        quickSort(arr,start+1,j);
    }
}
