//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//添加一行注释这是修改后的代码
public class Main {

    public static String addLargeNumbers(String num1, String num2) {
        StringBuilder result = new StringBuilder();

        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry > 0) {
            int digit1 = (i >= 0) ? num1.charAt(i) - '0' : 0;
            int digit2 = (j >= 0) ? num2.charAt(j) - '0' : 0;

            int sum = digit1 + digit2 + carry;
            carry = sum / 10;
            result.append(sum % 10);

            i--;
            j--;
        }

        return result.reverse().toString();
    }

    public static void main(String[] args) {
        String num1 = "999999999999999999999999999999";
        String num2 = "123456789012345678901234567890";

        System.out.println("数字1: " + num1);
        System.out.println("数字2: " + num2);
        System.out.println("相加结果: " + addLargeNumbers(num1, num2));

        System.out.println();

        String num3 = "123456789012345678901234567890123456789";
        String num4 = "987654321098765432109876543210987654321";

        System.out.println("数字1: " + num3);
        System.out.println("数字2: " + num4);
        System.out.println("相加结果: " + addLargeNumbers(num3, num4));
    }
}
