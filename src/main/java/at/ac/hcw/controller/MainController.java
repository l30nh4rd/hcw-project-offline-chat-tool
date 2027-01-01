package at.ac.hcw.controller;

import at.ac.hcw.service.Client;
import at.ac.hcw.service.Server;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.shape.Circle;
import javafx.scene.control.TextArea;


public class MainController implements Initializable {
    private String username;
    private final Client client = new Client();
    private boolean clientConnected = false;
    private Server server;

    // FXML Element definition

    @FXML
    private TextField settingsUsernameField;

    @FXML
    private TextField settingsServerField;

    @FXML
    private TextField settingsPortField;

    @FXML
    private Button settingsConnectButton;

    @FXML
    private Circle serverStatusIndicator;

    @FXML
    private TextField serverAddressField;

    @FXML
    private TextField serverPortField;

    @FXML
    private Button serverStartButton;

    @FXML
    private Button serverStopButton;

    @FXML
    private TextArea chatInputArea;

    @FXML
    private Button chatSendButton;

    @FXML
    private Button chatAttachmentButton;


    // FXML Event Methods

    @FXML
    void settingsConnectButtonClicked() {
        this.username = settingsUsernameField.getText();
        String host = settingsServerField.getText();
        int port;

        try {
            port = Integer.parseInt(settingsPortField.getText());
        } catch (NumberFormatException e) {
            System.out.println("Error: port must be a number");
            return;
        }

        try {
            this.client.connect(host, port);
        } catch (IOException e) {
            System.out.println("Error: Connection to server failed;");
            return;
        }

        chatInputArea.setDisable(false);
        chatSendButton.setDisable(false);
        chatAttachmentButton.setDisable(false);
    }

    @FXML
    void serverStartButtonClicked() {
        String host = serverAddressField.getText();
        int port;

        try {
            port = Integer.parseInt(serverPortField.getText());
        } catch (NumberFormatException e) {
            System.out.println("Error: port must be a number");
            return;
        }

        if (server != null && server.isRunning()){
            System.out.println("Server already running");
            return;
        }
        server = new Server(port);
        try {
            server.start();
        } catch (IOException e) {
            System.out.println("Error starting server: " + e.getMessage());
        }


    }

    @FXML
    void serverStopButtonClicked() {
        if (server != null){
            server.stop();
            server = null;
        }
    }

    @FXML
    void chatAttachmentButtonClicked() {

    }

    @FXML
    void chatSendButtonClicked() {
        this.client.send(chatInputArea.getText());
    }


    // Initialization

    @FXML
    public void initialize(URL location, ResourceBundle resources) {
        chatInputArea.setDisable(true);
        chatSendButton.setDisable(true);
        chatAttachmentButton.setDisable(true);
    }
}
