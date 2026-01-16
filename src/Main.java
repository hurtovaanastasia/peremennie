import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("Введите числа.");
        Scanner in = new Scanner(System.in);
        System.out.print("Введите число a: ");
        int a = in.nextInt();
        System.out.print("Введите число b: ");
        int b = in.nextInt();
        System.out.print("Введите число c: ");
        int c = in.nextInt();
        int[] nums = new int[]{a, b, c};
        boolean check = false;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 5 == 0) {
                System.out.println("Число " + nums[i] + " кратно 5.");
                check = true;
            }
        }
        if (!check) {
            System.out.println("Нет значений, кратных 5.");
        }
        System.out.println("Целочисленный результат выражения a/b = " + (a / b));
        System.out.println("Результат выражения a/b = " + ((double) a / b) + " (с плавающей точкой)");
        System.out.println("Результат выражения a/b = " + Math.ceil((double) a / b) + " (округленный в большую сторону)");
        System.out.println("Результат выражения a/b = " + Math.floor((double) a / b) + " (округленный в меньшую сторону)");
        System.out.println("Результат выражения a/b = " + Math.round((double) a / b) + " (округленный математическим округлением)");
        System.out.println("Остаток выражения b/c = " + (b % c));
        System.out.println("Наименьшее число из a и b " + Math.min(a, b));
        System.out.println("Наибольшее число из b и c " + Math.max(b, c));
    }
}