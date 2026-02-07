package com.example.flowershopapp;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.Optional;
import java.util.ResourceBundle;

public class cardProductController implements Initializable {

    @FXML
    private AnchorPane card_form;

    @FXML
    private ImageView prod_image;

    @FXML
    private Label prod_name;

    @FXML
    private Label prod_price;

    @FXML
    private Spinner<Integer> prod_spinner;

    private FlowersData flowerD;
    private Image image;
    private SpinnerValueFactory<Integer>spin;
    private Connection connect;
    private PreparedStatement prepared;
    private ResultSet result;
    private Alert alert;
    private int prodID;
    private String pro_image;

    public void setData(FlowersData flowerD) {
        this.flowerD = flowerD;

        pro_image=flowerD.getImage();
        prodID=flowerD.getFlowerID();
        prod_name.setText(flowerD.getName());
        prod_price.setText("$"+String.valueOf(flowerD.getPrice()));
        String path = "file:" + flowerD.getImage();
        try {
            image = new Image(path, 209, 118, false, true);
            prod_image.setImage(image);
        } catch (Exception e) {
            e.printStackTrace();
            // Display error message if the image cannot be loaded
            showErrorAlert("Cannot load image from path: " + path);
        }
        pr=flowerD.getPrice();

    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error Message");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private double pr;
    private double total;
    private int qty;

    public void setQuantity(){
        spin  = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0);
        prod_spinner.setValueFactory(spin);

    }
    public void addbtn() {

        DashboardController mForm=new DashboardController();
        mForm.CustomerID();
        qty = prod_spinner.getValue();
        String check ="";
        String checkAvailable="SELECT status FROM flowersdata WHERE flowerID= '"+prodID+"'";
        connect=Database.connectDB();
       try{
           int checkQ=0;
           String checkQuantity="SELECT quantity FROM flowersdata WHERE flowerID='"+prodID+"' ";
           prepared=connect.prepareStatement(checkQuantity);
           result=prepared.executeQuery();
           if (result.next()) {
               checkQ = result.getInt("Quantity");
           }

           if(checkQ==0){

               String updateQ="UPDATE flowersdata SET name='"+prod_name.getText()+"', quantity= 0,price="+pr+", status='Unvailable', image='"+pro_image+"' WHERE flowerID='"+prodID+"'";
               prepared=connect.prepareStatement(updateQ);
               prepared.executeUpdate();

           }

           prepared=connect.prepareStatement(checkAvailable);
           result=prepared.executeQuery();
           if(result.next()){
               check =result.getString("status");
           }
           if(!check.equals("Available")|| qty==0){
               alert=new Alert(Alert.AlertType.ERROR);
               alert.setTitle("Error Message");
               alert.setHeaderText(null);
               alert.setContentText("Something wrong");
               alert.showAndWait();

           }else{


               if (checkQ < qty) {
                   alert = new Alert(Alert.AlertType.ERROR);
                   alert.setTitle("Error Message");
                   alert.setHeaderText(null);
                   alert.setContentText("Out of quuantity");
                   alert.showAndWait();

               }else{
                   pro_image=pro_image.replace("\\","\\\\");

                   String insertData = "INSERT INTO customers " +
                           "(customerID, flowerID, name, quantity, price, date,image)"
                           +"VALUES(?,?,?,?,?,?,?)";
                   prepared = connect.prepareStatement(insertData);
                   prepared.setString(1, String.valueOf(getData.customerID));
                   prepared.setString(2, String.valueOf(prodID));
                   prepared.setString(3, prod_name.getText());
                   prepared.setString(4, String.valueOf(qty));
                   total = (qty * pr);
                   prepared.setString(5, String.valueOf(total));
                   Date date=new Date();
                   java.sql.Date sqlDate = new java.sql.Date(date.getTime());
                   prepared.setString(6,String.valueOf(sqlDate));
                   prepared.setString(7, pro_image);
                   prepared.executeUpdate();


                   int upQ=checkQ- qty;




                   String updatedQ="UPDATE flowersdata SET name='"+prod_name.getText()+"', quantity= "+upQ+",price="+pr+", status='"+check+"', image='"+pro_image+"' WHERE flowerID='"+prodID+"'";
                    prepared=connect.prepareStatement(updatedQ);
                    prepared.executeUpdate();

                   alert = new Alert(Alert.AlertType.INFORMATION);
                   alert.setTitle("Information Message");
                   alert.setHeaderText(null);
                   alert.setContentText("Successful!");
                   alert.showAndWait();
                   mForm.menuGetTotal();


               }

           }

       }catch(Exception e){e.printStackTrace();}
    }



        @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
            setQuantity();
    }
}