import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Уважаемый наставник представляю Вашему вниманию домашнее задание "
                + "к уроку за 27 февраля 2026г. ");
        System.out.println();

        System.out.println("Задача №1 ");
        int[] one = new int[]{1, 2, 3};
        double[] two = {1.57, 7.654, 9.986};
        int[] thre = {16, 8, 56, 556};

        System.out.println();
        System.out.println("Задача №2 ");
        for (int i = 0; i < one.length; i++) {
            if (i == one.length - 1) {
                System.out.println(one[i]);
            } else {
                System.out.print(one[i] + ", ");
            }
        }
        for (int i = 0; i < two.length; i++) {
            if (i == two.length - 1) {
                System.out.println(two[i]);
            } else {
                System.out.print(two[i] + ", ");
            }
        }
        for (int i = 0; i < thre.length; i++) {
            if (i == thre.length - 1) {
                System.out.println(thre[i]);
            } else {
                System.out.print(thre[i] + ", ");
            }
        }

        System.out.println();
        System.out.println("Задача №3 ");
        for (int i = (one.length - 1); i >= 0; i--) {
            if (i == 0) {
                System.out.println(one[i]);
            } else {
                System.out.print(one[i] + ", ");
            }
        }
        for (int i = (two.length - 1); i >= 0; i--) {
            if (i == 0) {
                System.out.println(two[i]);
            } else {
                System.out.print(two[i] + ", ");
            }
        }
        for (int i = (thre.length - 1); i >= 0; i--) {
            if (i == 0) {
                System.out.println(thre[i]);
            } else {
                System.out.print(thre[i] + ", ");
            }
        }

        System.out.println();
        System.out.println("Задача №4 ");
        for (int i = 0; i < one.length; i++) {
            if ((one[i] + 1) % 2 == 0) {
                one[i] += 1;
            }
        }
        System.out.println(Arrays.toString(one));

    }
}