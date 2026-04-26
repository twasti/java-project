public class MyTree {

    private int data;

    MyTree(int data)
    {
        this.data=data;
    }

    public int getData() {
        return data;
    }



    public MyTree getLeft() {
        return left;
    }

    public void setLeft(MyTree left) {
        this.left = left;
    }

    public MyTree getRight() {
        return right;
    }

    public void setRight(MyTree right) {
        this.right = right;
    }

    private MyTree left;
    private MyTree right;


}
