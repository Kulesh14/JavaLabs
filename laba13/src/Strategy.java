import java.util.AbstractList;
import java.util.ArrayList;
import java.util.TreeSet;

public interface Strategy{
    TreeSet<String> execute(AbstractList<Result> list) throws ClassNotFoundException;
}