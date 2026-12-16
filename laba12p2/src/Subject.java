public interface Subject{
    public void attach(Observer o);
    public void notifyViews();
}