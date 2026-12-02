class PlaneOld
{
private int studentid =101;
private String name="Rahul";
private int age=22;
private String gender="Male";
private String email="rahul@gmail.com";
private long mobile=9554676874L;
private String address = "Pune";
private String course = "Java Full Stack";
private double fees = 25000.0;
private double percentage = 85.5;

public void setstudentid(int studentid)
{
this.studentid=studentid;
}
public int getstudentid()
{
 return studentid;
    }

    
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    
    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    
    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    
    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    
    public void setMobile(long mobile) {
        this.mobile = mobile;
    }

    public long getMobile() {
        return mobile;
    }

    
    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    
    public void setCourse(String course) {
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    
    public void setFees(double fees) {
        this.fees = fees;
    }

    public double getFees() {
        return fees;
    }

    
    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    public double getPercentage() {
        return percentage;
    }

    public static void main(String[] args) {

        PlaneOld p = new PlaneOld();

        
        System.out.println("Student ID: " + p.getstudentid());
        System.out.println("Name: " + p.getName());
        System.out.println("Age: " + p.getAge());
        System.out.println("Gender: " + p.getGender());
        System.out.println("Email: " + p.getEmail());
        System.out.println("Mobile: " + p.getMobile());
        System.out.println("Address: " + p.getAddress());
        System.out.println("Course: " + p.getCourse());
        System.out.println("Fees: " + p.getFees());
        System.out.println("Percentage: " + p.getPercentage());
}}




































