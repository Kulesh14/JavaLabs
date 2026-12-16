public interface Subject{
    public void attach(Observer o);
    public void detach();
    public void notify(String str);
}