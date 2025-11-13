public class PauseWindow extends Subscription {
    int start;
    int finish;


    public PauseWindow(String id, String title, float monthPrice, int startDate, boolean active, int start, int finish) {
        super(id, title, monthPrice, startDate, active);
        this.start = start;
        this.finish = finish;
    }

    public int getStart() {
        return start;
    }

    public void setStart(int start) {
        if (start >= startDate) {
            this.start = start;
        } else System.out.println("error");
    }

    public int getFinish() {
        return finish;
    }

    public void setFinish(int finish) {
        if (start >= startDate) {
            this.finish = finish;
        } else System.out.println("error");
    }
}

