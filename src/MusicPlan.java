public class MusicPlan extends Subscription implements Billable, TrialSupport {
    private int trialDays;//почему мы заранее присваеваем примитиву число?


    public MusicPlan(String id, String title, float monthPrice, int startDate, boolean active, int trialDays) {
        super(id, title, monthPrice, startDate, active);
        this.trialDays = trialDays;
    }

    @Override
    public float monthlyCharge(float forMonth) {
        float resault = 0;
        for (int i = startDate; i <= startDate + 30; i++) {
            if (isInTrial(i)) {
                resault += monthPrice / 30;
            }
        }
        return resault;
    }

    @Override
    public int trialDays() {   //зачем вообще нужен этот метод?
        return trialDays;
    }

    @Override
    public boolean isInTrial(int date) {
        if (date <= startDate + trialDays() && startDate <= date) {
            return true;
        } else return false;
    }

    public void setTrialDays(int trialDays) {
        if (trialDays >= 0) this.trialDays = trialDays;
        else System.out.println("error");
    }
}

