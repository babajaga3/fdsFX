package com.fdsfx.visualizer;

import com.fdsfx.structures.DataStructure;
import com.fdsfx.structures.binarysearchtree.BinarySearchTree;
import com.fdsfx.structures.linkedlist.LinkedList;
import com.fdsfx.visualizer.structures.BstVisualizer;
import com.fdsfx.visualizer.structures.LinkedListVisualizer;
import javafx.application.Platform;
import javafx.stage.Stage;

public class Launcher {
    public static void launch(DataStructure dataStructure) {
        Platform.runLater(() -> {
            Stage stage = new Stage();

            BaseVisualizer renderer = switch (dataStructure) {
                case BinarySearchTree bst -> new BstVisualizer(bst);
                case LinkedList ll -> new LinkedListVisualizer(ll);
                default -> throw new IllegalStateException("Unexpected value: " + dataStructure);
            };

            try { renderer.start(stage); }
            catch (Exception e) { e.printStackTrace(); }
        });
    }
}
