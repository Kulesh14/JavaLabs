public class Result{
    int cardID;
    String surname;
    String subject;
    int mark;

    String getSubject(){
        return subject;
    }

    Result(){
        cardID = 0;
        surname = "Иванов";
        subject = "ОБЖ";
        mark = 10;
    }

    Result(int a, String b, String c, int d){
        cardID = a;
        surname = b;
        subject = c;
        mark = d;
    }

    public void setCardID(int cardID) {
        this.cardID = cardID;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    @Override
    public String toString() {
        String forma = String.format("%-10d | %-15s | %-15s | %-2d%n", cardID, surname, subject, mark);
        return forma;
    }
}