package com.excalibur.media.ui.controller;

import com.excalibur.media.formatter.service.MediaService;
import com.excalibur.media.support.exception.OperationNotSupportedException;
import com.excalibur.media.ui.model.FileType;
import com.excalibur.media.support.exception.OperationFailedException;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.net.URL;
import java.util.Arrays;
import java.util.ResourceBundle;
import java.util.function.BiFunction;

public class UIController implements Initializable {

    @FXML
    private TextField filePath;

    @FXML
    private ComboBox<String> fileType;

    @FXML
    private TextArea output;

    @FXML
    private CheckBox includeSubfolders;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        this.fileType.setItems(
                FXCollections.observableList(
                        Arrays
                                .stream(FileType.values())
                                .map(FileType::getLabel)
                                .toList()
                )
        );
        this.fileType.getSelectionModel().selectFirst();
    }

    public void onPathButtonClick() {
        //TODO
    }

    public void onHashButtonClick() {
        doCommand((path, service) -> service.hashFiles(path));
    }

    public void onFormatButtonClick() {
        doCommand((path, service) -> String.format("Formatted %s files", service.renameFiles(path)));
    }

    public void onCountButtonClick() {
        doCommand((path, service) -> String.format("Found %s files", service.countFiles(path)));
    }

    private void doCommand(BiFunction<String, MediaService, String> f) {

        this.output.setText("Working...");
        String path = filePath.getText();
        FileType type = FileType.of(fileType.getValue());

        if (type != null && path != null && !path.isBlank()) {
            try {
                this.output.setText(
                        f.apply(
                                path.replaceAll("['|\"]", ""),
                                MediaService.forTypeWithRecursive(
                                        type.getFilenameType(),
                                        includeSubfolders.isSelected()
                                )
                        )
                );
            } catch (OperationFailedException e) {
                System.err.printf("%nException - %sCause - %s%n", e.getMessage(), e.getCause());
                e.printStackTrace();
                System.err.println();
                this.output.setText(e.getMessage());
            } catch (OperationNotSupportedException e) {
                System.err.println(e.getMessage());
                this.output.setText(e.getMessage());
            }
        } else {
            this.output.setText("Path or type is missing!");
        }
    }

}