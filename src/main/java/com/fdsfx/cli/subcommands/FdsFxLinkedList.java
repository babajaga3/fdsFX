package com.fdsfx.cli.subcommands;

import com.fdsfx.structures.binarysearchtree.BinarySearchTree;
import com.fdsfx.structures.linkedlist.LinkedList;
import com.fdsfx.visualizer.Launcher;
import picocli.CommandLine.*;

@Command(
        name = "linkedlist",
        aliases = { "ll" },
        description = "Visualize a Linked List.",
        mixinStandardHelpOptions = true
)
public class FdsFxLinkedList implements Runnable {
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
        LinkedList linkedList = new LinkedList();
        for (int v : values) linkedList.add(v);
        Launcher.launch(linkedList);
    }
}
