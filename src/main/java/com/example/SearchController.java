
package com.example;

import java.io.IOException;
import java.util.List;

import com.example.model.Book;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;

public class SearchController {

    @FXML
    private ComboBox<String> lengthComBox;

    @FXML
    private Button searchButton;

    @FXML
    private ComboBox<String> genreComBox;

    @FXML
    private void initialize() {

        genreComBox.getItems().addAll(
                "小説",
                "漫画",
                "ビジネス書",
                "実用書",
                "その他"
        );

        lengthComBox.getItems().addAll(
                "短い",
                "普通",
                "長い"
        );

        // ボタンのイベント
        searchButton.setOnAction(event -> handleSearch());
    }

    private final AlertView alertView = new AlertView();

    private void handleSearch() {

        String genre = genreComBox.getValue();
        String length = lengthComBox.getValue();

        if (genre == null || length == null) {
            alertView.showWarning();
            return ;
        }

        // 検索処理を呼び出す
        List<Book> results = App.searchBooks(genre, length);

        // 検索結果画面へ渡す
        try {
            App.showRecommendations(results);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
