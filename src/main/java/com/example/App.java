
package com.example;

import java.io.IOException;
import java.util.List;

import com.example.model.Book;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private static Scene scene;
    private static BookSearch bookSearch;

    @Override
    public void start(Stage stage) throws IOException {

        bookSearch = new BookSearch(new InMemoryBookRepository());

        scene = new Scene(loadFXML("search"), 640, 480);
        stage.setScene(scene);
        stage.setTitle("書籍推薦アプリ");
        stage.show();
    }

    public static List<Book> searchBooks(String genre, String length) {
        return bookSearch.search(genre, length);
    }

    public static void showRecommendations(List<Book> books) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("recommendations.fxml"));

        Parent root = loader.load();

        RecommendationsController controller = loader.getController();
        controller.setBooks(books);

        scene.setRoot(root);
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource(fxml + ".fxml"));

        return loader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
