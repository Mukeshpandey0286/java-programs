package DSA.String;

public class stringLastSize {
    public static void main(String[] args) {
        String m = "Hey i am mukesh";
            string s = new string();
            s.stringConcat(m);
    }
}
class string{
    public static void stringConcat(String m){
        int count =0;
        String last = m.substring(m.lastIndexOf(" ")+1);
        int size = last.length();
        System.out.println("string :- "+last + "size is :- " + size);
    }
}