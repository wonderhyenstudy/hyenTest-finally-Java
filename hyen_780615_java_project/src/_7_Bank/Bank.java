package _7_Bank;

public class Bank {
    String name;
    int num ;

    public Bank(String name, int num) {
        this.name = name;
        this.num = num;
    }

    public void show (){
        System.out.println("(" + name + ">" + num + "원)");
    }
}
