package string;

public class updateAllEvenPostion {
    public static void main(String[] args) {
        String s= "viveksharma";
        String str= "";

        for (int i = 0; i <s.length() ; i++) {
            if (i%2==0) str+='#';
            else str+=s.charAt(i);
        }
        System.out.println(str);
    }
}
