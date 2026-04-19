package Sport;

public class Test {
    public static void main(String[] args) {
        PingpangSporter pps = new PingpangSporter("lsw",23);
        System.out.println(pps.getName()+","+pps.getAge());
        pps.study();
        pps.speakEnglish();

        BasketballSporter bbs = new BasketballSporter("lsh",30);
        System.out.println(bbs.getName()+","+bbs.getAge());
        bbs.study();

        PingpangCoach ppc = new PingpangCoach("lgl",50);
        System.out.println(ppc.getName()+","+ppc.getAge());
        ppc.teach();
        ppc.speakEnglish();

        BasketballCoach bbc = new BasketballCoach("ym",50);
        System.out.println(bbc.getName()+","+bbc.getAge());
        bbc.teach();
    }
}
