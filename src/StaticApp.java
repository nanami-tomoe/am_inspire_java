import lgcns.domain.stat.StaticDemo;

public class StaticApp {

    /*
    - 클래스에 정의된 (변수 + 메서드) => 인스턴스
    - 예외) static 
    - static 키워드가 정의된 (변수 + 메서드) => 클래스 
    - 메모리에 로딩되는 시차가 발생(클래스 소유 -> 인스턴스 소유)
    - non-static(인스턴스소유) -> static 접근가능
    - static -> non-static(인스턴스소유) 접근불가능 
    */
    
    public static void main(String[] args) {
        // aryPrt(); 
        StaticDemo.commonUtils();  

        StaticDemo demo = new StaticDemo();
        demo.instanceParts();

    }

    public void aryPrt() {
        System.out.println(">>>> aryPrt() ") ; 
    }

}
