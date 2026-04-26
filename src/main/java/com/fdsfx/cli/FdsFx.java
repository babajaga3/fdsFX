package com.fdsfx.cli;

import com.fdsfx.cli.subcommands.FdsFxBinarySearchTree;
import picocli.CommandLine;
import picocli.CommandLine.*;

import java.util.concurrent.Callable;

@Command(
        name = "fdsfx",
        description = "Visualizes common data structures (e.g. Linked List, BST, etc.) for easier learning and convenience.",
        subcommands = {
                FdsFxBinarySearchTree.class,
        },

        mixinStandardHelpOptions = true,
        version = "fdsfx 1.0"
)
public class FdsFx implements Runnable {
    @Override
    public void run() {
        CommandLine.usage(this, System.out);
    }
}
