import java.util.Scanner;

public class JudgePass {

    public static void main(String[] args) {
        
        String CorrectPass = "123546789abcdefghijklmnopqrstuvwxyz";
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("パスワードを入力してください。");
        Warning warning = new Warning();
        
        while(true) {
            Warning.showPassCaution();
            
            System.out.println("パスワードを入力してください");
            String input = scanner.nextLine();
            
            if(input.equals(CorrectPass)) {
                System.out.println("ログインに成功しました");
                break;
            } else {
                warning.showFailPass();
            }
        }
        scanner.close();
    }
}