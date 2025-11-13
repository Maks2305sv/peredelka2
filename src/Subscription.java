public class Subscription {
    protected String id;
    protected String title;
    protected float monthPrice;
    protected int startDate;
    protected boolean active;

    public Subscription(String id, String title, float monthPrice, int startDate, boolean active) {
        this.id = id;
        this.title = title;
        this.monthPrice = monthPrice;
        this.startDate = startDate;
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public float getMonthPrice() {
        return monthPrice;
    }

    public void setMonthPrice(float monthPrice) {
        if (monthPrice >= 0) this.monthPrice = monthPrice;
        else System.out.println("error");
    }

    public int getStartDate() {
        return startDate;
    }

    public void setStartDate(int startDate) {
        if (startDate >= 0) this.startDate = startDate;
        else System.out.println("error");
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void active() {
        if (active = true) System.out.println("У вас уже есть подписка");
        else {
            active = true;
            System.out.println("Вы активировали подписку");
        }
    }

    public void cancel() {
        if (active = true) {
            active = false;
            System.out.println("Подписка приостановлена");
        } else System.out.println("Подписка уже была неактивна");
    }

    public void isActive() {
        System.out.println(active ? "Есть подписка" : "Нет подписки");
    }

    public void price() {
        System.out.println(monthPrice);
    }
}

