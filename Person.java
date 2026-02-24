package week06;

class Person{
    private String firstName;
    private String lastName;
    private String gender;
    public Person(String firstName, String lastName, String gender){
        this.firstName=firstName;
        this.lastName=lastName;
        this.gender=gender;
        toString(){ 
            return "First Name: "+this.firstName+" Last Name: "+this.lastName+" Gender: "+this.gender;
        }
    }
    public boolean equals(Person p){
        if(this.firstName.equals(p.firstName) && this.lastName.equals(p.lastName) && this.gender.equals(p.gender)){
            return true;
        }
        else{
            return false;
        }
    }
}
class Teacher extends Person{
    private String department;
    private String courses;
    public Teacher(String firstName, String lastName, String gender, String department, String courses){
        this.department=department;
        this.courses=courses;
        toString(){
            return "Department: "+this.department+" Courses: "+this.courses;
        }
    }
    public boolean equals(Teacher t){
        if(this.department.equals(t.department) && this.courses.equals(t.courses)){
            return true;
        }
        else{
            return false;
        }
    }
}
