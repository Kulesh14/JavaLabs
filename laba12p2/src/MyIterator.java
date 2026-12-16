public interface MyIterator<T, V>{
    class Para<T, V> implements Element{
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

        @Override
        public void accept(Visitor v) {
            v.visitPara(this);
        }
    }
    public void next();
    public Para<T, V> the_first();
    public boolean is_done();
    public Para<T, V> current_item();
}