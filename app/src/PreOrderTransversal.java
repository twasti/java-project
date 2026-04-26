public class PreOrderTransversal
{

    private static void preOrder(MyTree myTree) {

        if(myTree==null)
        {
            return;
        }
        System.out.println(myTree.getData());
        preOrder(myTree.getLeft());
        preOrder(myTree.getRight());

    }

    public static void main(String[] args) {

        MyTree myTree = new MyTree(1);

        MyTree myTree1= new MyTree(2);
        myTree1.setLeft(new MyTree(4));
        myTree1.setRight(new MyTree(5));

        myTree.setLeft(myTree1);

        MyTree myTree2 = new MyTree(3);
        myTree2.setRight(new   MyTree(6));

        myTree.setRight(myTree2);

        preOrder(myTree);


    }










}
