


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * This panel is the basic panel, inside which other panels are placed.  
 * Before beginning to implement, design the structure of your GUI in order to 
 * understand what panels go inside which ones, and what buttons or other components
 * go in which panels.  
 * @author ralexander
 *
 */
//make the main panel's layout be a VBox
public class FXMainPane extends VBox {

	//student Task #2:
	//  declare five buttons, a label, and a textfield
	//  declare two HBoxes
	private Button helloButton, howdyButton, chineseButton, clearButton, exitButton;
    private Label feedbackLabel;
    private TextField feedbackTextField;
    private HBox topHBox, bottomHBox;
	//student Task #4:
	//  declare an instance of DataManager
    private DataManager dataManager;
	/**
	 * The MainPanel constructor sets up the entire GUI in this approach.  Remember to
	 * wait to add a component to its containing component until the container has
	 * been created.  This is the only constraint on the order in which the following 
	 * statements appear.
	 */
	FXMainPane() {
		//student Task #2:
		//  instantiate the buttons, label, and textfield
		helloButton = new Button("Hello");
        howdyButton = new Button("Howdy");
        chineseButton = new Button("Chinese");
        clearButton = new Button("Clear");
        exitButton = new Button("Exit");
        feedbackLabel = new Label("Feedback:");
        feedbackTextField = new TextField();
        feedbackTextField.setPrefWidth(200);
		//  instantiate the HBoxes
		topHBox = new HBox();
        bottomHBox = new HBox();
		
        
		//student Task #4:
		//  instantiate the DataManager instance
        dataManager = new DataManager();
		//  set margins and set alignment of the components
        topHBox.setAlignment(Pos.CENTER);
        bottomHBox.setAlignment(Pos.CENTER);
        HBox.setMargin(helloButton, new Insets(10));
        HBox.setMargin(howdyButton, new Insets(10));
        HBox.setMargin(chineseButton, new Insets(10));
        HBox.setMargin(clearButton, new Insets(10));
        HBox.setMargin(exitButton, new Insets(10));
        HBox.setMargin(feedbackLabel, new Insets(10));
        HBox.setMargin(feedbackTextField, new Insets(10));
		//student Task #3:
		//  add the label and textfield to one of the HBoxes
        topHBox.getChildren().addAll(feedbackLabel, feedbackTextField);
		//  add the buttons to the other HBox
        bottomHBox.getChildren().addAll(helloButton, howdyButton, chineseButton, clearButton, exitButton);
		//  add the HBoxes to this FXMainPanel (a VBox)
        this.getChildren().addAll(topHBox, bottomHBox);
        this.setAlignment(Pos.CENTER);
	
	//Task #4:
	//  create a private inner class to handle the button clicks
	ButtonHandler buttonHandler = new ButtonHandler();
    helloButton.setOnAction(buttonHandler);
    howdyButton.setOnAction(buttonHandler);
    chineseButton.setOnAction(buttonHandler);
    clearButton.setOnAction(buttonHandler);
    exitButton.setOnAction(buttonHandler);
    }
	private class ButtonHandler implements EventHandler<ActionEvent> {
        @Override
        public void handle(ActionEvent event) {
            Button sourceButton = (Button) event.getSource();
            
            if (sourceButton == helloButton) {
                String response = dataManager.getHello();
                feedbackTextField.setText(response);
            } 
            else if (sourceButton == howdyButton) {
                String response = dataManager.getHowdy();
                feedbackTextField.setText(response);
            } 
            else if (sourceButton == chineseButton) {
                String response = dataManager.getChinese();
                feedbackTextField.setText(response);
            } 
            else if (sourceButton == clearButton) {
                feedbackTextField.setText("");
            } 
            else if (sourceButton == exitButton) {
                Platform.exit();
                System.exit(0);
            }
        }
	}
}
	
