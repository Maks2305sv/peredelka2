public class CloudPlan extends Subscription implements Billable {
    int storageTb;
    int baseTbPrice;
    int extraTbPrice;


    public CloudPlan(String id, String title, float monthPrice, int startDate, boolean active, int storageTb, int baseTbPrice, int extraTbPrice) {
        super(id, title, monthPrice, startDate, active);
        this.storageTb = storageTb;
        this.baseTbPrice = baseTbPrice;
        this.extraTbPrice = extraTbPrice;
    }

    @Override
    public float monthlyCharge(float forMonth) {
        if (storageTb == 0) return 0;
        if (storageTb == 1) return baseTbPrice;
        if (storageTb > 1) return baseTbPrice + ((storageTb - 1) * extraTbPrice);
        return -1;
    }
    //реально мы берём basePrice за 1 ТБ, а свыше уже storagePrice?


    public int getStorageTb() {
        return storageTb;
    }

    public void setStorageTb(int storageTb) {
        if (storageTb >= 0) this.storageTb = storageTb;
        else System.out.println("error");
    }

    public int getBaseTbPrice() {
        return baseTbPrice;
    }

    public void setBaseTbPrice(int baseTbPrice) {
        if (baseTbPrice >= 0) this.baseTbPrice = baseTbPrice;
        else System.out.println("error");
    }

    public int getExtraTbPrice() {
        return extraTbPrice;
    }

    public void setExtraTbPrice(int extraTbPrice) {
        if (extraTbPrice >= 0) this.extraTbPrice = extraTbPrice;
        else System.out.println("error");
    }
}

