package _2_Phone;

public class Phone {
    //이름(name)과 전화번호(tel) 필드, 주소(address), 생성자 및 필요한 메소드를 가진 Phone 클래스를 작성하고

    //각 변수선언
    String name; //이름
    String tel; //전화번호
    String address; //주소

    //생성자 선언
    public Phone(String name, String tel, String address) {
        this.name = name;
        this.tel = tel;
        this.address = address;
    }

    // 메소드
    public void showInfo(){
        System.out.println(name + "의 번호와 주소는 " + tel + "," + address + "입니다.");
    }

    public String getName() {
        return name;
    }

    public String getTel() {
        return tel;
    }

    public String getAddress() {
        return address;
    }
}
