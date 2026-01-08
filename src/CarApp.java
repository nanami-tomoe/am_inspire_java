import lgcns.domain.car.Car;

public class CarApp {

    public static void main(String[] args) {
        
        /*
        Quiz)
        - 본인의 드림카를 만들어 본다면?
        - Car 타입의 객체생성 후 인스턴스소유의 maker, model, price 에 접근하여 드림카를 만들고
        - 드림카 정보를 확인하기 위해서 메서드를 호출한다면?
        */
        Car car = new Car() ; 
        
        car.setMaker("아우디");
        car.setModel("A8");
        car.setPrice(16000000); 

        System.out.println(">>> info ");
        String info = car.dreamCarInfo() ; 
        System.out.println(info); 

        // 인스턴스 소유의 메서드 호출
        car.drive();
        String repaire = car.repaire();
        System.out.println( repaire ); 
        String speed = car.speed(200);
        System.out.println( speed ); 
        car.performence("고급휘발유"); 
        
    }

}


