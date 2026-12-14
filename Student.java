public class Student {
    private int id;
    private String name;
    private int age;
    private String email;

   
    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public  void setEmail(String email){
        this.email = email;
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String geteEmail() {
        return email;
    }

    public void DisplayInfo() {
        System.out.println("ID:" + id);
        System.out.println("Name:" + name);
        System.out.println("AGE:" + age);
        System.out.println("EMAIL:" + email);
    }

}
