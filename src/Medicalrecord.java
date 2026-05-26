public class Medicalrecord {
    private int recordId;
    private String disease;
    private String treatments;


    public Medicalrecord(int recordId, String disease, String treatments) {
        this.recordId = recordId;
        this.disease = disease;
        this.treatments = treatments;
    }

    @Override
    public String toString() {
        return "Medicalrecord{" +
                "recordId=" + recordId +
                ", disease='" + disease + '\'' +
                ", treatments='" + treatments + '\'' +
                '}';
    }

    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getTreatments() {
        return treatments;
    }

    public void setTreatments(String treatments) {
        this.treatments = treatments;
    }
}
