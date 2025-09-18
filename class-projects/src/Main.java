//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public int factorial (int n){
        if(n==0) return 1;
        int result=1;
        for(int i=1;i<=n;i++){
            result=result*i;
        }
        return result;
    }



    public static void main(String[] args){
    }
}