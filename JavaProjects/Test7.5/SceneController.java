import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class SceneController extends Account {

    private Stage stage;
    private Scene scene;
    private Parent root;

    int idNumber;

    // Main Page
    @FXML
    void ExitSystemMain(ActionEvent event) throws IOException {
        Platform.exit();
    }

    @FXML
    void GoToDCPageMain(ActionEvent event) {

    }

    @FXML
    void LoginToSystemMain(ActionEvent event) throws IOException {
        Object[] possibleValues = { "Donor", "NGO" };
        Object selectedValue = JOptionPane.showInputDialog(null,
                "Choose the account type", "Register As",
                JOptionPane.INFORMATION_MESSAGE,null,
                possibleValues, possibleValues[0]);

        if (selectedValue == null){
            root = FXMLLoader.load(getClass().getResource("MainPage.fxml"));
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }

        else {
            if (selectedValue.equals("Donor")) {
                root = FXMLLoader.load(getClass().getResource("LoginDonorPage.fxml"));
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            }
    
            else if (selectedValue.equals("NGO")) {
                root = FXMLLoader.load(getClass().getResource("LoginNGOPage.fxml"));
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            }
    
            else {
                root = FXMLLoader.load(getClass().getResource("MainPage.fxml"));
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
    
            }
        }
    }
        

    // Registration page
    @FXML
    private TextField username;

    @FXML
    private TextField password;

    @FXML
    private TextField name;

    // Register Donor
    @FXML
    private TextField telephone;
    // Register NGO
    @FXML
    private TextField manpower;

    // Register button from main page
    @FXML
    void RegisterNewAccountMain(ActionEvent event) throws IOException {
        Object[] possibleValues = { "Donor", "NGO" };
        Object selectedValue = JOptionPane.showInputDialog(null,
                "Choose the account type", "Register As",
                JOptionPane.INFORMATION_MESSAGE, null,
                possibleValues, possibleValues[0]);

        if (selectedValue == null){
            root = FXMLLoader.load(getClass().getResource("MainPage.fxml"));
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
        else {
            if (selectedValue.equals("Donor")) {
                root = FXMLLoader.load(getClass().getResource("RegisterPageDonor.fxml"));
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            }

            else if (selectedValue.equals("NGO")) {
                root = FXMLLoader.load(getClass().getResource("RegisterPageNGO.fxml"));
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            }

            else {
                root = FXMLLoader.load(getClass().getResource("MainPage.fxml"));
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();

            }
        }
    }

    // Register donor
    @FXML
    void RegisterNewAccountRegister(ActionEvent event) throws IOException {
        ArrayList<NewAccount> accounts = readAllAccount();

        int count = 0;
        for (int i = 0; i < accounts.size(); i++) {
            if (username.getText().equals(accounts.get(i).getUsername())) {
                count = 1;
            }
        }
        if (count == 1) {
            JOptionPane.showMessageDialog(null, "Username already exists, please try again!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        } else if (username.getText().equals("") || password.getText().equals("") || name.getText().equals("")
                || telephone.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Inputs cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
        }

        else {
            accounts.add(new NewAccount(username.getText(), password.getText(), name.getText(), "Donor",
                    telephone.getText()));
            saveNewAccountToFile(accounts);
            JOptionPane.showMessageDialog(null, "Account successfully registered", "Success",
                    JOptionPane.PLAIN_MESSAGE);
            root = FXMLLoader.load(getClass().getResource("MainPage.fxml"));
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        }
    }

    // Register NGO
    @FXML
    void RegisterNGO(ActionEvent event) throws IOException {
        ArrayList<NewAccount> accounts = readAllAccount();

        int count = 0;
        for (int i = 0; i < accounts.size(); i++) {
            if (username.getText().equals(accounts.get(i).getUsername())) {
                count = 1;
            }
        }
        if (count == 1) {
            JOptionPane.showMessageDialog(null, "Username already exists, please try again!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        } else if (username.getText().equals("") || password.getText().equals("") || name.getText().equals("")
                || manpower.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Inputs cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
        }

        else {
            accounts.add(
                    new NewAccount(username.getText(), password.getText(), name.getText(), "NGO", manpower.getText()));
            saveNewAccountToFile(accounts);
            JOptionPane.showMessageDialog(null, "Account successfully registered", "Success",
                    JOptionPane.PLAIN_MESSAGE);
            root = FXMLLoader.load(getClass().getResource("MainPage.fxml"));
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
    }

    // Login Donor Page

    

    @FXML
    private TextField passdonor;

    @FXML
    private TextField userdonor;

    @FXML
    void loginButtonLoginPage(ActionEvent event) throws IOException {
        ArrayList<NewAccount> accounts = readAllAccount();

        int count = 0;
        for (int i = 0; i < accounts.size(); i++) {
            if (userdonor.getText().equals(accounts.get(i).getUsername())
                    && passdonor.getText().equals(accounts.get(i).getPassword())
                    && accounts.get(i).getAccountType().equals("Donor")) {
                count = 1;
                idNumber = i;
            }
        }
        if (count == 1) {
            JOptionPane.showMessageDialog(null, "Account successfully login", "Success",
                    JOptionPane.PLAIN_MESSAGE);
                    root = FXMLLoader.load(getClass().getResource("DonorPage.fxml"));
                    stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                    scene = new Scene(root);
                    stage.setScene(scene);
                    stage.show();
        } else if (userdonor.getText().equals("") || passdonor.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Inputs cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Invalid username or password", "Error",
                    JOptionPane.PLAIN_MESSAGE);
        }
    }

    // Login NGO Page
    @FXML
    private TextField passNGO;

    @FXML
    private TextField userNGO;

    @FXML
    void loginButtonNGO(ActionEvent event) throws IOException {
        ArrayList<NewAccount> accounts = readAllAccount();

        int count = 0;
        for (int i = 0; i < accounts.size(); i++) {
            if (userNGO.getText().equals(accounts.get(i).getUsername())
                    && passNGO.getText().equals(accounts.get(i).getPassword())
                    && accounts.get(i).getAccountType().equals("NGO")) {
                count = 1;
                idNumber = i;
            }
        }
        if (count == 1) {
            JOptionPane.showMessageDialog(null, "Account successfully login", "Success",
                    JOptionPane.PLAIN_MESSAGE);
        } else if (userdonor.getText().equals("") || passdonor.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Inputs cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Invalid username or password", "Error",
                    JOptionPane.PLAIN_MESSAGE);
        }
    }

    // Donor page
    @FXML
    void EnterAidsDonor(ActionEvent event) throws IOException {
        ArrayList<NewAccount> accounts = readAllAccount();
        System.out.println(accounts.get(idNumber).getUsername());
        System.out.println(idNumber);
    }

    @FXML
    void ExitButtonDonor(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("MainPage.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void ViewAidsDonor(ActionEvent event) {

    }

    // NGO page

    @FXML
    void EnterAidsNGO(ActionEvent event) {

    }

    @FXML
    void ExitButtonNGO(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("MainPage.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    

    @FXML
    void ViewAidsNGO(ActionEvent event) {

    }

















    private static ArrayList<NewAccount> readAllAccount() throws IOException {
        ArrayList<NewAccount> accounts = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get("account.csv"));
        for (int i = 0; i < lines.size(); i++) {
            // split a line by comma
            String[] items = lines.get(i).split(",");
            accounts.add(new NewAccount(items[0], items[1], items[2], items[3], items[4]));

        }
        return accounts;
    }

    private static void saveNewAccountToFile(ArrayList<NewAccount> accounts) throws IOException {
        // read donor.csv into a list of lines.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < accounts.size(); i++)
            sb.append(accounts.get(i).toCSVString() + "\n");
        Files.write(Paths.get("account.csv"), sb.toString().getBytes());
    }

}
