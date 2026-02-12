package StudentManagment;

public class Student {
    String fullName;
    String email;
    String studentId;

    public Student(String fullName,String email,  String studentId) {
        this.email = email;
        this.fullName = fullName;
        this.studentId = studentId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getInitials(){
        String[] parts = fullName.split(" ");
        StringBuilder result = new StringBuilder();
        for(String part : parts){
            result.append(part.charAt(0));
            result.append('.');
        }
        return result.toString().toUpperCase();
    }

    public boolean isValidEmail(){
        if(email.contains("@") && email.contains(".")){
            return true;
        }
        else{
            return false;
        }
    }

    public String maskStudentId(){
        if(studentId.length() <= 4){
            return studentId;
        }
        else{
            StringBuilder result = new StringBuilder(studentId);
            for(int i = 0; i<result.length()-4;i++){
                result.setCharAt(i,'*');
            }
            return result.toString();
        }
    }

    @Override
    public String toString() {
        return "Student->  " + " Name: " + getInitials() + " | Email: " + email + " | ID: "+ maskStudentId()   ;
    }
}
