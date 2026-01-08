package lgcns.domain.car;

public class Car {

    private String   maker, model;
    private int      price ;

    public Car() {
    }

    public Car(String maker, String model, int price) {
        this.maker = maker;
        this.model = model;
        this.price = price;
    }
    
    public void setMaker(String maker) {
        this.maker = maker;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public void setPrice(int price) {
        this.price = price;
    }

    public String getMaker() {
        return maker;
    }
    public String getModel() {
        return model;
    }
    public int getPrice() {
        return price;
    } 

    ///////////////////////////////////////////////
    public String dreamCarInfo() {
        return "제조사는 : "+maker+" 이고 모델은 : "+model+" 이며 가격은 : "+price+" 입니다." ; 
    }

    public void drive() {
        System.out.println("매개변수 X , 반환타입 X 유형") ;     
    }

    public String repaire() {
        System.out.println("매개변수 X , 반환타입 O 유형") ;     
        return "차량이 수리되었습니다."; 
    }

    public String speed(int speed) {
        System.out.println("매개변수 O , 반환타입 O 유형") ;
        return "과속중입니다." ;     
    }
    
    public void performence(String fuel) {
        System.out.println("매개변수 O , 반환타입 X 유형") ; 
    }





    
}
