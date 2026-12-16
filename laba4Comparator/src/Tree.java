public class Tree <T extends Comparable<T>> {
    class Vertex{
        T value;
        Vertex left;
        Vertex right;
        Vertex(T value){
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }
    Vertex root;
    Tree(){
        root = null;
    }
    Tree(T t){
        root = new Vertex(t);
    }
    Tree(T[] arr){
        root = null;
        for (int i = 0; i < arr.length; i++)
            this.add(arr[i]);
    }
    public boolean find(T t){
        Vertex curVer = root;
        while (curVer != null && curVer.value.compareTo(t) != 0){
            int b = curVer.value.compareTo(t);
            if (b < 0)
                curVer = curVer.right;
            else
                curVer = curVer.left;
        }
        return (curVer != null);
    }
    public void add(T t){
        Vertex newVer = new Vertex(t);
        Vertex curVer = root;
        while (curVer != null){
            int comp = t.compareTo(curVer.value);
            if (comp <= 0)
                if (curVer.left == null) {
                    curVer.left = newVer;
                    break;
                }
                else
                    curVer = curVer.left;
            else
                if (curVer.right == null) {
                    curVer.right = newVer;
                    break;
                }
                else
                    curVer = curVer.right;
        }
        if (curVer == null)
            root = newVer;
    }

    public void minusVertex(T t) throws RuntimeException{
        if (!this.find(t)){
           throw new RuntimeException("Попытка удалить несуществующую вершину");
        }

        Vertex curVer = root;
        Vertex prevVer = null;
        int turn = 0;
        while(t.compareTo(curVer.value) != 0){
            if (t.compareTo(curVer.value) <= 0){
                prevVer = curVer;
                curVer = curVer.left;
                turn = -1;
            }
            else{
                prevVer = curVer;
                curVer = curVer.right;
                turn = 1;
            }
        }
        if (prevVer == null && curVer.left == null && curVer.right == null) {
            root = null;
            return;
        }
        if (curVer.right == null){
            if (turn == 1){
                prevVer.right = curVer.left;
            }
            else if (turn == -1){
                prevVer.left = curVer.left;
            }
            else{
                root = curVer.left;
            }
            return;
        }
        if (curVer.left == null){
            if (turn == 1){
                prevVer.right = curVer.right;
            }
            else if (turn == -1){
                prevVer.left = curVer.right;
            }
            else{
                root = curVer.right;
            }
            return;
        }
        Vertex tempVer = curVer.left;
        Vertex prevTempVer = curVer;
        int count = 0;
        while(tempVer.right != null){
            count++;
            prevTempVer = tempVer;
            tempVer = tempVer.right;
        }
        curVer.value = tempVer.value;
        if (count > 0)
            prevTempVer.right = tempVer.left;
        else
            prevTempVer.left = tempVer.left;
    }

    public void VLR(){
        VLRVer(root);
        System.out.println();
    }

    private void VLRVer(Vertex v){
        if (v != null){
            System.out.print(v.value);
            System.out.print(" ");
            VLRVer(v.left);
            VLRVer(v.right);
        }
    }

    public void LRV(){
        LRVVer(root);
        System.out.println();
    }

    private void LRVVer(Vertex v){
        if (v != null){
            LRVVer(v.left);
            LRVVer(v.right);
            System.out.print(v.value);
            System.out.print(" ");
        }
    }

    public void LVR(){
        LVRVer(root);
        System.out.println();
    }

    private void LVRVer(Vertex v){
        if (v != null){
            LVRVer(v.left);
            System.out.print(v.value);
            System.out.print(" ");
            LVRVer(v.right);
        }
    }
}