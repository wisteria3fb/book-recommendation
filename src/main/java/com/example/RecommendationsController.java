
package com.example;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

import com.example.model.Book;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

public class RecommendationsController {
    @FXML
    private Label titleLabel;

    @FXML
    private Label descriptionLabel;

    @FXML
    private ListView<String> bookList;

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
     * 
     * @param books
     */
    public void setBooks(List<Book> books) {
        Objects.requireNonNull(books, "books must not be null");
    
        List<String> labels = books.stream().map(
            book -> {
                String pageCount = book.getPageCount() == null
                ? "ページ不明"
                : book.getPageCount() + "ページ";
                return book.getTitle() 
                    + " / " 
                    + book.getCategories()
                    + " / " 
                    + pageCount;
            }).toList();
            System.out.println(labels);
            bookList.getItems().setAll(labels);
    }
}
