class Solution {
    class Node {
        int val, preCount, count, height;
        Node left, right;

        Node(int val, int preCount, int count) {
            this.val = val;
            this.preCount = preCount;
            this.count = count;
            this.height = 1;
        }
    }

    List<Integer> al;
    Node root;

    public List<Integer> countSmaller(int[] nums) {
        al = new ArrayList<>();
        if (nums == null || nums.length == 0) return al;

        root = new Node(nums[nums.length - 1], 0, 1);
        al.add(0);

        for (int i = nums.length - 2; i >= 0; i--) {
            root = insert(root, nums[i], 0);
        }

        Collections.reverse(al);
        return al;
    }

    private Node insert(Node currNode, int value, int sum) {
        if (currNode == null) {
            al.add(sum);
            return new Node(value, 0, 1);
        }

        if (currNode.val < value) {
            currNode.right = insert(currNode.right, value, sum + currNode.preCount + currNode.count);
        } else if (currNode.val > value) {
            currNode.preCount++;
            currNode.left = insert(currNode.left, value, sum);
        } else {
            al.add(sum + currNode.preCount);
            currNode.count++;
            return currNode; 
        }

        currNode.height = 1 + Math.max(getHeight(currNode.left), getHeight(currNode.right));

        int balance = getBalance(currNode);

        if (balance > 1 && value < currNode.left.val) {
            return rightRotate(currNode);
        }

        if (balance < -1 && value > currNode.right.val) {
            return leftRotate(currNode);
        }

        if (balance > 1 && value > currNode.left.val) {
            currNode.left = leftRotate(currNode.left);
            return rightRotate(currNode);
        }

        if (balance < -1 && value < currNode.right.val) {
            currNode.right = rightRotate(currNode.right);
            return leftRotate(currNode);
        }

        return currNode;
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.preCount -= (x.preCount + x.count);

        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));
        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));

        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        y.preCount += (x.preCount + x.count);

        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));
        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));

        return y;
    }

    private int getHeight(Node node) {
        return node == null ? 0 : node.height;
    }

    private int getBalance(Node node) {
        return node == null ? 0 : getHeight(node.left) - getHeight(node.right);
    }
}