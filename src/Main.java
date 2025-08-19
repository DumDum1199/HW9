//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Задача 1//
        int [] mass = {561,2664,5646,721,3235};
        int sum=0;
        for (int i:mass){
            sum+=i;
        }
        System.out.println("Сумма трат за месяц составила "+sum+" рублей");

        //Задача 2//
        int max = 0;
        int min = mass[0];
        for (int i: mass){
            if (i>max){
                max=i;
            }
            if (min>i){
                min=i;
            }
        }
        System.out.println("Минимальная сумма трат за неделю составила "+min+" рублей. Максимальная сумма трат за неделю составила "+max+" рублей");

        //Задача 3//
        double middle=0;
        for (int i:mass){
            middle +=i;
        }
        System.out.println("Средняя сумма трат за месяц составила "+middle/mass.length+" рублей");

        //Задача 4//
        char[] reverseFullName = { 'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        int length = reverseFullName.length;
        for (int i = 0; i < length;i++){
            char start = reverseFullName[i];
            char finish = reverseFullName[length-1-i];
           if (length-i<=i)
               break;
            reverseFullName [i] = finish;
            reverseFullName [reverseFullName.length-1-i] = start;
        }
        System.out.println(reverseFullName);
    }
}