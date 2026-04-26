package com.fdsfx.visualizer.structures;

import com.fdsfx.structures.linkedlist.LinkedList;
import com.fdsfx.structures.linkedlist.LinkedListNode;
import com.fdsfx.visualizer.BaseVisualizer;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;

import java.util.HashMap;
import java.util.Map;

public class LinkedListVisualizer extends BaseVisualizer {
    private final LinkedList linkedList;
    private final Map<LinkedListNode<Integer>, Pane> nodeViews = new HashMap<>();

    public LinkedListVisualizer(LinkedList linkedList) {
        this.linkedList = linkedList;
    }

    @Override
    protected String getTitle() { return "Linked List"; }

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
                linkedList.add(v);
                input.clear();
                redraw();
            } catch (NumberFormatException ex) { /* ignore bad input */ }
        });

        input.setOnAction(e -> insertBtn.fire());

        bar.getChildren().addAll(input, insertBtn);
        return bar;
    }

    @Override
    protected void draw() {
        buildNodeViews(linkedList.getHead(), 500 - (linkedList.size() * 40), 300);
        buildEdges(linkedList.getHead());
    }

    private void redraw() {
        contentGroup.getChildren().clear();
        nodeViews.clear();
        draw();
    }

    private void buildNodeViews(LinkedListNode<Integer> node, double x, double y) {
        if (node == null) return;

        Pane view = makeNode(String.valueOf(node.getData()), x, y, "bst-node");
        nodeViews.put(node, view);
        contentGroup.getChildren().add(view);

        if (node.getNext() != null) buildNodeViews(node.getNext(), x + 80, y);
    }

    private void buildEdges(LinkedListNode<Integer> node) {
        if (node == null) return;
        if (node.getNext() != null) {
            contentGroup.getChildren().addFirst(makeEdge(node.getNext(), node));
            buildEdges(node.getNext());
        }
    }

    private Line makeEdge(LinkedListNode<Integer> from, LinkedListNode<Integer> to) {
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
