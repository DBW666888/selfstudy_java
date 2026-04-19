package Sport;

public class PingpangCoach extends Coach implements English{
    public PingpangCoach() {
    }

    public PingpangCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void teach() {
        System.out.println("乒乓球教练教如何打乒乓球！");
    }

    @Override
    public void speakEnglish() {
        System.out.println("乒乓球教练学习说英语！");
    }
}
