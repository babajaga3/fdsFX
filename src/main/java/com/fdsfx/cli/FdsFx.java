package com.fdsfx.cli;

import com.fdsfx.cli.subcommands.FdsFxLinkedList;
import picocli.CommandLine.*;

import java.util.concurrent.Callable;

@Command(name = "fdsfx", mixinStandardHelpOptions = true, version = "fdsfx 1.0",
    description = "Visualizes common data structures (e.g. linked list, BST, etc.) for easier learning and convenience.",
    subcommands = {
        FdsFxLinkedList.class,
    })
public class FdsFx implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {

    }
}
