public class GetType implements Visitor{
    String value;
    @Override
    public void visitPara(MyIterator.Para p) {
        value = "(" + p.getKey().getClass().getSimpleName() + "; " + p.getValue().getClass().getSimpleName() + ")";
    }
}