package h1;

public class H1_main {
    public static void main(String[] args){
        int[] x = {2,3,4};
        int[] y = {4,3,2};
        int[] z = {2};
        int[] b = {1};

        //Teste Methode durch Ausgabe

        System.out.println(isMirrorArray(x,y));
        System.out.println(isMirrorArray(y,x));
        System.out.println(isMirrorArray(x,z));
        System.out.println(isMirrorArray(z,b));


    }



    public static boolean isMirrorArray(int[] a, int[] b){
        if(a.length != b.length){
            return false;
        }
        for(int i = 0; i<a.length; i++){
            if(a[i]!=b[a.length-1-i]){
                return false;
            }
        }
        return true;
    }
}
