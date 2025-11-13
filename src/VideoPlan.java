import java.util.ArrayList;

public class VideoPlan extends Subscription implements Billable, Pausable, Sharable {
    int maxProfiles;//почему эта переменная заранее известна
    private String[] members;
    private PauseWindow[] pauses;//откуда это взялось?


    public VideoPlan(String id, String title, float monthPrice, int startDate, boolean active, int maxProfiles, Subscription[] subscriptions) {
        super(id, title, monthPrice, startDate, active);
        this.maxProfiles = maxProfiles;
    }

    @Override
    public int maxProfiles() {//зачем это нужно?
        return maxProfiles;
    }


    @Override
    public void addMembers(String userId) {
        ArrayList<String> ArrayList = new ArrayList<>();
        for (int i = 0; i < members.length; i++) {
            ArrayList.add(members[i]);
        }
        ArrayList.add(userId);
        members = new String[ArrayList.size()];
        for (int i = 0; i < ArrayList.size(); i++) {
            members[i] = ArrayList.get(i);
        }
    }


    @Override
    public void removeMember(String userId) {
        ArrayList<String> ArrayList = new ArrayList<>();
        for (int i = 0; i < members.length; i++) {
            if (members[i].equals(userId)) ;
            else {
                ArrayList.add(members[i]);
            }
        }
        members = new String[ArrayList.size()];
        for (int i = 0; i < ArrayList.size(); i++) {
            members[i] = ArrayList.get(i);
        }

    }

    @Override
    public float monthlyCharge(float forMonth) {
        float price = 0;
        for (int i = startDate; i <= startDate + 30; i++) {
            if (isPausedOn(i) == false) {
                price += monthPrice / 30;
            }


        }
        return price;

    }


    @Override
    public boolean isPausedOn(int date) {
        for (PauseWindow bebra : pauses) {
            if (bebra.start <= date || bebra.finish >= date) {
                return true;
            } else return false;
        }
        return false;
        //как вообще при моих полях класса работают эти два класса и как они связаны?
    }

    public void setMaxProfiles(int maxProfiles) {
        if (maxProfiles > 0) this.maxProfiles = maxProfiles;
        else System.out.println("error");
    }

    public void setMembers(String[] members) {
        if (members != null) this.members = members;
        else System.out.println("error");
    }

    public void setPauses(PauseWindow[] pauses) {
        if (pauses != null) this.pauses = pauses;
        else System.out.println("error");
    }
}
