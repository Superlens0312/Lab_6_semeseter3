/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab_6;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 *
 * @author 2488638
 */
public class Lab_6 extends Application{
     // Constants for the scene size
     final double SCENE_WIDTH = 520.0;
     final double SCENE_HEIGHT = 520.0;

     // Constants for each square's XY coordinates
     final int X1 = 10, Y1 = 10; // Square #1
     final int X2 = 60, Y2 = 60; // Square #1
     final int X3 = 110, Y3 = 110; // Square #3

     // Constants for each square's width and height
     final int WIDTH1 = 500, HEIGHT1 = 500; // Square #1
     final int WIDTH2 = 400, HEIGHT2 = 400; // Square #2
     final int WIDTH3 = 300, HEIGHT3 = 300; // Square #3

     // Constants for the circle's geometry
     final int CENTER_X = 260, CENTER_Y = 260, RADIUS = 150;


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage)  {
       //Task 1
//        Rectangle square1 = new Rectangle();
//        square1.setStroke(Color.BLACK);
//        square1.setFill(null);
//        square1.setWidth(WIDTH1);
//        square1.setHeight(HEIGHT1);
//        square1.setLayoutX(X1);
//        square1.setLayoutY(Y1);
//        
//        Rectangle square2 = new Rectangle();
//        square2.setStroke(Color.BLACK);
//        square2.setFill(null);
//        square2.setWidth(WIDTH2);
//        square2.setHeight(HEIGHT2);
//        square2.setLayoutX(X2);
//        square2.setLayoutY(Y2);
//        
//        Rectangle square3 = new Rectangle();
//        square3.setStroke(Color.BLACK);
//        square3.setFill(null);
//        square3.setWidth(WIDTH3);
//        square3.setHeight(HEIGHT3);
//        square3.setLayoutX(X3);
//        square3.setLayoutY(Y3);
//        
//        Line line1 = new Line(10,10,110,110);
//        
//        Line line2 = new Line(510,10,410,110);
//        
//        Line line3 = new Line(10,510,110,410);
//        
//        Line line4 = new Line(510,510,410,410);
//        
//        Circle circle = new Circle();
//        circle.setFill(Color.BLACK);
//        circle.setStroke(Color.BLACK);
//        circle.setCenterX(CENTER_X);
//        circle.setCenterY(CENTER_Y);
//        circle.setRadius(RADIUS);
//         
//        Pane pane = new Pane(square1,square2,square3,circle,line1,line2,line3,line4);
//        
        
        //task 2
        Rectangle sky = new Rectangle(0,0,520,420);
        sky.setFill(Color.LIGHTBLUE);
        
       
        Rectangle grass = new Rectangle();
        grass.setFill(Color.GREEN);
        grass.setWidth(520);
        grass.setHeight(100);
        grass.setLayoutX(0);
        grass.setLayoutY(420);
        
        Line grassline = new Line(0,420,520,420);
        grassline.setStroke(Color.LIGHTGREEN);
        grassline.setStrokeWidth(3.0);
        
        
        Rectangle base = new Rectangle();
        base.setFill(Color.BEIGE);
        base.setWidth(250);
        base.setHeight(15);
        base.setLayoutX(140);
        base.setLayoutY(420);
        
        Rectangle house = new Rectangle();
        house.setFill(Color.LIGHTGRAY);
        house.setStroke(Color.BLACK);
        house.setWidth(250);
        house.setHeight(250);
        house.setLayoutX(140);
        house.setLayoutY(170);
        
        Rectangle door = new Rectangle();
        door.setStroke(Color.BLACK);
        door.setFill(Color.BROWN);
        door.setWidth(50);
        door.setHeight(100);
        door.setLayoutX(265);
        door.setLayoutY(320);
        
        Circle doorknob = new Circle();
        doorknob.setFill(Color.YELLOW);
        doorknob.setRadius(5);
        doorknob.setCenterX(305);
        doorknob.setCenterY(370);
        
        
        Rectangle window1 = new Rectangle();
        window1.setStroke(Color.BLACK);
        window1.setFill(Color.AQUA);
        window1.setWidth(50);
        window1.setHeight(50);
        window1.setLayoutX(160);
        window1.setLayoutY(250);
        
        Line line1 = new Line(185,250,185,300);
        Line line2 = new Line(160,275,210,275);
        
        Rectangle window2 = new Rectangle();
        window2.setStroke(Color.BLACK);
        window2.setFill(Color.AQUA);
        window2.setWidth(50);
        window2.setHeight(50);
        window2.setLayoutX(320);
        window2.setLayoutY(250);
        
        Line line3 = new Line(345,250,345,300);
        Line line4 = new Line(320,275,370,275);
        
        Polygon triangle = new Polygon(260,50,390,170,140,170,260,50);
        triangle.setFill(Color.RED);
        triangle.setStroke(Color.BLACK);
        
        Rectangle chimeny = new Rectangle();
        chimeny.setStroke(Color.BLACK);
        chimeny.setFill(Color.GREY);
        chimeny.setWidth(30);
        chimeny.setHeight(75);
        chimeny.setLayoutX(185);
        chimeny.setLayoutY(75);
        
        Circle sun = new Circle();
        sun.setFill(Color.GOLD);
        sun.setStroke(Color.YELLOW);
        sun.setStrokeWidth(4.5);
        sun.setRadius(75);
        sun.setCenterX(500);
        sun.setCenterY(20);
        
        
        Pane pane = new Pane(sky,grass,grassline,base,house,door,doorknob,window1,window2,line1,line2,line3,line4,triangle,chimeny,sun);
        
        Scene scene = new Scene(pane,SCENE_WIDTH,SCENE_HEIGHT);
        stage.setTitle("House with Window Panes");
        stage.setScene(scene);
        stage.show();
    }
    
}
