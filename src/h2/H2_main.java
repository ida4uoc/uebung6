package h2;

public class H2_main {
    public static void main(String[] args){
        int[] x = {2,3,4};
        int[] y = {2,3,4};
        int[] z = {2};
        int[] b = {1};

        //Teste Methode durch Ausgabe

        System.out.println(compareArrays(x,y) );
        System.out.println(compareArrays(y,x) );
        System.out.println(compareArrays(y,y) );
        System.out.println(compareArrays(z,b) );



    }
    public static boolean compareArrays(int[] a, int[] b){
        if(a.length != b.length){
            return false;
        }
        for(int i = 0; i<a.length; i++){
            if(a[i]!=b[i]){
                return false;
            }
        }
        return true;
    }
}
