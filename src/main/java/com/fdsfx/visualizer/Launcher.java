package com.fdsfx.visualizer;

import com.fdsfx.structures.DataStructure;
import com.fdsfx.structures.binarysearchtree.BinarySearchTree;
import com.fdsfx.visualizer.structures.BstVisualizer;
import javafx.application.Platform;
import javafx.stage.Stage;

public class Launcher {
    public static void launch(BinarySearchTree bst) {
        Platform.runLater(() -> {
            Stage stage = new Stage();
            BaseVisualizer renderer = new BstVisualizer(bst);
            try { renderer.start(stage); }
            catch (Exception e) { e.printStackTrace(); }
        });
    }
}
