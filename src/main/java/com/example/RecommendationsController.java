
package com.example;

import java.io.IOException;
import java.util.List;

import com.example.model.Book;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class RecommendationsController {
    @FXML
    private Label titleLabel;

    @FXML
    private Label descriptionLabel;


    @FXML
    private Button backButton;

    @FXML
    private VBox bookListContainer;

    @FXML
    private void initialize() {

        // 戻るボタンのイベントを設定
        backButton.setOnAction(e -> {
            try {
                App.setRoot("search");
            } catch (IOException er) {
                er.printStackTrace();
            }
        });
    }

    public void setBooks(List<Book> books) {

        bookListContainer.getChildren().clear();

        if (books.isEmpty()) {
            bookListContainer.getChildren().add(
                    new Label("条件に合う本が見つかりませんでした。"));
            return;
        }

        for (Book book : books) {
            Label label = new Label(
                    book.getTitle()
                    + " / " + book.getGenre()
                    + " / " + book.getLength()
            );

            bookListContainer.getChildren().add(label);
        }
    }
}
