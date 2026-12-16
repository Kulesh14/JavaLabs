public interface MyView<T, V> {
    public void refreshAll();
    public void setModel(MyMap<T, V> model);
}