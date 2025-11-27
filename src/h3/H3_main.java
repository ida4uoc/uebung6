package h3;

public class H3_main {
    public static void main(String[] args){
        int[] a = {1,2,3,2,4};
        int[] b = {2,1,2,4,3};
        int[] c = {1,1,2,3};

        //Teste Methode durch Ausgabe

        System.out.println(compareArraysVal(a,b) );
        System.out.println(compareArraysVal(b,a) );
        System.out.println(compareArraysVal(b,b) );
        System.out.println(compareArraysVal(c,b) );


    }

    public static boolean compareArraysVal(int[] a, int[] b){
        if(a.length!=b.length){
            return false;
        }

        int anzahlA = 0;
        int anzahlB = 0;

        for(int i = 0; i<a.length; i++){
            anzahlA = 0;
            anzahlB = 0;
            for( int j = 0; j<a.length; j++){
                if(a[j] == a[i]){
                    anzahlA = anzahlA+ 1;
                }
            }
            for(int j = 0; j<a.length; j++){
                if(b[j] == a[i]){
                    anzahlB = anzahlB + 1;
                }
            }
            if(anzahlA!=anzahlB){
                return false;
            }
        }
        return true;
    }
}
