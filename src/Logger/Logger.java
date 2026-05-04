package Logger;
import java.util.Date;
public class Logger {
    /**
     * @author zcygod
     * 日志记录类，Logger(日志类型，日志内容)，传参传String
     */
    public Logger(String 日志类型,String 日志内容){
        System.out.println("[" +new Date()+" " +日志类型+"] "+日志内容);

    }
}
