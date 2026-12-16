public class DuringClass {
    public static void main(String[] args){
        try {
            MyNumber[] arr = new MyNumber[args.length];
            for (int i = 0; i < args.length; i++)
                arr[i] = new MyNumber(Double.valueOf(args[i]));
            Tree<MyNumber> t = new Tree<MyNumber>(arr);
            t.VLR();
            t.LRV();
            t.LVR();
            if (t.find(new MyNumber(Double.valueOf(24))))
                System.out.println("Число найдено");
            else
                System.out.println("Не найдено");
            t.minusVertex(new MyNumber(Double.valueOf(24)));
            t.minusVertex(new MyNumber(Double.valueOf(54)));
            if (t.find(new MyNumber(Double.valueOf(54))))
                System.out.println("Число найдено");
            else
                System.out.println("Не найдено");
            t.VLR();
            //t.LRV();
            //t.LVR();
            /**if (args.length % 2 == 1)
                throw new RuntimeException("Нечётное количество аргументов");
            Chicken[] arr = new Chicken[args.length / 2];
            for (int i = 0; i < args.length / 2; i++)
                arr[i] = new Chicken(Integer.parseInt(args[2 * i]), Double.parseDouble(args[2 * i + 1]));
            Tree<Chicken> t = new Tree<Chicken>(arr);
            t.VLR();
            t.LRV();
            t.LVR();
            if (t.find(new Chicken(3,18.3)))
                System.out.println("Курица найдена");
            else
                System.out.println("Курица не найдена");
            t.minusVertex(new Chicken(3,18.3));
            if (t.find(new Chicken(3,18.3)))
                System.out.println("Курица найдена");
            else
                System.out.println("Курица не найдена");
            t.VLR();
            t.LRV();
            t.LVR();**/
        }
        catch (Exception e){
            System.err.println(e.getMessage());
        }
    }
}
