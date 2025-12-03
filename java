import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class BorrowDeviceUI extends Application {

    int count = 0; 

    @Override
    public void start(Stage primaryStage) {

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(20));
        grid.setHgap(15);
        grid.setVgap(15);

        Label lblName = new Label("اسم الجهاز:");
        Label lblState = new Label("حالة الجهاز:");
        Label lblDuration = new Label("مدة الاستعارة:");
        Label lblCount = new Label("عدد الاستعارات: 0"); 

        TextField txtName = new TextField();
        TextField txtState = new TextField();
        TextField txtDuration = new TextField();

        Button btnConfirm = new Button("تأكيد");
        Button btnCancel = new Button("إلغاء");
        Button btnAdd = new Button("إضافة استعارة");
        Button btnDelete = new Button("حذف الاستعارة");

        btnConfirm.setPrefWidth(100);
        btnCancel.setPrefWidth(100);
        btnAdd.setPrefWidth(150);
        btnDelete.setPrefWidth(150);

        HBox hButtons1 = new HBox(15, btnConfirm, btnCancel);
        hButtons1.setAlignment(Pos.CENTER);

        HBox hButtons2 = new HBox(15, btnAdd, btnDelete);
        hButtons2.setAlignment(Pos.CENTER);

        grid.add(lblName,     0, 0);
        grid.add(txtName,     1, 0);

        grid.add(lblState,    0, 1);
        grid.add(txtState,    1, 1);

        grid.add(lblDuration, 0, 2);
        grid.add(txtDuration, 1, 2);

        grid.add(lblCount,    0, 3); 

        grid.add(hButtons1,   0, 4, 2, 1);
        grid.add(hButtons2,   0, 5, 2, 1);

        btnAdd.setOnAction(e -> {
            count++;
            lblCount.setText("عدد الاستعارات: " + count);
            System.out.println("تمت إضافة استعارة. العدد = " + count);
        });

        btnDelete.setOnAction(e -> {
            if (count > 0) {
                count--;
            }
            lblCount.setText("عدد الاستعارات: " + count);
            System.out.println("تم حذف استعارة. العدد = " + count);
        });

        btnConfirm.setOnAction(e -> {
            System.out.println("تم التأكيد");
        });

        btnCancel.setOnAction(e -> {
            txtName.clear();
            txtState.clear();
            txtDuration.clear();
        });

        Scene scene = new Scene(grid, 450, 400);
        primaryStage.setScene(scene);
        primaryStage.setTitle("واجهة استعارة جهاز");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
