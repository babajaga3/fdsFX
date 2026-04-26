package com.fdsfx.cli.subcommands;

import com.fdsfx.structures.binarysearchtree.BinarySearchTree;
import com.fdsfx.visualizer.Launcher;
import picocli.CommandLine.*;

@Command(
        name = "binarysearchtree",
        description = "Visualize a Binary Search Tree.",
        aliases = { "bst", "binaryst" },
        mixinStandardHelpOptions = true
)
public class FdsFxBinarySearchTree implements Runnable {
    @Option(
            names = { "-i", "--insert" },
            description = "Comma-separated list of numbers to add.",
            split = ",",
            required = false,
            defaultValue = "5,3,6"
    )
    private int[] values;

    @Override
    public void run() {
        BinarySearchTree binarySearchTree = new BinarySearchTree();
        for (int v : values) binarySearchTree.add(v);
        Launcher.launch(binarySearchTree);
    }
}
