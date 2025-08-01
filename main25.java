public class main25 {
    public static int check(int n){
        while(n>100){
         String sc = Integer.toString(n);
         StringBuilder result = new StringBuilder();
         for(int i=0; i<sc.length()-1;i++){
            int diff = Math.abs(sc.charAt(i)-sc.charAt(i+1));
            result.append(diff);
         }  
         n = Integer.parseInt(result.toString()) ;
        }
        return n;
    }
public static void main(String[] args) {
   int value =6928;
    System.out.println(check(value));
    
}
}