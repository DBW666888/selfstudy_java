public class StudentTest1 {
    public static void main(String[] args) {
        Student[] arr = new Student[3];
        Student stu1 = new Student(1,"张三",23);
        Student stu2 = new Student(2,"李四",24);
        Student stu3 = new Student(3,"王五",25);

        arr[0] = stu1;
        arr[1] = stu2;
        arr[2] = stu3;

        Student  stu4 = new Student(4,"赵六",26);

        boolean flag=ifExit(arr,4);
        if(flag){
            System.out.println("id已存在，请修改后再添加！");
        }
        else {
            int count=getCount(arr);
            if (count==arr.length){
                Student[] newArr = createArr(arr);
                newArr[count]=stu4;
                printArr(newArr);
            }
            else {
                arr[count]=stu4;
                printArr(arr);
            }
        }
    }

    public static void printArr(Student[] arr){
        for (int i=0;i<arr.length;i++){
            if (arr[i]!=null){
                System.out.println(arr[i].getId()+" "+arr[i].getName()+" "+arr[i].getAge());
            }
        }
    }

    public static Student[] createArr(Student[] arr){
        Student[] newArr = new Student[arr.length+1];
        for (int i=0;i<arr.length;i++){
            newArr[i]=arr[i];
        }
        return newArr;
    }

    public static int getCount(Student[] arr) {
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                count++;
            }
        }
        return count;
    }

    public static boolean ifExit(Student[] arr,int id){
        for(int i=0;i<arr.length;i++){
            Student stu = arr[i];
            if (arr!=null && stu.getId()==id){
                return true;
            }
        }
        return false;
    }
}
