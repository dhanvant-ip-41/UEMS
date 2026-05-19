public class Course {
    private int cid;
    private String cname;
    private String dept;
    private int tid;

    public Course(int cid, String cname, String dept, int tid) {
        this.cid = cid;
        this.cname = cname;
        this.dept = dept;
        this.tid = tid;
    }

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public int getTid() {
        return tid;
    }

    public void setTid(int tid) {
        this.tid = tid;
    }
}
