package ContructorAndAccessModifier.lab2;

public class Trainee {
    private String id;
    private String name;
    private byte age;
    private String gender;

    public Trainee(String id, String name, byte age, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public byte getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public void setId(String id) {
        if(id == null || id.trim().isEmpty()){
            throw new IllegalArgumentException("Id cannot be empty");
        }
        this.id = id.trim();
    }

    public void setName(String name) {
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("name cannot be empty");
        }
        this.name = name.trim();
    }

    public void setAge(byte age) {
        if(age < 6){
            throw new IllegalArgumentException("Age must be >= 6");
        }
        this.age = age;
    }

    public void setGender(String gender) {
        if (gender == null) throw new IllegalArgumentException("Gender cannot be null");
        String normalizedGender = gender.trim().toLowerCase();

        if (!normalizedGender.equals("male") && !normalizedGender.equals("female")) {
            throw new IllegalArgumentException("Gender must be 'male' or 'female'");
        }
        this.gender = normalizedGender;
    }

    @Override
    public String toString(){
         return String.format("%-8s | %-18s | %-6s | %3d", id, name, gender, age);
    }
}
