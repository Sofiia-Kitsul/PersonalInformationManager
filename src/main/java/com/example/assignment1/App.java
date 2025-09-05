package com.example.assignment1;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.geometry.Pos;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;


public class App extends Application {
    //variables

    //stage variable
    private Stage stage;
    //lists to store the data
    private ArrayList<Label> adding = new ArrayList<>();
    private ArrayList<Label> emails = new ArrayList<>();
    private ArrayList<Label> phones = new ArrayList<>();
    //scene o variables
    private Scene scene0;
    private Button add;
    private Button displayAll;
    //scene 1 variables
    private Scene scene1;
    //buttons
    private  final Button addContacts = new Button("Add");
    private  final Button clearFields = new Button("Clear");
    private  final Button backToMain = new Button("Back");
    //textfields
    TextField addName = new TextField();
    TextField addEmail = new TextField();
    TextField addPhone = new TextField();
    //setting the id so that css file can use it
    private  final Button secondMain = new Button("Back");
    {
        clearFields.setId("clearFields");
        backToMain.setId("backToMain");
        secondMain.setId("secondMain");
    }
    //scene 2 variable
    private Scene scene2;

    
    //main method
    public static void main(String[] args){
        launch(args);
    }

    @Override
    //start: creates the stage and shows scene 0
    public void start(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("Personal Information Manager");
        scene0 = createSceneZero();
        //adding css file reference so that the computer knows where to look for the directions regarding design
        scene0.getStylesheets().add(App.class.getResource("styles.css").toExternalForm());

        stage.setScene(scene0);
//not resizable stage
        stage.setResizable(false);
        stage.show();
    }



//scene 0
    private Scene createSceneZero(){
        //assigning values-titles to buttons
        add = new Button("Add Contact");
        displayAll = new Button("Display all");
        //creating the scene
        scene0 = new Scene(createContentScene0(), 420, 420);
        //set on action if add button is clicked
        add.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                //creates scene 1 and takes you there
                scene1 = createSceneOne();
                switchScenes(scene1);
            }
        });
        //set on action if displayALL button is clicked
        displayAll.setOnAction(event -> {
            //creates scene 2 and takes you there
            scene2 = createSceneTwo();
            switchScenes(scene2);
        });

        return scene0;
    }
//creates the content of scene 0
    private VBox createContentScene0() {
        //creating label and positioning it
        Label greeting = new Label("Manage your contacts!");
        greeting.setAlignment(Pos.CENTER);
        //creating h box to hold buttons
        HBox hBox = new HBox(30);
        hBox.setAlignment(Pos.CENTER);
        hBox.getChildren().addAll(
                add,
                displayAll
        );

//creating v box to hold buttons and label together
        VBox vBox = new VBox(30);
        vBox.getChildren().addAll(
                greeting,
                hBox
        );

//positioning vbox
        vBox.setAlignment(Pos.CENTER);
        return vBox;
    }

//scene 1
    private Scene createSceneOne(){
        //creating teh scene
        scene1 = new Scene(createGrid(),420, 420);
        //adding css file reference so that the computer knows where to look for the directions regarding design
        scene1.getStylesheets().add(App.class.getResource("styles.css").toExternalForm());


        //clears fields
        clearFields.setOnAction(this::handleClearFields);
        //set on action if backtoMain is clicked
        backToMain.setOnAction(event -> {
            //returns to scene0
            switchScenes(scene0);
        });

        // Enter key should trigger "Add Contact" when in any field
        //   - Escape key should clear all fields
        addName.setOnKeyPressed(event ->{
            if (event.getCode()==KeyCode.ENTER){
                //saves contacts(emails, names, phones) in a label and adds to the list with that type(phones, emails,names)
                //making sure that fields are not empty
                if (!addName.getText().trim().isEmpty() &&
                        !addEmail.getText().trim().isEmpty() &&
                        !addPhone.getText().trim().isEmpty() ) {
                    //making sure that emails contain @
                    if(addEmail.getText().contains("@") == true) {
                        //making sure that there are only dashes and numbers in the textfield addPhones
                        if (addPhone.getText().matches("[0-9-]+")) {
                            String n = new String(addName.getText());
                            Label s = new Label("Name: " + n + " |");
                            adding.add(s);

                            String m = new String(addEmail.getText());
                            Label k = new Label("Email: " + m + " |");
                            emails.add(k);

                            String l = new String(addPhone.getText());
                            Label h = new Label("Phone: " + l + " |");
                            phones.add(h);
//creating pop up(alert to be specific)confirming the addition
                            Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                            newAlert.setContentText("Contact added successfully!");
                            newAlert.showAndWait();
                            //clears the fields
                            addName.setText("");
                            addEmail.setText("");
                            addPhone.setText("");
                            addName.requestFocus();
                        }

                        else {
                            //alerts that input was invalid and thus not added
                            Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                            newAlert.setContentText("Invalid input!");
                            newAlert.showAndWait();
                        }
                    }
                    else {
                        //alerts that input was invalid and thus not added
                        Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                        newAlert.setContentText("Invalid input!");
                        newAlert.showAndWait();
                    }
                }
                //if the input was not what we needed:
                else {
                    //alerts that input was invalid and thus not added
                    Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                    newAlert.setContentText("Invalid input!");
                    newAlert.showAndWait();
                }
            }
            else if (event.getCode()==KeyCode.ESCAPE){
                //clears all fields
                addName.setText("");
                addEmail.setText("");
                addPhone.setText("");
                addName.requestFocus();
            }

        });
        addEmail.setOnKeyPressed(event ->{
            if (event.getCode()==KeyCode.ENTER){
                //saves contacts(emails, names, phones) in a label and adds to the list with that type(phones, emails,names)
                //making sure that fields are not empty
                if (!addName.getText().trim().isEmpty() &&
                        !addEmail.getText().trim().isEmpty() &&
                        !addPhone.getText().trim().isEmpty() ) {
                    //making sure that emails contain @
                    if(addEmail.getText().contains("@") == true) {
                        //making sure that there are only dashes and numbers in the textfield addPhones
                        if (addPhone.getText().matches("[0-9-]+")) {
                            String n = new String(addName.getText());
                            Label s = new Label("Name: " + n + " |");
                            adding.add(s);

                            String m = new String(addEmail.getText());
                            Label k = new Label("Email: " + m + " |");
                            emails.add(k);

                            String l = new String(addPhone.getText());
                            Label h = new Label("Phone: " + l + " |");
                            phones.add(h);
//creating pop up(alert to be specific)confirming the addition
                            Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                            newAlert.setContentText("Contact added successfully!");
                            newAlert.showAndWait();
                            //clears the fields
                            addName.setText("");
                            addEmail.setText("");
                            addPhone.setText("");
                            addName.requestFocus();
                        }

                        else {
                            //alerts that input was invalid and thus not added
                            Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                            newAlert.setContentText("Invalid input!");
                            newAlert.showAndWait();
                        }
                    }
                    else {
                        //alerts that input was invalid and thus not added
                        Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                        newAlert.setContentText("Invalid input!");
                        newAlert.showAndWait();
                    }
                }
                //if the input was not what we needed:
                else {
                    //alerts that input was invalid and thus not added
                    Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                    newAlert.setContentText("Invalid input!");
                    newAlert.showAndWait();
                }
            }
            else if (event.getCode()==KeyCode.ESCAPE){
                //clears all fields
                addName.setText("");
                addEmail.setText("");
                addPhone.setText("");
                addName.requestFocus();
            }
        });
        addPhone.setOnKeyPressed(event ->{
            if (event.getCode()==KeyCode.ENTER){
                //saves contacts(emails, names, phones) in a label and adds to the list with that type(phones, emails,names)
                //making sure that fields are not empty
                if (!addName.getText().trim().isEmpty() &&
                        !addEmail.getText().trim().isEmpty() &&
                        !addPhone.getText().trim().isEmpty() ) {
                    //making sure that emails contain @
                    if(addEmail.getText().contains("@") == true) {
                        //making sure that there are only dashes and numbers in the textfield addPhones
                        if (addPhone.getText().matches("[0-9-]+")) {
                            String n = new String(addName.getText());
                            Label s = new Label("Name: " + n + " |");
                            adding.add(s);

                            String m = new String(addEmail.getText());
                            Label k = new Label("Email: " + m + " |");
                            emails.add(k);

                            String l = new String(addPhone.getText());
                            Label h = new Label("Phone: " + l + " |");
                            phones.add(h);
//creating pop up(alert to be specific)confirming the addition
                            Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                            newAlert.setContentText("Contact added successfully!");
                            newAlert.showAndWait();
                            //clears the fields
                            addName.setText("");
                            addEmail.setText("");
                            addPhone.setText("");
                            addName.requestFocus();
                        }

                        else {
                            //alerts that input was invalid and thus not added
                            Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                            newAlert.setContentText("Invalid input!");
                            newAlert.showAndWait();
                        }
                    }
                    else {
                        //alerts that input was invalid and thus not added
                        Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                        newAlert.setContentText("Invalid input!");
                        newAlert.showAndWait();
                    }
                }
                //if the input was not what we needed:
                else {
                    //alerts that input was invalid and thus not added
                    Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                    newAlert.setContentText("Invalid input!");
                    newAlert.showAndWait();
                }
            }
            else if (event.getCode()==KeyCode.ESCAPE){
                //clears all fields
                addName.setText("");
                addEmail.setText("");
                addPhone.setText("");
                addName.requestFocus();
            }
        });
        //set on action if addContacts is clicked
        addContacts.setOnAction(event -> {
                //saves contacts(emails, names, phones) in a label and adds to the list with that type(phones, emails,names)
                //making sure that fields are not empty
                if (!addName.getText().trim().isEmpty() &&
                        !addEmail.getText().trim().isEmpty() &&
                        !addPhone.getText().trim().isEmpty() ) {
                    //making sure that emails contain @
                    if(addEmail.getText().contains("@") == true) {
                        //making sure that there are only dashes and numbers in the textfield addPhones
                        if (addPhone.getText().matches("[0-9-]+")) {
                            String n = new String(addName.getText());
                            Label s = new Label("Name: " + n + " |");
                            adding.add(s);

                            String m = new String(addEmail.getText());
                            Label k = new Label("Email: " + m + " |");
                            emails.add(k);

                            String l = new String(addPhone.getText());
                            Label h = new Label("Phone: " + l + " |");
                            phones.add(h);
//creating pop up(alert to be specific)confirming the addition
                            Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                            newAlert.setContentText("Contact added successfully!");
                            newAlert.showAndWait();
                            //clears the fields
                            addName.setText("");
                            addEmail.setText("");
                            addPhone.setText("");
                            addName.requestFocus();}

                        else {
                            //alerts that input was invalid and thus not added
                            Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                            newAlert.setContentText("Invalid input!");
                            newAlert.showAndWait();}
                    }
                }
            //if the input was not what we needed:
                else{
                    //alerts that input was invalid and thus not added
                    Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
                    newAlert.setContentText("Invalid input!");
                    newAlert.showAndWait();
                 }
        });

        return scene1;
    }


//creates the content of the scene
    private GridPane createGrid(){
        //creating the grid and its look
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
//creating labels
        Label name = new Label("Name: ");
        Label email = new Label("Email: ");
        Label phone = new Label("Phone: ");
//setting hints of what to enter in  textfields
        addName.setPromptText( "Enter full name");
        addEmail.setPromptText("name@email.com");
        addPhone.setPromptText("555-123-4567");
//creating h box that hold two buttons
        HBox hBox = new HBox(10);
        hBox.getChildren().addAll(
                clearFields,
                backToMain
        );

//finally creating a grid
        grid.add(name, 0, 0);
        grid.add(addName, 1, 0);
        grid.add(email, 0, 1);
        grid.add(addEmail, 1, 1);
        grid.add(phone, 0, 2);
        grid.add(addPhone, 1, 2);
        grid.add(addContacts, 0, 3 );
        grid.add(hBox, 1, 3);
        addName.requestFocus();


        return grid;
    }
//scene 3
    private Scene createSceneTwo(){
        //creating grid
        GridPane grid = createGridDisplay();
        //creating borderpane
        BorderPane root = new BorderPane();
        //creating scrollpane
        ScrollPane scrollPane = new ScrollPane();
        //setting scroll pane content
        scrollPane.setContent(grid);
        //making sure that the content is starting in teh middle of the page if we have few contacts only(it is best i can do to explain, but basically it like centeres itself in this way)
        scrollPane.setFitToHeight(true);
        scrollPane.setFitToWidth(true);
        //borderpane centers scrollpane
        root.setCenter(scrollPane);
//screating the scene
        scene2 = new Scene(root, 600, 500);
        //adding css file reference so that the computer knows where to look for the directions regarding design
        scene2.getStylesheets().add(App.class.getResource("styles.css").toExternalForm());
        //call set on action is second main buttun is clicked which returns to the scene0
        secondMain.setOnAction(event -> {
            switchScenes(scene0);
        });
        return scene2;
    }
//creating the grid
    private GridPane createGridDisplay(){
        //grid creation
        GridPane grid = new GridPane();
        //grid styling
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setStyle(
            "-fx-padding: 20;"+
            "-fx-hgap: 15;"+
            "-fx-vgap: 15;"
        );
//h box that hold a button
        HBox hBox = new HBox(30);
        hBox.setAlignment(Pos.CENTER);
        hBox.getChildren().addAll(
                secondMain
        );

//adding the buutton at the top of the grid and making it so it is continuous for 3 columns
        grid.add(hBox, 0,0);
        grid.setColumnSpan(hBox, 3);
//creates the rest of teh grid
        for (int i = 0; i<adding.size(); i++){
            //style of the labels and adding them to teh grid to the corresponding columns
            adding.get(i).setStyle(
                 "-fx-font-family: \"Times New Roman\";"+
                 "-fx-font-size: 18px;"+
                 "-fx-text-fill: #333333;"
            );
            grid.add(adding.get(i), 0, i+1);
            emails.get(i).setStyle(
                    "-fx-font-family: \"Times New Roman\";"+
                            "-fx-font-size: 18px;"+
                            "-fx-text-fill: #333333;"
            );
            grid.add(emails.get(i), 1, i+1);
            phones.get(i).setStyle(
                    "-fx-font-family: \"Times New Roman\";"+
                            "-fx-font-size: 18px;"+
                            "-fx-text-fill: #333333;"
            );
            grid.add(phones.get(i), 2, i+1);
        }




        return grid;
    }


//clears fields
private void handleClearFields(ActionEvent event) {
    addName.setText("");
    addEmail.setText("");
    addPhone.setText("");
    addName.requestFocus();
}
//switch scene method which changes the scenes displayed
    public void switchScenes(Scene scene){
        stage.setScene(scene);
    }


}
