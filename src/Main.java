
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        var value = """
                {"name": "João","age" : 18}""";
        Map<String, String> map = new HashMap<>();
        value = value.replace("{", "").replace("}","").replace("\"", "");
        var valueArr = value.split(",");
        for (var v : valueArr) {
            var keyValue = v.split(":");
            map.put(keyValue[0], keyValue[1]);
        }
        System.out.println(map);
        }




     // System.out.println(value.substring(7, 12));


     //   System.out.println(value.trim());
        //    System.out.println(value.startsWith("ja"));
     //   System.out.println(value.endsWith("va"));
      // System.out.println(value.contains("V"));
     //System.out.println(value.indexOf("j", 1));
     //System.out.println(value.toUpperCase());
      //System.out.println(value.toLowerCase());

       // var values = value.split(";", 2);
       // for (var v : values){
       //     System.out.println(v);
       // }
    }

