import java.util.ArrayList;

public class StudentUtil1 {

    private StudentUtil1(){}

    public static int getMaxAge(ArrayList<Stu2> list){
        int max=list.get(0).getAge();
        for(int i=0;i<list.size();i++){
            int tempAge=list.get(i).getAge();
            if(tempAge>max){
                max=tempAge;
            }
        }
        return max;
    }
}
