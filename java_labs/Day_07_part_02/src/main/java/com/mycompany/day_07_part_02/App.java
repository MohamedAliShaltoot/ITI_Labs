package com.mycompany.day_07_part_02;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.effect.Reflection;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;



public class App extends Application {
    
   App(){
   
   System.out.println("Constructor called.");
   }

   
   @Override
   public void stop(){
       System.out.println("Stop called.");
   }
   
    
   @Override
    public void init(){
       System.out.println("init called.");
   }
    @Override
    public void start(Stage stage) {
        Reflection reflection = new Reflection();
 reflection.setFraction(0.7);

 Text text = new Text();
 text.setX(10.0);
 text.setY(50.0);
 text.setCache(true);
 text.setText("Hello World");
 text.setFill(Color.RED);
 text.setFont(Font.font(null, FontWeight.BOLD, 40));
 text.setEffect(reflection);


        Stop[] stops = new Stop[] {
            new Stop(0, Color.BLACK),
            new Stop(0.5, Color.WHITE),
            new Stop(1, Color.BLACK)
};

       
        LinearGradient lg1 = new LinearGradient(
            0, 0, 1, 0, true, CycleMethod.NO_CYCLE, stops
);


        Rectangle r1 = new Rectangle(400, 300);
        r1.setFill(lg1);
        StackPane rootPane = new StackPane(r1,text);
        var scene = new Scene(rootPane,400,300);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}