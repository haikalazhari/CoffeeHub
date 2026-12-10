package com.voidsyntax.coffeehub.util;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

/**
 * Modal dialog untuk menampilkan barcode QRIS resmi CoffeeHub.
 */
public class QrisDialog {

    private static final NumberFormat currencyFormat =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

    public static void tampilkan(Window owner, String orderCode, BigDecimal totalAmount) {
        Stage dialogStage = new Stage();
        dialogStage.initModality(Modality.APPLICATION_MODAL);
        if (owner != null) {
            dialogStage.initOwner(owner);
        }
        dialogStage.initStyle(StageStyle.TRANSPARENT);
        dialogStage.setResizable(false);

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(24));
        root.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 16;"
                + "-fx-border-color: #E0D4C5;"
                + "-fx-border-radius: 16;"
                + "-fx-border-width: 1.5;"
                + "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.25), 20, 0, 0, 8);"
        );

        // Header
        HBox headerBox = new HBox(10);
        headerBox.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(2);
        Label titleLabel = new Label("Pembayaran QRIS");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #493629;");
        Label subtitleLabel = new Label("Scan barcode untuk menyelesaikan pembayaran");
        subtitleLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #8B7562;");
        titleBox.getChildren().addAll(titleLabel, subtitleLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button closeTopBtn = new Button("✕");
        closeTopBtn.setStyle(
                "-fx-background-color: transparent;"
                + "-fx-text-fill: #8B7562;"
                + "-fx-font-size: 14px;"
                + "-fx-font-weight: bold;"
                + "-fx-cursor: hand;"
        );
        closeTopBtn.setOnAction(e -> dialogStage.close());

        headerBox.getChildren().addAll(titleBox, spacer, closeTopBtn);

        // Order Info Tag
        HBox infoBox = new HBox(12);
        infoBox.setAlignment(Pos.CENTER);
        infoBox.setPadding(new Insets(10, 16, 10, 16));
        infoBox.setStyle(
                "-fx-background-color: #FAF4ED;"
                + "-fx-background-radius: 10;"
                + "-fx-border-color: #E8D8C8;"
                + "-fx-border-radius: 10;"
        );

        Label codeLabel = new Label("Order: " + (orderCode != null ? orderCode : "-"));
        codeLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #56301F;");

        Region infoSpacer = new Region();
        HBox.setHgrow(infoSpacer, Priority.ALWAYS);

        Label amountLabel = new Label(totalAmount != null ? currencyFormat.format(totalAmount) : "");
        amountLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #D32F2F;");

        infoBox.getChildren().addAll(codeLabel, infoSpacer, amountLabel);

        // Barcode Image Container
        VBox imageBox = new VBox();
        imageBox.setAlignment(Pos.CENTER);
        imageBox.setPadding(new Insets(10));
        imageBox.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 12;"
                + "-fx-border-color: #D8C7B8;"
                + "-fx-border-radius: 12;"
                + "-fx-effect: dropshadow(three-pass-box, rgba(73, 54, 41, 0.1), 8, 0, 0, 2);"
        );

        ImageView qrisImageView = new ImageView();
        try {
            Image img = new Image(QrisDialog.class.getResourceAsStream("/images/qris-barcode.png"));
            qrisImageView.setImage(img);
        } catch (Exception ex) {
            System.err.println("Gagal memuat qris-barcode.png: " + ex.getMessage());
        }
        qrisImageView.setFitWidth(230);
        qrisImageView.setFitHeight(306);
        qrisImageView.setPreserveRatio(true);
        imageBox.getChildren().add(qrisImageView);

        // Instruction label
        Label instructionLabel = new Label("Buka aplikasi m-Banking atau e-Wallet (BCA, Mandiri, BRI, BNI, GoPay, OVO, Dana, ShopeePay) lalu arahkan kamera ke barcode QRIS di atas.");
        instructionLabel.setWrapText(true);
        instructionLabel.setMaxWidth(300);
        instructionLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #70452F; -fx-text-alignment: center;");

        // Action Button
        Button closeBtn = new Button("Selesai / Tutup");
        closeBtn.setMaxWidth(Double.MAX_VALUE);
        closeBtn.setStyle(
                "-fx-background-color: #795548;"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 13px;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 8;"
                + "-fx-padding: 10;"
                + "-fx-cursor: hand;"
        );
        closeBtn.setOnAction(e -> dialogStage.close());

        root.getChildren().addAll(headerBox, infoBox, imageBox, instructionLabel, closeBtn);

        Scene scene = new Scene(root);
        scene.setFill(Color.TRANSPARENT);
        dialogStage.setScene(scene);
        dialogStage.showAndWait();
    }
}
