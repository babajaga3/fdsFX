package com.fdsfx.visualizer.structures;

import com.fdsfx.structures.binarysearchtree.BinarySearchTree;
import com.fdsfx.structures.binarysearchtree.BinarySearchTreeNode;
import com.fdsfx.visualizer.BaseVisualizer;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;

import java.util.HashMap;
import java.util.Map;

public class BstVisualizer extends BaseVisualizer {
    private final BinarySearchTree bst;
    private final Map<BinarySearchTreeNode<Integer>, Pane> nodeViews = new HashMap<>();

    public BstVisualizer(BinarySearchTree bst) {
        this.bst = bst;
    }

    @Override
    protected String getTitle() {
        return "Binary Search Tree";
    }

    @Override
    protected Node buildToolbar() {
        HBox bar = (HBox) super.buildToolbar();  // gets the Reset View button

        TextField input = new TextField();
        input.setPromptText("Value...");
        input.setPrefWidth(90);

        Button insertBtn = new Button("Insert");
        insertBtn.setOnAction(e -> {
            try {
                int v = Integer.parseInt(input.getText().trim());
                bst.add(v);
                input.clear();
                redraw();
            } catch (NumberFormatException ex) { /* ignore bad input */ }
        });

        // Let user press Enter instead of clicking
        input.setOnAction(e -> insertBtn.fire());

        bar.getChildren().addAll(input, insertBtn);
        return bar;
    }

    @Override
    protected void draw() {
        // ── Pass 1: create all node views and store positions ─────────
        buildNodeViews(bst.getRoot(), 500, 60, 200);

        // ── Pass 2: create edges with property bindings ───────────────
        buildEdges(bst.getRoot());

        // ── Pass 3: add edges first (behind), then nodes on top ───────
        // edges are already added inside buildEdges, nodes inside buildNodeViews
    }

    private void buildNodeViews(BinarySearchTreeNode<Integer> node, double x, double y, double spread) {
        if (node == null) return;
        Pane view = makeNode(String.valueOf(node.getData()), x, y, "bst-node");
        nodeViews.put(node, view);
        contentGroup.getChildren().add(view);   // ← contentGroup, not canvas

        if (node.getLeft()  != null) buildNodeViews(node.getLeft(),  x - spread, y + 80, spread / 2);
        if (node.getRight() != null) buildNodeViews(node.getRight(), x + spread, y + 80, spread / 2);
    }

    private void buildEdges(BinarySearchTreeNode<Integer> node) {
        if (node == null) return;
        if (node.getLeft()  != null) {
            contentGroup.getChildren().add(0, makeEdge(node, node.getLeft()));  // add at index 0 = behind nodes
            buildEdges(node.getLeft());
        }
        if (node.getRight() != null) {
            contentGroup.getChildren().add(0, makeEdge(node, node.getRight()));
            buildEdges(node.getRight());
        }
    }

    private void redraw() {
        contentGroup.getChildren().clear();
        nodeViews.clear();
        draw();
    }
    private Line makeEdge(BinarySearchTreeNode<Integer> from, BinarySearchTreeNode<Integer> to) {
        Pane fromView = nodeViews.get(from);
        Pane toView   = nodeViews.get(to);

        Line line = new Line();
        line.getStyleClass().add("edge");

        double r = 24; // node radius

        // Bind endpoints to the nodes' live layout positions
        line.startXProperty().bind(fromView.layoutXProperty().add(r));
        line.startYProperty().bind(fromView.layoutYProperty().add(r));
        line.endXProperty().bind(toView.layoutXProperty().add(r));
        line.endYProperty().bind(toView.layoutYProperty().add(r));

        return line;
    }
}
