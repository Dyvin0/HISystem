public class Bill {

    private int billId;
    private double consultationFee;
    private double medicineFee;
    private double totalAmount;

    public Bill(int billId, double consultationFee, double medicineFee, double totalAmount) {
        this.billId = billId;
        this.consultationFee = consultationFee;
        this.medicineFee = medicineFee;
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "billId=" + billId +
                ", consultationFee=" + consultationFee +
                ", medicineFee=" + medicineFee +
                ", totalAmount=" + totalAmount +
                '}';
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public double getMedicineFee() {
        return medicineFee;
    }

    public void setMedicineFee(double medicineFee) {
        this.medicineFee = medicineFee;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}