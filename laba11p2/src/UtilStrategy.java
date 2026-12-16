import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

public class UtilStrategy implements Strategy{
    @Override
    public TreeSet<String> execute(AbstractList<Result> list) throws ClassNotFoundException {
        //System.out.println("util");
        if (list.isEmpty())
            throw new ClassNotFoundException("Нет входных данных!");
        Iterator<Result> iter = list.iterator();
        TreeSet<String> ans = new TreeSet<>();
        while (iter.hasNext())
            ans.add(iter.next().getSubject());
        return ans;
    }
}