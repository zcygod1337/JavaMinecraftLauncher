package Download;
import Logger.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.regex.*;
public class download {
    public download(){
        new Logger("download","download类加载成功");
    }
    public Boolean download_version(String version){


        return false;
    }
    public String[] getVersion(){
        String needSearch = "\"type\": \"release\"";
        String json=null;
        String[] versions=new String[(int)1e4];
        int indexversions=0;
        int index=0;
        URL url = null;
        try {
            url = new URL("https://launchermeta.mojang.com/mc/game/version_manifest.json");
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(
                    new InputStreamReader(url.openStream())
            );
            json=reader.readLine();
//            System.out.println(reader.readLine());
            reader.close();

            new Logger("download","获取json成功");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(json);
        //-------------------获取json
        //显示快速修复->快速修复->显示快速修复->快速修复->显示快速修复->快速修复->显示快速修复->快速修复->显示快速修复->快速修复->显示快速修复->快速修复->显示快速修复->快速修复->显示快速修复->
        //↑我写代码的方式
//        while(true){
//            //我将成为史无前例第一人使用indexof手动解析json
//            index = json.indexOf(needSearch, index);//找下一个版本位置
//            if(index==-1){
//                new Logger("Download","读取完毕或者没读取到");
//                break;
////                throw new RuntimeException("?????");
//            }
//            int idStart = json.lastIndexOf("\"id\":\"", index);
//            if (idStart != -1) {
//                idStart += 6;
//                int idEnd = json.indexOf("\"", idStart);  // 找到结束引号
////                versions.add(json.substring(idStart,idEnd));
//                versions[indexversions]=json.substring(idStart,idEnd);
//                indexversions++;
//            }
//            index++;
//        }
//        new Logger("download","json切割完毕获得了"+indexversions);
//        return versions;
        // power by deepseek ↓，因为他妈手动切割不工作
        Pattern pattern = java.util.regex.Pattern.compile("\"id\": \"([^\"]+)\", \"type\": \"release\"");
        Matcher matcher = pattern.matcher(json);

        while (matcher.find()) {
            versions[indexversions]=(matcher.group(1));
            indexversions++;
            new Logger("download", "找到release版本: " + matcher.group(1));
        }

        new Logger("Download", "读取完毕，共找到" + indexversions + "个release版本");
        return versions;
    }
}