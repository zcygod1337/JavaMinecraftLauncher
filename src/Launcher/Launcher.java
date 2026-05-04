package Launcher;
public class Launcher { //仅init
    String name="zcygod";
    String Version="";
    // 在调用Launcher之前一定要判断name==null!!
    String Java_path="";
    public Launcher(String Version,String name) {
        //留着先不写这个方法

    }

    boolean compareVersion(String VersionA, String VersionB){
        //这个是他妈用于判断版本是不是在1.13以上,是不是要换java ，返回为判断a>b的结果 cmp(a,"1.13");
        if(VersionA.equals(VersionB)){
            return true;
        }
        String[] VerA = VersionA.split("\\.");//分割出来然后一位一位比较
        String[] VerB = VersionB.split("\\.");
        //靠他妈没加\\成正则表达式了
        //如果没有了就取0： 比如 1.13.2比较1.13 其实是 1.13.2比较1.13.0
        for (int i=0;i<Math.max(VerA.length, VerB.length);i++) {
            int A, B;
            if (i<VerA.length) A = Integer.parseInt(VerA[i]);
            else A = 0;
            if (i<VerB.length) B = Integer.parseInt(VerB[i]);
            else B=0;
            if(A!=B) continue;
            return A>B;
        }

        return true;
    }
}
