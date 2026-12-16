import java.util.ArrayList;
import java.util.NoSuchElementException;

/**public class MyStack<T> extends ArrayList<T> implements MyAggregator<T>{
    public void push(T x){
        super.add(x);
    }

    public void pop() throws NoSuchElementException {
        if(isEmpty())
            throw new NoSuchElementException("Стек и так пуст!");
        else
            super.removeLast();
    }

    //проверить, что с последним элементом
    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        MyIterator<T> iter = createIterator();
        while(!iter.is_done()){
            T temp = iter.current_item();
            sb.append(temp);
            sb.append(" ");
            iter.next();
        }
        return sb.toString();
    }

    @Override
    public MyIterator<T> createIterator() {
        return null;
    }
}**/
