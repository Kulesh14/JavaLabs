import java.util.AbstractList;
import java.util.ArrayList;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class StreamStrategy implements Strategy{
    @Override
    public TreeSet<String> execute(AbstractList<Result> list) throws ClassNotFoundException{
        //System.out.println("stream");
        if (list.isEmpty())
            throw new ClassNotFoundException("Нет входных данных!");
        TreeSet<String> ans = list.stream().map(Result::getSubject).collect(Collectors.toCollection(TreeSet::new));
        return ans;
    }
}