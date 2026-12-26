import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MainTest extends Application  {

    
    Stage window;
    Button register, login, disDistributionCenter, exit;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        window = primaryStage;
        window.setTitle("Welcome to Aid Distribution System");

        register = new Button("Register new account");
        login = new Button("Login account");
        disDistributionCenter = new Button("Distribution center");
        exit = new Button("Exit program");
        exit.setOnAction(e -> window.close());

        StackPane layout = new StackPane();
        layout.getChildren().addAll(register, login, disDistributionCenter, exit);
        Scene scene = new Scene(layout,550, 400);
        window.setScene(scene);
        window.show();

    }
}
