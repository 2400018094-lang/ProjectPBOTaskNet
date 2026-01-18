package tasknest;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainFX extends Application {

    TaskManager manager = new TaskManager();
    ListView<Task> listView = new ListView<>();

    @Override
    public void start(Stage stage) {

        Label titleLabel = new Label("TASKNEST");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField taskField = new TextField();
        taskField.setPromptText("Judul tugas");

        TextField groupField = new TextField();
        groupField.setPromptText("Nama grup (untuk tugas grup)");

        Button addPersonalBtn = new Button("Tambah Tugas Personal");
        Button addGroupBtn = new Button("Tambah Tugas Grup");
        Button finishBtn = new Button("Tandai Tugas Selesai");

        listView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Task task, boolean empty) {
                super.updateItem(task, empty);

                if (empty || task == null) {
                    setText(null);
                } else {
                    String icon = task.getStatus().equals("Selesai") ? "✔ " : "";
                    setText(icon + task.getInfo());
                }
            }
        });

        addPersonalBtn.setOnAction(e -> {
            String title = taskField.getText();

            if (!title.isEmpty()) {
                manager.addTask(new PersonalTask(title));
                refreshList();
                taskField.clear();
            }
        });

        addGroupBtn.setOnAction(e -> {
            String title = taskField.getText();
            String group = groupField.getText();

            if (!title.isEmpty() && !group.isEmpty()) {
                manager.addTask(new GroupTask(title, group));
                refreshList();
                taskField.clear();
                groupField.clear();
            }
        });

        finishBtn.setOnAction(e -> {
            int index = listView.getSelectionModel().getSelectedIndex();

            if (index != -1) {
                manager.finishTask(index);
                refreshList();
            }
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(15));
        layout.getChildren().addAll(
                titleLabel,
                taskField,
                groupField,
                addPersonalBtn,
                addGroupBtn,
                listView,
                finishBtn
        );

        Scene scene = new Scene(layout, 360, 520);

        stage.setTitle("TaskNest App");
        stage.setScene(scene);
        stage.show();
    }

    private void refreshList() {
        listView.getItems().setAll(manager.getTasks());
    }

    public static void main(String[] args) {
        launch();
    }
}
