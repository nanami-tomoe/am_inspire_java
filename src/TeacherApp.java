import lgcns.domain.user.Teacher;

public class TeacherApp {

    public static void main(String[] args) {
        Teacher tea  = new Teacher("jslim", 20, "isfj", "gwangju", true); 
        System.out.println(tea.name);
        System.out.println(tea.age);
        System.out.println(tea.mbti);
        System.out.println(tea.birthPlace);
        System.out.println(tea.isMarriage); 

        // tea.name = "jslim";
        // tea.age  = 20;
        // tea.mbti = "isfj";
        // tea.birtyPlace = "gwangju";
        // tea.isMarriage = true ;
        
        // System.out.println();
        // System.out.println(tea.name);
        // System.out.println(tea.age);
        // System.out.println(tea.mbti);
        // System.out.println(tea.birtyPlace);
        // System.out.println(tea.isMarriage); 



    }

}
