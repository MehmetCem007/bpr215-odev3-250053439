public class ContactTree {
    private TreeNode root;
    private int inspectedNodeCount;

    public ContactTree() {
        this.root = null;
        this.inspectedNodeCount = 0;
    }

    public boolean insert(Contact contact) {
        int sizeBefore = size();
        root = insertRecursive(root, contact);
        return size() > sizeBefore;
    }

    private TreeNode insertRecursive(TreeNode current, Contact contact) {
        if (current == null) {
            return new TreeNode(contact);
        }
        int comparison = contact.getName().compareTo(current.contact.getName());
        if (comparison < 0) {
            current.left = insertRecursive(current.left, contact);
        } else if (comparison > 0) {
            current.right = insertRecursive(current.right, contact);
        }
        // Aynı isim zaten varsa ekleme yapılmaz
        return current;
    }

    public Contact find(String name) {
        inspectedNodeCount = 0;
        Contact result = findRecursive(root, name);
        System.out.println("  [Arama: '" + name + "' -> Bakılan düğüm sayısı: " + inspectedNodeCount + "]");
        return result;
    }

    private Contact findRecursive(TreeNode current, String name) {
        if (current == null) {
            return null;
        }
        inspectedNodeCount++;
        int comparison = name.compareTo(current.contact.getName());
        if (comparison == 0) {
            return current.contact;
        } else if (comparison < 0) {
            return findRecursive(current.left, name);
        } else {
            return findRecursive(current.right, name);
        }
    }

    public boolean delete(String name) {
        int sizeBefore = size();
        root = deleteRecursive(root, name);
        return size() < sizeBefore;
    }

    private TreeNode deleteRecursive(TreeNode current, String name) {
        if (current == null) {
            return null;
        }
        int comparison = name.compareTo(current.contact.getName());
        if (comparison < 0) {
            current.left = deleteRecursive(current.left, name);
        } else if (comparison > 0) {
            current.right = deleteRecursive(current.right, name);
        } else {
            // Durum 1: Yaprak düğüm (çocuğu yok)
            if (current.left == null && current.right == null) {
                return null;
            }
            // Durum 2: Tek çocuklu düğüm
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }
            // Durum 3: İki çocuklu düğüm (sağ alt ağacın en küçüğü)
            TreeNode minRightNode = findMinNode(current.right);
            current.contact = minRightNode.contact;
            current.right = deleteRecursive(current.right, minRightNode.contact.getName());
        }
        return current;
    }

    private TreeNode findMinNode(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public void printInOrder() {
        printInOrderRecursive(root);
        System.out.println();
    }

    private void printInOrderRecursive(TreeNode current) {
        if (current == null) {
            return;
        }
        printInOrderRecursive(current.left);
        System.out.println("  " + current.contact);
        printInOrderRecursive(current.right);
    }

    public void printPreOrder() {
        printPreOrderRecursive(root);
        System.out.println();
    }

    private void printPreOrderRecursive(TreeNode current) {
        if (current == null) {
            return;
        }
        System.out.println("  " + current.contact);
        printPreOrderRecursive(current.left);
        printPreOrderRecursive(current.right);
    }

    public int size() {
        return sizeRecursive(root);
    }

    private int sizeRecursive(TreeNode current) {
        if (current == null) {
            return 0;
        }
        return 1 + sizeRecursive(current.left) + sizeRecursive(current.right);
    }

    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(TreeNode current) {
        if (current == null) {
            return -1;
        }
        int leftHeight = heightRecursive(current.left);
        int rightHeight = heightRecursive(current.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public void printByPrefix(String prefix) {
        printByPrefixRecursive(root, prefix);
    }

    private void printByPrefixRecursive(TreeNode current, String prefix) {
        if (current == null) {
            return;
        }
        printByPrefixRecursive(current.left, prefix);
        if (current.contact.getName().startsWith(prefix)) {
            System.out.println("  " + current.contact);
        }
        printByPrefixRecursive(current.right, prefix);
    }
}
