package com.fdsfx.cli;

import com.fdsfx.Main;
import com.fdsfx.cli.subcommands.FdsFxBinarySearchTree;
import com.fdsfx.cli.subcommands.FdsFxLinkedList;
import picocli.CommandLine;
import picocli.CommandLine.*;

@Command(
        name = "fdsfx",
        description = "Visualizes common data structures (e.g. Linked List, BST, etc.) for easier learning and convenience.",
        subcommands = {
                FdsFxBinarySearchTree.class,
                FdsFxLinkedList.class,
        },

        mixinStandardHelpOptions = true,
        version = "fdsFX 1.0"
)
public class FdsFx implements Runnable {
    @Override
    public void run() {
        CommandLine.usage(this, System.out);
        Main.signalWindowClosed();
    }
}
