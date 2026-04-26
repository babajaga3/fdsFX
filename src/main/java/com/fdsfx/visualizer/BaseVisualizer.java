package com.fdsfx.visualizer;

import com.fdsfx.Main;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.Objects;

public abstract class BaseVisualizer extends Application {

    protected Pane canvas;
    protected Group contentGroup;

    private double panStartX, panStartY;
    private double scale = 1.0;
    private double translateX = 0, translateY = 0;

    @Override
    public void start(Stage stage) {
        contentGroup = new Group();

        canvas = new Pane(contentGroup);
        canvas.setStyle("-fx-background-color: #1e1e2e;");

        BorderPane root = new BorderPane();
        root.setTop(buildToolbar());
        root.setCenter(canvas);

        canvas.setOnMousePressed(e -> {
            if (e.getTarget() == canvas) {
                panStartX = e.getSceneX() - translateX;
                panStartY = e.getSceneY() - translateY;
            }
        });
        canvas.setOnMouseDragged(e -> {
            if (e.getTarget() == canvas) {
                translateX = e.getSceneX() - panStartX;
                translateY = e.getSceneY() - panStartY;
                applyTransform();
            }
        });

        canvas.setOnScroll(e -> {
            double factor = e.getDeltaY() > 0 ? 1.1 : 0.9;
            scale = Math.clamp(scale * factor, 0.3, 3.0);
            applyTransform();
        });

        draw();

        Scene scene = new Scene(root, 1100, 720);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/style.css")).toExternalForm());
        stage.setTitle("fdsFX — " + getTitle());
        stage.setScene(scene);
        stage.setOnHidden(e -> Main.signalWindowClosed());
        stage.show();
    }

    private void applyTransform() {
        // ← contentGroup moves, canvas stays put
        contentGroup.setTranslateX(translateX);
        contentGroup.setTranslateY(translateY);
        contentGroup.setScaleX(scale);
        contentGroup.setScaleY(scale);
    }

    protected void resetView() {
        scale = 1.0; translateX = 0; translateY = 0;
        applyTransform();
    }

    // Renderers add their nodes/edges to contentGroup, not canvas directly
    protected Pane makeNode(String label, double x, double y, String colorClass) {
        Circle circle = new Circle(24);
        circle.getStyleClass().addAll("node-circle", colorClass);

        Text text = new Text(label);
        text.getStyleClass().add("node-label");

        StackPane group = new StackPane(circle, text);
        group.setLayoutX(x - 24);
        group.setLayoutY(y - 24);
        group.setPrefSize(48, 48);

        attachDragBehavior(group);
        return group;
    }

    private void attachDragBehavior(Pane node) {
        double[] offset = new double[2];
        node.setOnMousePressed(e -> {
            offset[0] = e.getSceneX() - node.getLayoutX();
            offset[1] = e.getSceneY() - node.getLayoutY();
            node.toFront();
            e.consume();
        });
        node.setOnMouseDragged(e -> {
            node.setLayoutX(e.getSceneX() - offset[0]);
            node.setLayoutY(e.getSceneY() - offset[1]);
            e.consume();
        });
    }

    protected abstract void draw();
    protected abstract String getTitle();

    protected Node buildToolbar() {
        HBox bar = new HBox(8);
        bar.setStyle("-fx-padding: 8 12; -fx-background-color: #181825;");
        Button resetBtn = new Button("Reset view");
        resetBtn.setOnAction(e -> resetView());
        bar.getChildren().add(resetBtn);
        return bar;
    }
}
