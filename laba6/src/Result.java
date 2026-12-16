public class Result{
    int cardID;
    String surname;
    String subject;
    int mark;

    String getSubject(){
        return subject;
    }

    Result(int a, String b, String c, int d){
        cardID = a;
        surname = b;
        subject = c;
        mark = d;
    }

    @Override
    public String toString() {
        String forma = String.format("%-10d | %-15s | %-15s | %-2d%n", cardID, surname, subject, mark);
        return forma;
    }
}