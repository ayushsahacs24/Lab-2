import java.util.*;
class Student{
        int marks[] = new int[5];
        int cred[] = new int[5];
        String name;
        String usn;
        int i=0;
            public int accept(){
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter name and usn");
            name=sc.nextLine();
            usn=sc.nextLine();
            System.out.println("Enter number of subjects");
            int n=sc.nextInt();
            for(int i=0;i<n;i++){
                System.out.println("Enter marks and creds for subj" + (i+1));
                marks[i]=sc.nextInt();
                cred[i]=sc.nextInt();
            }
            return n;
        }
        public double calculate(int n){
            int t=0,s=0,grade;
            for(i=0;i<n;i++){
                if(marks[i]==100)
                    grade=10;
                else if(marks[i]==0)
                    grade=0;
                else
                    grade=(marks[i]/10)+1;
                t+=cred[i]*grade;
                s+=cred[i];
            }
            return t/s;
        }
        public void display(double SG){
            System.out.printf("Name: %s\nUSN = %s\nSgpa = %.2f",name,usn,SG);
        }
    public static void main(String[] args) {
        Student s = new Student();
        int num = s.accept();
        double SG=s.calculate(num);
        s.display(SG);
    }
}

