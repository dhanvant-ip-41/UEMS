public class Score {
    private int sid;
    private int qid;
    private int score;

    public Score(int sid, int qid, int score) {
        this.sid = sid;
        this.qid = qid;
        this.score = score;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public int getQid() {
        return qid;
    }

    public void setQid(int qid) {
        this.qid = qid;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
