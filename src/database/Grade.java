// ÖĞRENCİ NOT SINIFI

package database;

public class Grade {
    private Integer midtermGrade; // Notlar Integer olarak nullable
    private Integer finalGrade;

    public Grade() {
        this.midtermGrade = null; // Varsayılan olarak null
        this.finalGrade = null;
    }

    public Grade(int midtermGrade, int finalGrade) {
        this.midtermGrade = midtermGrade;
        this.finalGrade = finalGrade;
    }

    public String getMidtermGrade() {
        return midtermGrade != null ? String.valueOf(midtermGrade) : "Henüz not girilmedi";
    }

    public void setMidtermGrade(int midtermGrade) {
        this.midtermGrade = midtermGrade;
    }

    public String getFinalGrade() {
        return finalGrade != null ? String.valueOf(finalGrade) : "Henüz not girilmedi";
    }

    public void setFinalGrade(int finalGrade) {
        this.finalGrade = finalGrade;
    }

    @Override
    public String toString() {
        String midterm = midtermGrade != null ? String.valueOf(midtermGrade) : "Henüz not girilmedi";
        String finalExam = finalGrade != null ? String.valueOf(finalGrade) : "Henüz not girilmedi";
        return "Midterm: " + midterm + ", Final: " + finalExam;
    }
}