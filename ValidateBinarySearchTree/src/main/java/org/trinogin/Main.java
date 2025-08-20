package org.trinogin;

import com.sun.source.tree.Tree;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Solution example = new Solution();
        System.out.println(example.isValidBST(buildValidBstSameShape()));
    }

    public static TreeNode buildTestTreeFromImage() {
        TreeNode d = new TreeNode(3);           // D
        TreeNode e = new TreeNode(9);           // E
        TreeNode c = new TreeNode(7, d, e);     // C
        TreeNode b = new TreeNode(10, c, null); // B
        TreeNode a = new TreeNode(5, null, b);  // A (root)
        return a;
    }

    public static TreeNode buildValidBstSameShape() {
        TreeNode d = new TreeNode(6);
        TreeNode e = new TreeNode(9);
        TreeNode c = new TreeNode(7, d, e);
        TreeNode b = new TreeNode(10, c, null);
        TreeNode a = new TreeNode(5, null, b);
        return a;
    }
}