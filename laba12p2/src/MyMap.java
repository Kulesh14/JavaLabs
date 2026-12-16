import java.util.*;

public class MyMap<T, V> implements MyAggregator<T, V>, Subject{
    ArrayList<T> keys;
    ArrayList<V> values;
    ArrayList<Observer> observers;
    Class <T> keyType;
    Class <V> valueType;

    MyMap(){
        keys = new ArrayList<T>();
        values = new ArrayList<V>();
        observers = new ArrayList<>();
    }

    public int size(){
        return keys.size();
    }

    public boolean isEmpty(){
        return keys.isEmpty();
    }

    public void clear() {
        keys.clear();
        values.clear();
        notifyViews();
    }


    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        else if (o instanceof MyMap<?,?>){
            MyMap<?, ?> other = (MyMap<?, ?>) o;
            return other.keys.equals(this.keys) && other.values.equals(this.values);
        }
        else
            return false;
    }

    public String[] forJList(){
        String[] ans = new String[size()];
        MyIterator<T, V> iter = createIterator();
        for(int i = 0; i < size(); i++){
            String temp = "(" + keys.get(i).toString() + ", " + values.get(i).toString() + ")";
            ans[i] = temp;
        }
        return ans;
    }

    public void put(T x, V y){
        keys.add(x);
        values.add(y);
        notifyViews();
    }

    public V get(T x) throws NoSuchElementException{
        MyIterator<T, V> iter = createIterator();
        while(!iter.is_done()){
            T key = iter.current_item().getKey();
            if (key.equals(x))
                return iter.current_item().getValue();
            iter.next();
        }
        T key = iter.current_item().getKey();
        if (key.equals(x))
            return iter.current_item().getValue();

        throw new NoSuchElementException("Такого ключа нет!");
    }

    public void putAll(Vector<T> keys, Vector<V> vals) throws InvalidPropertiesFormatException, ClassCastException, NullPointerException {
        if(keys == null || vals == null)
            throw new NullPointerException("Ты зачем сюда null засунул?");
        if (keys.size() != vals.size())
            throw new InvalidPropertiesFormatException("Количество аргументов не совпадает!");
        for(int i = 0; i < keys.size(); i++) {
            this.put(keys.elementAt(i), vals.elementAt(i));
        }
    }

    //проверить, что с последним элементом
    @Override
    public String toString() {
        if (isEmpty())
            return "";
        StringBuffer sb = new StringBuffer();
        MyIterator<T, V> iter = createIterator();
        while(!iter.is_done()){
            T key = iter.current_item().getKey();
            V value = iter.current_item().getValue();
            String temp = "(" + key.toString() + ", " + value.toString() + ")";
            sb.append(temp);
            sb.append("\n");
            iter.next();
        }

        T key = iter.current_item().getKey();
        V value = iter.current_item().getValue();
        String temp = "(" + key.toString() + ", " + value.toString() + ")";
        sb.append(temp);
        sb.append(" ");
        return sb.toString();
    }

    @Override
    public MyIterator<T, V> createIterator() throws NullPointerException{
        if (isEmpty())
            throw new NullPointerException("Попытка создать указатель на пустой словарь!");
        return new MyIterator<T, V>() {
            int index = 0;
            @Override
            public void next() throws NoSuchElementException{
                if (is_done())
                    throw new NoSuchElementException("Больше элементов нет!");
                else
                    index++;
            }

            @Override
            public Para<T, V> the_first() throws IndexOutOfBoundsException{
                if(isEmpty())
                    throw new IndexOutOfBoundsException("Словарь пуст!");
                return new Para(keys.get(0), values.get(0));
            }

            @Override
            public boolean is_done() {
                if (index >= values.size() - 1)
                    return true;
                return false;
            }

            @Override
            public Para<T, V> current_item() throws IndexOutOfBoundsException{
                if (index > values.size() - 1)
                    throw new IndexOutOfBoundsException("Выход за границы словаря!");
                return new Para(keys.get(index), values.get(index));
            }
        };
    }

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void notifyViews() {
        for(int i = 0; i < observers.size(); i++)
            observers.get(i).update();
    }
}
