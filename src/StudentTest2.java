public class StudentTest2 {
    public static void main(String[] args) {
        Student[] arr = new Student[3];
        Student stu1 = new Student(1,"张三",23);
        Student stu2 = new Student(2,"李四",24);
        Student stu3 = new Student(3,"王五",25);

        arr[0] = stu1;
        arr[1] = stu2;
        arr[2] = stu3;

        //deleteArr(arr);
        changeArr(arr);


    }

    public static void changeArr(Student[] arr){
        int index=getIndex(arr,1);
        if(index==-1){
            System.out.println("id不存在，修改失败！");
        }
        else{
            int newAge=arr[index].getAge()+1;
            arr[index].setAge(newAge);
            printArr(arr);
        }
    }

    public static void deleteArr(Student[] arr){
        int index=getIndex(arr,0);
        if(index==-1){
            System.out.println("id不存在，删除失败！");
        }
        else {
            arr[index]=null;
            printArr(arr);
        }
    }

    public static void printArr(Student[] arr){
        for (int i=0;i<arr.length;i++){
            if (arr[i]!=null){
                System.out.println(arr[i].getId()+" "+arr[i].getName()+" "+arr[i].getAge());
            }
        }
    }

    public static int getIndex(Student[] arr,int id){
        for (int i=0;i<arr.length;i++){
            if (arr[i]!=null && arr[i].getId()==id){
                return i;
            }
        }
        return -1;
    }

}
