package com.fdsfx;

import com.fdsfx.cli.FdsFx;
import javafx.application.Platform;
import picocli.CommandLine;

import java.util.concurrent.CountDownLatch;

public class Main {
    private static final CountDownLatch jfxDone = new CountDownLatch(1);

    static void main(String[] args) throws InterruptedException {
        Platform.startup(() -> {});
        Platform.setImplicitExit(false); // prevent JFX from exiting on its own

        int exitCode = new CommandLine(new FdsFx()).execute(args);

        // Block here until the last window signals it's closed
        jfxDone.await();

        Platform.exit();
        System.exit(exitCode);
    }

    public static void signalWindowClosed() {
        jfxDone.countDown();
    }
}