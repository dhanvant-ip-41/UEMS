public class Student {
    private int sid;
    private String name;
    private String email;
    private String phno;
    private int cid;

    public Student(int sid, String name, String email, String phno, int cid) {
        this.sid = sid;
        this.name = name;
        this.email = email;
        this.phno = phno;
        this.cid = cid;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhno() {
        return phno;
    }

    public void setPhno(String phno) {
        this.phno = phno;
    }

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }
}
