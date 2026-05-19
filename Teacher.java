public class Teacher {
    private int id;
    private String name;
    private String dept;
    private String category;

    public Teacher(int id, String name, String dept, String category) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
