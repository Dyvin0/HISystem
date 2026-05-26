public class Doctor {

    private String name;
    private int  id;
    private String specialization;
    private String gender;
    private int age;

    public Doctor(String name, int id, String specialization, String gender, int age) {
        this.name = name;
        this.id = id;
        this.specialization = specialization;
        this.gender = gender;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", specialization='" + specialization + '\'' +
                ", gender='" + gender + '\'' +
                ", age=" + age +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSpecialization () {
        return specialization ;
    }

    public void setSpecialization (String specialization ) {
        this.specialization  = specialization ;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
