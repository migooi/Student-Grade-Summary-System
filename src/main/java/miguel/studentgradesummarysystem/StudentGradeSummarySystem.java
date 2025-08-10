
package miguel.studentgradesummarysystem;


public class StudentGradeSummarySystem {

    public static void main(String[] args) {
        System.out.println("Good Morning!! This are the grades of the Student.");
        
        String name = ("Alex Cruz");
        int Math= 88;
        int Science = 90;
        int English = 85;
        
        int Subjects = 3;
        
        double Average = (Math + Science + English)/Subjects;
        
        int roundedAverage = (int) Average;
        
        int PassingGrade = 75;
        
        boolean pass = Average >= PassingGrade;
        
        char remarks = pass ? 'P' : 'F';
        
        System.out.println("Student Name: " + name);
        System.out.println("Grade in Math: " + Math);
        System.out.println("Grade in Science: " + Science);
        System.out.println("Grade in English: " + English);
        System.out.println("Grade Average: " + Average);
        System.out.println("Rounded Average: " + roundedAverage);
        System.out.println("Passed: " + pass);
        System.out.println("Remarks: " + remarks);
        
    }
}
