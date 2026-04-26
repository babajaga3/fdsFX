package com.fdsfx.structures.binarysearchtree;


import com.fdsfx.structures.DataStructure;

public class BinarySearchTree implements DataStructure {
    private BinarySearchTreeNode<Integer> root = null;

    public BinarySearchTree(BinarySearchTreeNode<Integer> root) {
        this.root = root;
    }

    public BinarySearchTree() {
        this.root = null;
    }

    public BinarySearchTree(int data) {
        this.root = new BinarySearchTreeNode<>(data);
    }

    private BinarySearchTreeNode<Integer> addRecursively(int data, BinarySearchTreeNode<Integer> current) {
        if (current == null) {
            return new BinarySearchTreeNode<>(data);
        }

        if (data < current.getData()) {
            current.setLeft(addRecursively(data, current.getLeft()));
        }
        else if (data >= current.getData()) {
            current.setRight(addRecursively(data, current.getRight()));
        }

        return current;
    }

    public void add(int data) {
        this.root = addRecursively(data, root);
    }

    public BinarySearchTreeNode<Integer> getRoot() {
        return this.root;
    }
}
