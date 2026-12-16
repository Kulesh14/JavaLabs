public interface MyController<T, V> {
    public void add(T a, V b);
    public void clearAll();
    public void setModel(MyMap<T, V> model);
}