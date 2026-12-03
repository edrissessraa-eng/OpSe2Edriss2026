package gui.guiFahrraederUndZubehoer;
import business.FahrraederModel;
import javafx.stage.Stage;

public class FahrraederUndZubehoerControl {
	
	private FahrraederUndZubehoerView
		fahrraederUndZubehoerView;
private FahrraederModel fahrraederModel;
public FahrraederUndZubehoerControl(Stage primaryStage){
		this.fahrraederModel = new FahrraederModel(); 		
	this.fahrraederUndZubehoerView 
	 	= new FahrraederUndZubehoerView(this, primaryStage,
		FahrraederModel);
}
}



