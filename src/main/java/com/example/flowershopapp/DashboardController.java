package com.example.flowershopapp;


import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


import java.io.*;
import java.net.URL;
import java.sql.*;
import java.util.*;
import java.util.Date;
import java.awt.Desktop;



public class DashboardController implements Initializable {
    @FXML
    private AnchorPane main_form;
    @FXML
    private Button mininize;
    @FXML
    private Button close;
    @FXML
    private Button logout;
    @FXML
    private Button AF_addbtn;

    @FXML
    private Button AF_clearBtn;

    @FXML
    private TableColumn<FlowersData, String> AF_col_flowerid;

    @FXML
    private TableColumn<FlowersData, String> AF_col_flowername;

    @FXML
    private TableColumn<FlowersData, String> AF_col_price;

    @FXML
    private TableColumn<FlowersData, String> AF_col_status;
    @FXML
    private TableColumn<FlowersData, String> AF_col_date;

    @FXML
    private Button AF_deleteBtn;

    @FXML
    private TextField AF_flowerid;

    @FXML
    private TextField AF_flowername;

    @FXML
    private ImageView AF_image;

    @FXML
    private Button AF_import;

    @FXML
    private AnchorPane AF_main;

    @FXML
    private TextField AF_price;

    @FXML
    private TextField AF_search;

    @FXML
    private ComboBox<?> AF_status;

    @FXML
    private TableView<FlowersData> AF_tableview;
    @FXML
    private TableColumn<FlowersData, String> AF_col_quantity;

    @FXML
    private TextField AF_quantity;


    @FXML
    private Button AF_updateBtn;
    @FXML
    private Button sell_btn;

    @FXML
    private Button Employees_btn;

    @FXML
    private Button Income_btn;
    @FXML
    private Button AF_btn;
    @FXML
    private AnchorPane AF_form;

    @FXML
    private AnchorPane Employees_form;

    @FXML
    private AnchorPane Income_form;


    @FXML
    private AnchorPane customer_form;
    @FXML
    private Button customer_btn;

    @FXML
    private TableColumn<Employeesdata, String> E_col_dateofbirth;

    @FXML
    private TableColumn<Employeesdata, String> E_col_email;

    @FXML
    private TableColumn<Employeesdata, String> E_col_gender;

    @FXML
    private TableColumn<Employeesdata, String> E_col_identification;

    @FXML
    private TableColumn<Employeesdata, String> E_col_name;

    @FXML
    private TableColumn<Employeesdata, String> E_col_phonenumber;
    @FXML
    private TableView<Employeesdata> E_tableview;

    @FXML
    private TextField E_Identification;
    @FXML
    private DatePicker E_dateofbirth;

    @FXML
    private TextField E_email;

    @FXML
    private ComboBox<?> E_gender;

    @FXML
    private TextField E_name;

    @FXML
    private TextField E_phone;


    @FXML
    private TextField menu_amount;

    @FXML
    private Label menu_balance;

    @FXML
    private TableColumn<FlowersData, String> menu_col_name;

    @FXML
    private TableColumn<FlowersData, String> menu_col_price;

    @FXML
    private TableColumn<FlowersData, String> menu_col_quantity;


    @FXML
    private TableColumn<CustomerData, String> C_col_ID;

    @FXML
    private TableColumn<CustomerData, String >C_col_customerID;

    @FXML
    private TableColumn<CustomerData, String> C_col_date;

    @FXML
    private TableColumn<CustomerData, String> C_col_flowerID;

    @FXML
    private TableColumn<CustomerData, String> C_col_flowername;

    @FXML
    private TableColumn<CustomerData, String> C_col_price;

    @FXML
    private TableColumn<CustomerData, String> C_col_quantity;



    @FXML
    private TableView<CustomerData> C_tableview;
    @FXML
    private AnchorPane menu_form;

    @FXML
    private GridPane menu_grid;

    @FXML
    private ScrollPane menu_scroll;

    @FXML
    private TableView<FlowersData> menu_tableview;

    @FXML
    private Label menu_total;
    @FXML
    private TextField E_search;
    @FXML
    private Label home_available;

    @FXML
    private Label home_totalcustomers;

    @FXML
    private Label home_totalincome;


    @FXML
    private AreaChart<?, ?> home_chart;

    @FXML
    private BarChart<?, ?> home_chartcustomer;
    @FXML
    private ImageView home_img;
    @FXML
    private AnchorPane Home_form;

    @FXML
    private Button home_btn;



    private Connection connect;
    private PreparedStatement prepared;
    private Statement statement;
    private ResultSet result;
    private ObservableList<FlowersData> availableFlowersList;
    private Image image;
    private double totalP = 0;
    private double totalDisplay;
    private double amount;

    private SpinnerValueFactory<Integer> spinner;
    private int qty;
    private ObservableList<Employeesdata> employeesFlowersList;
    private int customerID;
    private Alert alert;



    public void homeFlowersInsertImage() {
        // Đường dẫn đến tệp ảnh mặc định
        String imagePath = "src/main/resources/com/example/flowershopapp/Fresh flower shop DL.png";

        // Tạo đối tượng Image từ ảnh mặc định
        File defaultFile = new File(imagePath);
        if (defaultFile.exists()) {
            // Lấy đường dẫn URI của tệp ảnh
            Image image = new Image(defaultFile.toURI().toString(), 926, 754, false, true);

            // Gắn hình ảnh vào ImageView
            home_img.setImage(image);

            // Lưu đường dẫn của hình ảnh vào biến getData.path
            getData.path = imagePath;

            // In ra đường dẫn của hình ảnh đã chọn
            System.out.println("Image path: " + imagePath);
        } else {
            System.out.println("Default image not found at " + imagePath);
        }
    }


    public void availableFlowersSelect() {

        FlowersData flower = AF_tableview.getSelectionModel().getSelectedItem();
        int num = AF_tableview.getSelectionModel().getSelectedIndex();

        if ((num - 1) < -1) {
            return;
        }

        AF_flowerid.setText(String.valueOf(flower.getFlowerID()));
        AF_flowername.setText(flower.getName());
        AF_price.setText(String.valueOf(flower.getPrice()));

        getData.path = flower.getImage();

        String uri = "file:" + flower.getImage();

        image = new Image(uri, 130, 130, false, true);
        AF_image.setImage(image);

    }

    public void availableFlowersAdd() {

        String sql = "INSERT INTO flowershop.flowersdata (flowerID, name, status, price, image,quantity) "
                + "VALUES(?,?,?,?,?,?)";

        connect = Database.connectDB();

        try {
            Alert alert;

            if (AF_flowerid.getText().isEmpty()
                    || AF_flowername.getText().isEmpty()
                    || AF_status.getSelectionModel().getSelectedItem() == null
                    || AF_price.getText().isEmpty()
                    || AF_quantity.getText().isEmpty()
                    || getData.path == null || getData.path == "") {
            } else {

                String checkData = "SELECT flowerID FROM flowersdata WHERE flowerID = '"
                        + AF_flowerid.getText() + "'";

                statement = connect.createStatement();
                result = statement.executeQuery(checkData);

                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields");
                alert.showAndWait();


                if (result.next()) {
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Flower ID: " + AF_flowerid.getText() + " was already exist!");
                    alert.showAndWait();
                } else {
                    prepared = connect.prepareStatement(sql);
                    prepared.setString(1, AF_flowerid.getText());
                    prepared.setString(2, AF_flowername.getText());
                    prepared.setString(3, (String) AF_status.getSelectionModel().getSelectedItem());
                    prepared.setString(4, AF_price.getText());

                    String uri = getData.path;
                    uri = uri.replace("\\", "\\\\");
                    prepared.setString(5, uri);

                    prepared.setString(6, AF_quantity.getText());

                    prepared.executeUpdate();

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfully Added!");
                    alert.showAndWait();


                    availableFlowersShowListData();


                    availableFlowersClear();
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    String listStatus[] = {"Available", "Not Available"};

    public void availableFlowersStatus() {

        List<String> listS = new ArrayList<>();

        for (String data : listStatus) {
            listS.add(data);
        }

        ObservableList listData = FXCollections.observableArrayList(listS);
        AF_status.setItems(listData);

    }

    public void availableFlowersClear() {

        AF_flowerid.setText("");
        AF_flowername.setText("");
        AF_status.getSelectionModel().clearSelection();
        AF_price.setText("");
        AF_quantity.setText("");
        getData.path = "";

        AF_image.setImage(null);

    }

    public void availableFlowersUpdate() {

        String uri = getData.path;
        if (!(uri == null || uri == "")) {
            uri = uri.replace("\\", "\\\\");
        }

        String sql = "UPDATE flowersdata SET name = '"
                + AF_flowername.getText() + "', status = '"
                + AF_status.getSelectionModel().getSelectedItem() + "', price = '"
                + AF_price.getText() + "', image = '"
                + uri + "',Quantity = '" + AF_quantity.getText() + "' WHERE flowerID = '" + AF_flowerid.getText() + "'";

        connect = Database.connectDB();

        try {
            Alert alert;

            if (AF_flowerid.getText().isEmpty()
                    || AF_flowername.getText().isEmpty()
                    || AF_status.getSelectionModel().getSelectedItem() == null
                    || AF_price.getText().isEmpty()
                    || AF_quantity.getText().isEmpty()
                    || uri == null || uri == "" || getData.path == null || getData.path == "") {

                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields");
                alert.showAndWait();

            } else {
                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to UPDATE Flower ID: " + AF_flowerid.getText() + "?");
                Optional<ButtonType> option = alert.showAndWait();

                if (option.get().equals(ButtonType.OK)) {
                    statement = connect.createStatement();
                    statement.executeUpdate(sql);

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfully Updated!");
                    alert.showAndWait();


                    availableFlowersShowListData();
                    availableFlowersClear();
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void availableFlowersInsertImage() {

        FileChooser open = new FileChooser();
        open.setTitle("Open Image File");
        open.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image File", "*jpg", "*jpeg", "*png"));

        File file = open.showOpenDialog(main_form.getScene().getWindow());

        if (file != null) {

            getData.path = file.getAbsolutePath();

            image = new Image(file.toURI().toString(), 130, 130, false, true);
            AF_image.setImage(image);

        }

    }

    public void availableFlowersDelete() {

        String sql = "DELETE FROM flowersdata WHERE flowerID = '"
                + AF_flowerid.getText() + "'";

        connect = Database.connectDB();

        try {
            Alert alert;

            if (AF_flowerid.getText().isEmpty()
                    || AF_flowername.getText().isEmpty()
                    || AF_status.getSelectionModel().getSelectedItem() == null
                    || AF_price.getText().isEmpty()
                    || AF_quantity.getText().isEmpty()
                    || getData.path == null || getData.path == "") {

                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields");
                alert.showAndWait();

            } else {
                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to DELETE Flower ID: " + AF_flowerid.getText() + "?");
                Optional<ButtonType> option = alert.showAndWait();

                if (option.get().equals(ButtonType.OK)) {
                    statement = connect.createStatement();
                    statement.executeUpdate(sql);

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfully Deleted!");
                    alert.showAndWait();


                    availableFlowersShowListData();
                    availableFlowersClear();
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void availableFlowersSearch() {
        String keyword = AF_search.getText().toLowerCase();

        if (!keyword.isEmpty()) {
            FilteredList<FlowersData> filteredList = availableFlowersList.filtered(flower ->
                    String.valueOf(flower.getFlowerID()).contains(keyword) ||
                            flower.getName().toLowerCase().contains(keyword) ||
                            flower.getStatus().toLowerCase().contains(keyword) ||
                            String.valueOf(flower.getPrice()).contains(keyword) ||
                            String.valueOf(flower.getQuantity()).contains(keyword));

            AF_tableview.setItems(filteredList);
        } else {
            // Nếu ô tìm kiếm trống, hiển thị toàn bộ danh sách
            AF_tableview.setItems(availableFlowersList);
        }

        // Lưu từ khóa tìm kiếm vào file text
        saveSearchKeyword(keyword);
    }

    public void availableFlowersShowListData() {
        availableFlowersList = availableFlowersListData();

        AF_col_flowerid.setCellValueFactory(new PropertyValueFactory<>("flowerID"));
        AF_col_flowername.setCellValueFactory(new PropertyValueFactory<>("name"));
        AF_col_status.setCellValueFactory(new PropertyValueFactory<>("status"));
        AF_col_price.setCellValueFactory(new PropertyValueFactory<>("price"));
        AF_col_quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        AF_tableview.setItems(availableFlowersList);


    }

    public ObservableList<FlowersData> availableFlowersListData() {
        ObservableList<FlowersData> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM flowershop.flowersdata";

        connect = Database.connectDB();
        try {
            prepared = connect.prepareStatement(sql);
            result = prepared.executeQuery();
            FlowersData flowersD;

            while (result.next()) {
                flowersD = new FlowersData(result.getInt("id"),
                        result.getInt("flowerID")
                        , result.getString("name")
                        , result.getString("status")
                        , result.getDouble("price")
                        , result.getString("image")
                        , result.getInt("quantity"));

                listData.add(flowersD);
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return listData;
    }

    private void saveSearchKeyword(String keyword) {
        try (FileWriter fileWriter = new FileWriter("search_history.txt", true);
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
             PrintWriter printWriter = new PrintWriter(bufferedWriter)) {

            printWriter.println(keyword);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public ObservableList<Employeesdata> employeesListData() {
        ObservableList<Employeesdata> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM flowershop.employeesdata";

        connect = Database.connectDB();
        try {
            prepared = connect.prepareStatement(sql);
            result = prepared.executeQuery();
            Employeesdata employeeD;

            while (result.next()) {
                employeeD = new Employeesdata(result.getString("Identification")
                        , result.getString("name")
                        , result.getDate("date_of_birth")
                        , result.getString("gender")
                        , result.getString("phoneNumber")
                        , result.getString("email_address"));

                listData.add(employeeD);
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return listData;
    }

    public void employeesShowListData() {
        employeesFlowersList = employeesListData();

        E_col_identification.setCellValueFactory(new PropertyValueFactory<>("Identification"));
        E_col_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        E_col_gender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        E_col_phonenumber.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        E_col_email.setCellValueFactory(new PropertyValueFactory<>("email"));
        E_col_dateofbirth.setCellValueFactory(new PropertyValueFactory<>("date_of_birth"));

        E_tableview.setItems(employeesFlowersList);

    }

    public void employeeSelect() {
        Employeesdata employeeD = E_tableview.getSelectionModel().getSelectedItem();
        int num = E_tableview.getSelectionModel().getSelectedIndex();

        if ((num - 1) < -1) {
            return;
        }

        E_Identification.setText(String.valueOf(employeeD.getIdentification()));
        E_name.setText(employeeD.getName());
        E_phone.setText(String.valueOf(employeeD.getPhoneNumber()));
        E_email.setText(String.valueOf(employeeD.getEmail()));
        E_dateofbirth.setValue(employeeD.getDate_of_birth().toLocalDate());
    }

    private String[] listgender = {"Male", "Female"};

    public void employeesGender() {
        List<String> listS = new ArrayList<>();
        for (String data : listgender) {
            listS.add(data);
        }
        ObservableList listD = FXCollections.observableArrayList(listS);
        E_gender.setItems(listD);
    }

    public void employeesAdd() {
        String sql = "INSERT INTO flowershop.employeesdata (Identification, name, date_of_birth, gender, phoneNumber, email_address) VALUES(?,?,?,?,?,?)";
        Connection connect = Database.connectDB();

        try {
            Alert alert;

            // Kiểm tra các trường trống
            if (E_Identification.getText().isEmpty() ||
                    E_name.getText().isEmpty() ||
                    E_gender.getSelectionModel().getSelectedItem() == null ||
                    E_phone.getText().isEmpty() ||
                    E_email.getText().isEmpty()) {

                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields");
                alert.showAndWait();
                return;
            }

            // Kiểm tra mã nhận dạng trùng lặp
            String checkData = "SELECT Identification FROM employeesdata WHERE Identification = ?";
            try (PreparedStatement checkStatement = connect.prepareStatement(checkData)) {
                checkStatement.setString(1, E_Identification.getText());
                ResultSet result = checkStatement.executeQuery();
                if (result.next()) {
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Identification: " + E_Identification.getText() + " already exists!");
                    alert.showAndWait();
                    return;
                }
            }

            // Thêm dữ liệu nhân viên mới
            try (PreparedStatement prepared = connect.prepareStatement(sql)) {
                prepared.setString(1, E_Identification.getText());
                prepared.setString(2, E_name.getText());
                prepared.setString(4, (String) E_gender.getSelectionModel().getSelectedItem());
                prepared.setString(5, E_phone.getText());
                prepared.setString(6, E_email.getText());

                // Giả định E_dateofbirth là một DatePicker
                java.sql.Date sqlDate = java.sql.Date.valueOf(E_dateofbirth.getValue());
                prepared.setDate(3, sqlDate);

                prepared.executeUpdate();
            }

            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Information Message");
            alert.setHeaderText(null);
            alert.setContentText("Successfully Added!");
            alert.showAndWait();

            employeesShowListData();
            employeesClear();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (connect != null && !connect.isClosed()) {
                    connect.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void employeesClear() {
        E_Identification.setText("");
        E_name.setText("");
        E_gender.getSelectionModel().clearSelection();
        E_phone.setText("");
        E_email.setText("");
        E_dateofbirth.setValue(null);
    }

    public void employeesDelete() {

        String sql = "DELETE FROM employeesdata WHERE Identification = '"
                + E_Identification.getText() + "'";

        connect = Database.connectDB();

        try {
            Alert alert;

            if (E_Identification.getText().isEmpty() ||
                    E_name.getText().isEmpty() ||
                    E_gender.getSelectionModel().getSelectedItem() == null ||
                    E_phone.getText().isEmpty() ||
                    E_email.getText().isEmpty()) {

                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields");
                alert.showAndWait();

            } else {
                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to DELETE Identification: " + AF_flowerid.getText() + "?");
                Optional<ButtonType> option = alert.showAndWait();

                if (option.get().equals(ButtonType.OK)) {
                    statement = connect.createStatement();
                    statement.executeUpdate(sql);

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfully Deleted!");
                    alert.showAndWait();


                    employeesShowListData();
                    employeesClear();
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void employeesUpdate() {

        String uri = getData.path;
        if (!(uri == null || uri == "")) {
            uri = uri.replace("\\", "\\\\");
        }

        String sql = "UPDATE employeesdata SET name = '"
                + E_name.getText() + "', gender = '"
                + E_gender.getSelectionModel().getSelectedItem() + "', phoneNumber = '"
                + E_phone.getText() + "',date_of_birth = '"
                + E_dateofbirth.getValue() + "',email_address'"
                + E_email.getText() + "' WHERE Identification = '" + E_Identification.getText() + "'";

        connect = Database.connectDB();

        try {
            Alert alert;

            if (E_Identification.getText().isEmpty()
                    || E_name.getText().isEmpty()
                    || E_gender.getSelectionModel().getSelectedItem() == null
                    || E_phone.getText().isEmpty()
                    || E_email.getText().isEmpty()
                    || E_dateofbirth.getValue() == null) {


                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields");
                alert.showAndWait();

            } else {
                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to UPDATE dentification: " + E_Identification.getText() + "?");
                Optional<ButtonType> option = alert.showAndWait();

                if (option.get().equals(ButtonType.OK)) {
                    statement = connect.createStatement();
                    statement.executeUpdate(sql);

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfully Updated!");
                    alert.showAndWait();


                    employeesShowListData();
                    employeesClear();
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void employeesSearch() {
        String keyword = E_search.getText().toLowerCase();

        if (!keyword.isEmpty()) {
            FilteredList<Employeesdata> filteredList = employeesFlowersList.filtered(employees ->
                    String.valueOf(employees.getIdentification()).contains(keyword) ||
                            employees.getName().toLowerCase().contains(keyword) ||
                            employees.getGender().toLowerCase().contains(keyword) ||
                            employees.getPhoneNumber().toLowerCase().contains(keyword) ||
                            String.valueOf(employees.getEmail()).contains(keyword));

            E_tableview.setItems(filteredList);
        } else {
            E_tableview.setItems(employeesFlowersList);
        }
        saveSearchKeyword(keyword);
    }










    private ObservableList<FlowersData>cardListData=FXCollections.observableArrayList();

    public ObservableList<FlowersData>menuGetData(){

        String sql = "SELECT * FROM flowersdata";
        ObservableList<FlowersData>LisData = FXCollections.observableArrayList();

        connect = Database.connectDB();
        try {
            prepared = connect.prepareStatement(sql);
            result = prepared.executeQuery();
            FlowersData flowersD;

            while (result.next()) {
                flowersD = new FlowersData(result.getInt("id"),
                        result.getInt("flowerID")
                        , result.getString("name")
                        , result.getDouble("price")
                        ,result.getString("image")
                        ,result.getInt("quantity"));

                LisData.add(flowersD);
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return LisData;
    }
    public void menuDisplayCard(){
        cardListData.clear();
        cardListData.addAll(menuGetData());

        int row=0;
        int column=0;
        menu_grid.getChildren().clear();
        menu_grid.getRowConstraints().clear();
        menu_grid.getColumnConstraints().clear();
        for(int q=0;q<cardListData.size();q++){
            try{
                FXMLLoader load = new FXMLLoader();
                load.setLocation(getClass().getResource("cardProduct.fxml"));
                AnchorPane pane = load.load();
                cardProductController cardC = load.getController();
                cardC.setData(cardListData.get(q));

                if(column == 3){
                    column =0;
                    row +=1;
                }

                menu_grid.add(pane, column++, row);
                GridPane.setMargin(pane, new Insets(10));
            }catch(Exception e){
                e.printStackTrace();
            }


        }

    }
    public void CustomerID() {

        String sql = "SELECT MAX(customerID) FROM customers";

        connect = Database.connectDB();

        try {
            prepared = connect.prepareStatement(sql);
            result = prepared.executeQuery();

            if (result.next()) {
                customerID = result.getInt("MAX(customerID)");
            }

            int countData = 0;

            String checkInfo = "SELECT MAX(customerID) FROM customer_info";

            prepared = connect.prepareStatement(checkInfo);
            result = prepared.executeQuery();

            if (result.next()) {
                countData = result.getInt("MAX(customerID)");
            }

            if (customerID == 0) {
                customerID += 1;
            } else if (customerID == countData) {
                customerID += 1;
            }
            getData.customerID = customerID;

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public ObservableList<FlowersData> menuGetOrder(){
        CustomerID();
        ObservableList<FlowersData>listData=FXCollections.observableArrayList();
        String sql = "SELECT * FROM customers WHERE customerID ='"+customerID+"'";

        connect = Database.connectDB();

        try {
                prepared= connect.prepareStatement(sql);
                result=prepared.executeQuery();
                FlowersData flower;

            while (result.next()) {
                flower = new FlowersData(result.getInt("id"),
                        result.getInt("flowerID"),
                        result.getString("name"),
                        result.getDouble("price"),
                        result.getString("image"),
                        result.getInt("quantity"));
                listData.add(flower);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listData;


    }
    private ObservableList<FlowersData>menuOrderListData;
    public void menuShowOrderData(){
        menuOrderListData= menuGetOrder();
        menu_col_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        menu_col_quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        menu_col_price.setCellValueFactory(new PropertyValueFactory<>("price"));

        menu_tableview.setItems(menuOrderListData);

    }
    private double totalS;
    public void menuGetTotal(){
        CustomerID();
        String total = "SELECT SUM(price) FROM flowershop.customers WHERE customerID = '" + customerID+"'";

        connect = Database.connectDB();

        try{
            prepared = connect.prepareStatement(total);
            result = prepared.executeQuery();

            if(result.next()){
                totalS = result.getDouble("SUM(price)");
            }
        }catch(Exception e){e.printStackTrace();}

    }
    public void menuDisplayTotal(){
        menuGetTotal();
        menu_total.setText("$"+totalS);
    }

    private double balance;
    public void menuAmount(){
        menuGetTotal();

        if(menu_amount.getText().isEmpty()|| totalS ==0){
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Invalid!");
            alert.showAndWait();
        }else{
            amount =Double.parseDouble(menu_amount.getText());
            balance =0;
            if(amount<totalS){
                menu_amount.setText("");
            }else{
                balance= (amount-totalS);

            }

        }
        menu_balance.setText("$"+balance);
    }
    public void menuPayBtn(){
        menuGetOrder();

        if(totalS==0){
            alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Masage");
            alert.setHeaderText(null);
            alert.setContentText("Please choose your order first!");
            alert.showAndWait();

        }else{


            String insertPay="INSERT INTO customer_info(customerID,total,date) "+"VALUES(?,?,?)";
            connect=Database.connectDB();
            try{

                if(amount==0){
                    alert=new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Masage");
                    alert.setHeaderText(null);
                    alert.setContentText("Something wrong.");
                    alert.showAndWait();
                }else{
                    alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Confimation Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Are you sure?");
                    Optional<ButtonType>option=alert.showAndWait();

                    if(option.get().equals(ButtonType.OK)){

                        prepared=connect.prepareStatement(insertPay);
                        prepared.setString(1,String.valueOf(customerID));
                        prepared.setString(2,String.valueOf(totalS));
                        Date date = new Date();
                        java.sql.Date sqlDate=new java.sql.Date(date.getTime());
                        prepared.setString(3, String.valueOf(sqlDate));
                        prepared.executeUpdate();

                        alert=new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Information Masage");
                        alert.setHeaderText(null);
                        alert.setContentText("Successful.");
                        alert.showAndWait();

                        menuShowOrderData();
                        menuRestart();
                    }else{
                        alert=new Alert(Alert.AlertType.WARNING);
                        alert.setTitle("Information Masage");
                        alert.setHeaderText(null);
                        alert.setContentText("Cancelled.");
                        alert.showAndWait();
                    }
                }



            }catch(Exception e){e.printStackTrace();}
        }
    }
    public void menuRestart(){
        totalS=0;
        balance=0;
        amount=0;
        menu_total.setText("$0.0");
        menu_amount.setText("");
        menu_balance.setText("$0.0");





    }


    private  int getid;
    public void menuSelectOrder(){
       FlowersData flower=menu_tableview.getSelectionModel().getSelectedItem();
      int num= menu_tableview.getSelectionModel().getSelectedIndex();

      if((num-1)<-1) return;
      getid=flower.getId();
    }
    public void menuRemoveBtn(){

        if(getid==0){
            alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Masage");
            alert.setHeaderText(null);
            alert.setContentText("Please select the order you want to remove.");
            alert.showAndWait();

        }else{
            String deleteData ="DELETE FROM customers WHERE ID="+ getid;
            connect=Database.connectDB();
            try{
                alert=new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Masage");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure?");
                Optional<ButtonType>option=alert.showAndWait();

                if(option.get().equals(ButtonType.OK)){
                    prepared=connect.prepareStatement(deleteData);
                    prepared.executeUpdate();
                }
                menuShowOrderData();


            }catch(Exception e){e.printStackTrace();}
        }

    }


    public void homeDisplayAP(){
        String sql = "SELECT COUNT(id) From flowersdata";
        connect = Database.connectDB();
        int countAP = 0;
        try{
            prepared= connect.prepareStatement(sql);
            result = prepared.executeQuery();

            while (result.next()){
                countAP = result.getInt("COUNT(id)");
            }

            home_available.setText(String.valueOf(countAP));

        }catch(Exception e){e.printStackTrace();}
    }

    public void homeDisplayTI(){
        String sql = "SELECT SUM(total) FROM customer_info";

        connect = Database.connectDB();
        double sumTI = 0;
        try{
            prepared = connect.prepareStatement(sql);
            result = prepared.executeQuery();

            while (result.next()){
                sumTI = result.getDouble("SUM(total)");
            }
            home_totalincome.setText("$" + String.valueOf(sumTI));

        }catch(Exception e){e.printStackTrace();}
    }
    public void homeDisplayTC(){
        String sql = "SELECT COUNT(customerID) FROM customer_info";
        connect = Database.connectDB();
        int countTC =0;
        try{
            prepared = connect.prepareStatement(sql);
            result = prepared.executeQuery();

            while (result.next()){
                countTC = result.getInt("COUNT(customerID)");
            }

            home_totalcustomers.setText(String.valueOf(countTC));


        }catch(Exception e){e.printStackTrace();}
    }
    public void homeChart(){

        home_chart.getData().clear();

        String sql = "SELECT date, SUM(total) FROM customer_info GROUP BY date ORDER BY TIMESTAMP(date) ASC LIMIT 9";

        connect = Database.connectDB();

        try{
            XYChart.Series chart = new XYChart.Series();

            prepared = connect.prepareStatement(sql);
            result = prepared.executeQuery();

            while(result.next()){
                chart.getData().add(new XYChart.Data(result.getString(1), result.getInt(2)));
            }

            home_chart.getData().add(chart);

        }catch(Exception e){e.printStackTrace();}

    }
    public void CustomerChart(){

        home_chartcustomer.getData().clear();

        String sql = "SELECT date, COUNT(customerID) FROM customer_info GROUP BY date ORDER BY TIMESTAMP(date) ASC LIMIT 9";

        connect = Database.connectDB();

        try{
            XYChart.Series chart = new XYChart.Series();

            prepared = connect.prepareStatement(sql);
            result = prepared.executeQuery();

            while(result.next()){
                chart.getData().add(new XYChart.Data(result.getString(1), result.getInt(2)));
            }

            home_chartcustomer.getData().add(chart);

        }catch(Exception e){e.printStackTrace();}

    }

    @FXML
    private Button menu_receipt;
    @FXML
    private void generateReceipt() {
        try {
            // Kết nối với cơ sở dữ liệu
            Connection connect = Database.connectDB();
            Statement statement = connect.createStatement();

            // Truy vấn để lấy customerID mới nhất
            String latestCustomerIdQuery = "SELECT customerID FROM customers ORDER BY date DESC LIMIT 1";
            ResultSet latestCustomerResultSet = statement.executeQuery(latestCustomerIdQuery);

            String customerID = "";
            if (latestCustomerResultSet.next()) {
                customerID = latestCustomerResultSet.getString("customerID");
            } else {
                System.out.println("Không tìm thấy khách hàng.");
                return; // Thoát nếu không tìm thấy khách hàng
            }

            // Gọi phương thức generatePdf của class GeneratePdf_Modified với customerID mới nhất
            GeneratePdf_Modified pdfGenerator = new GeneratePdf_Modified();
            String pdfPath = "invoice.pdf";
            pdfGenerator.generatePdf(pdfPath, customerID);

            // Mở file PDF
            File pdfFile = new File(pdfPath);
            if (pdfFile.exists()) {
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().open(pdfFile);
                } else {
                    System.out.println("Desktop không được hỗ trợ, không thể mở hóa đơn tự động.");
                }
            } else {
                System.out.println("Hóa đơn không tồn tại.");
            }

            System.out.println("Hóa đơn đã được tạo tại: " + pdfPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }




    public ObservableList<CustomerData> customersDataList() {

        ObservableList<CustomerData> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM customers";
        connect = Database.connectDB();

        try {

            prepared = connect.prepareStatement(sql);
            result = prepared.executeQuery();
            CustomerData cData;

            while (result.next()) {
                cData = new CustomerData(result.getInt("ID"),
                        result.getInt("customerID"),
                        result.getInt("flowerID"),
                        result.getString("name"),
                        result.getInt("quantity"),
                        result.getDouble("price"),
                        result.getDate("date"));

                listData.add(cData);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return listData;
    }

    private ObservableList<CustomerData> customersListData;

    public void customersShowData() {
        customersListData = customersDataList();
        C_col_ID.setCellValueFactory(new  PropertyValueFactory<>("ID"));
        C_col_customerID.setCellValueFactory(new PropertyValueFactory<>("customerID"));
        C_col_flowerID.setCellValueFactory(new PropertyValueFactory<>("flowerID"));
        C_col_flowername.setCellValueFactory(new PropertyValueFactory<>("name"));
        C_col_quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        C_col_price.setCellValueFactory(new PropertyValueFactory<>("price"));
        C_col_date.setCellValueFactory(new PropertyValueFactory<>("date"));


        C_tableview.setItems(customersListData);
    }





















    public void switchForm(ActionEvent event) {
        if (event.getSource() == AF_btn) {
            AF_form.setVisible(true);
            Employees_form.setVisible(false);
            Income_form.setVisible(false);
            menu_form.setVisible(false);
            customer_form.setVisible(false);
            Home_form.setVisible(false);

            availableFlowersShowListData();
            availableFlowersStatus();


        } else if (event.getSource() == Employees_btn) {
            AF_form.setVisible(false);
            Employees_form.setVisible(true);
            Income_form.setVisible(false);
            menu_form.setVisible(false);
            customer_form.setVisible(false);
            Home_form.setVisible(false);
            employeesShowListData();
            employeesGender();


        } else if (event.getSource() == Income_btn) {
            AF_form.setVisible(false);
            Employees_form.setVisible(false);
            Income_form.setVisible(true);
            menu_form.setVisible(false);
            customer_form.setVisible(false);
            Home_form.setVisible(false);
            homeDisplayTC();
            homeDisplayTI();
            homeDisplayAP();
            homeChart();
            CustomerChart();
        }else if (event.getSource() == sell_btn) {
            AF_form.setVisible(false);
            Employees_form.setVisible(false);
            Income_form.setVisible(false);
            menu_form.setVisible(true);
            customer_form.setVisible(false);
            Home_form.setVisible(false);


            menuDisplayCard();
            menuGetOrder();
            menuDisplayTotal();
            menuShowOrderData();
        }else if (event.getSource() == customer_btn) {
            AF_form.setVisible(false);
            Employees_form.setVisible(false);
            Income_form.setVisible(false);
            menu_form.setVisible(false);
            customer_form.setVisible(true);
            Home_form.setVisible(false);

            customersShowData();

        }else if (event.getSource() == home_btn) {
            AF_form.setVisible(false);
            Employees_form.setVisible(false);
            Income_form.setVisible(false);
            menu_form.setVisible(false);
            customer_form.setVisible(false);
            Home_form.setVisible(true);
        }
    }

    public void close(){
        System.exit(0);
    }
    public void minimize(){
        Stage stage =(Stage)main_form.getScene().getWindow();
        stage.setIconified(true);

    }
    public void logout(){
        try{
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to logout?");

            Optional<ButtonType> option = alert.showAndWait();

            if(option.get().equals(ButtonType.OK)){
                logout.getScene().getWindow().hide();
                Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);

                stage.setScene(scene);
                stage.show();
            }


        }catch(Exception e){e.printStackTrace();}
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        availableFlowersShowListData();
        availableFlowersStatus();

        employeesShowListData();
        employeesGender();


        menuDisplayCard();
        menuGetOrder();
        menuDisplayTotal();
        menuShowOrderData();

        homeDisplayTC();
        homeDisplayTI();
        homeDisplayAP();
        homeChart();
        CustomerChart();

        customersShowData();

        homeFlowersInsertImage();

    }
}
