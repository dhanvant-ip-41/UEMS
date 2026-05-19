public class QuestionSet {
    private int qid;
    private String dept;
    private int cid;
    private String[] questions;
    private String[][] options;
    private int[] correctAnswers;

    public QuestionSet(int qid, String dept, int cid, String[] questions, String[][] options, int[] correctAnswers) {
        this.qid = qid;
        this.dept = dept;
        this.cid = cid;
        this.questions = questions;
        this.options = options;
        this.correctAnswers = correctAnswers;
    }

    public int getQid() {
        return qid;
    }

    public void setQid(int qid) {
        this.qid = qid;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public String[] getQuestions() {
        return questions;
    }

    public void setQuestions(String[] questions) {
        this.questions = questions;
    }

    public String[][] getOptions() {
        return options;
    }

    public void setOptions(String[][] options) {
        this.options = options;
    }

    public int[] getCorrectAnswers() {
        return correctAnswers;
    }

    public void setCorrectAnswers(int[] correctAnswers) {
        this.correctAnswers = correctAnswers;
    }
}
