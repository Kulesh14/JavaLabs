public interface MyIterator<T, V>{
    class Para<T, V>{
        T key;
        V value;

        Para(T x, V y){
            this.key = x;
            this.value = y;
        }

        public T getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }
    }
    public void next();
    public Para<T, V> theFirst();
    public boolean isDone();
    public Para<T, V> currentItem();
}