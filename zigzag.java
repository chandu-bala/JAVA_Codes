import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
    }
}

public class zigzag {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Stack<TreeNode> currentLevel = new Stack<>();
        Stack<TreeNode> nextLevel = new Stack<>();
        currentLevel.push(root);
        boolean leftToRight = true;

        while (!currentLevel.isEmpty()) {
            List<Integer> levelList = new ArrayList<>();
            int levelSize = currentLevel.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = currentLevel.pop();
                levelList.add(node.val);

                if (leftToRight) {
                    if (node.left != null) {
                        nextLevel.push(node.left);
                    }
                    if (node.right != null) {
                        nextLevel.push(node.right);
                    }
                } else {
                    if (node.right != null) {
                        nextLevel.push(node.right);
                    }
                    if (node.left != null) {
                        nextLevel.push(node.left);
                    }
                }
            }

            result.add(levelList);
            leftToRight = !leftToRight;
            Stack<TreeNode> temp = currentLevel;
            currentLevel = nextLevel;
            nextLevel = temp;
        }

        return result;
    }
    public TreeNode constructBinaryTree(String[] nodes) {
        if (nodes == null || nodes.length == 0 || nodes[0].equals("null")) {
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(nodes[0]));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (!queue.isEmpty() && i < nodes.length) {
            TreeNode current = queue.poll();

            if (!nodes[i].equals("N")) {
                current.left = new TreeNode(Integer.parseInt(nodes[i]));
                queue.offer(current.left);
            }
            i++;

            if (i < nodes.length && !nodes[i].equals("N")) {
                current.right = new TreeNode(Integer.parseInt(nodes[i]));
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        String[] nodes = input.split(" ");

        zigzag z = new zigzag();
        TreeNode root = z.constructBinaryTree(nodes);
        List<List<Integer>> zigzagResult = z.zigzagLevelOrder(root);
        for (List<Integer> levelList : zigzagResult) {
            for (int val : levelList) {
                System.out.print(val + " ");
            }
        }
    }
}
// import java.util.*;
// class node
// {
//   int data;
//   node left,right;
//   node(int d)
//   {
//     this.data=d;
//     this.left=null;
//     this.right=null;
//   }
// }
// class Main
// {
//   static int nodesum(node root)
//   {
//     if(root==null)
//     {
//       return 0;
//     }
//     return root.data+nodesum(root.left)+nodesum(root.right);
//   }
//   public node create(List<Integer> values) {
//         if (values == null || values.isEmpty()) {
//             return null;
//         }
//         int[] arr = new int[values.size()];
//         for (int i = 0; i < values.size(); i++) {
//             arr[i] = values.get(i);
//         }
//         return createnode(arr, 0, arr.length - 1);
//     }
//   public node createnode(int[] a,int s,int e)
//   {
//     if(s>e)
//     {
//       return null;
//     }
//     int mid=s+(e-s)/2;
//     node root=new node(a[mid]);
//     root.left=createnode(a,s,mid-1);
//     root.right=createnode(a,mid+1,e);
//     return root;
//   }
  
      
  
//   public static void main(String args[])
//   {
    // Scanner sc=new Scanner(System.in);
    // List<Integer> values=new ArrayList<>();
    // int val=sc.nextInt();
    // while(val!=-1)
    // {
    //   values.add(val);
    //   val=sc.nextInt();
    // }
    // Main m=new Main();
    // node root=m.create(values);
//     int sum=nodesum(root);
//     System.out.print("Sum of all nodes are "+sum);
//   }
// }