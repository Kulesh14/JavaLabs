public interface MyAggregator<T, V> {
    public MyIterator<T, V> createIterator();
}