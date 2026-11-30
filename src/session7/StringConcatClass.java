package session7;

public class StringConcatClass {

    static void main() {

        String code1 = "Prod123";
        String code2 = new String("Prod123");
        String code3 = "Prod123";
        String code4 = "Prod";

        code4 = code4 + "12";
        System.out.println("valoarea lui code 4: " + code4);

        System.out.println("comparam code1 cu code4: " + (code1.equals(code4)) );
        System.out.println("comparam code1 cu code3: " + (code1.equals(code3)) );
        System.out.println("comparam code1 cu code2: " + (code1.equals(code2)) );


    }

}
