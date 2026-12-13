
package com.example;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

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

        backButton.setOnAction(e -> {
            try {
                App.setRoot("search");
            } catch (IOException er) {
                er.printStackTrace();
            }
        });
    }

    /**
     * 書籍一覧を画面に表示する
     * @param books
     */
    public void setBooks(List<Book> books) {
        Objects.requireNonNull(books, "books must not be null");
        
        bookListContainer.getChildren().clear();

        for (Book book : books) {
            String pageCount = book.getPageCount() == null 
            ? "ページ不明" 
            : book.getPageCount() + "ページ";

            Label label = new Label(
                    book.getTitle()
                    + " / " 
                    + book.getCategories()
                    + " / " 
                    + pageCount
            );

            bookListContainer.getChildren().add(label);
        }
    }
}
