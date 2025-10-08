import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[]numbers=new int[10];
        numbers=new int[]{3,5,8,3,2};
        for(int num:numbers){
            num=num+1;
        }
int sortedNumbers= Arrays.sort(numbers);
    }
}