package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import models.Patient;

public class MainController {

    @FXML private TableView<Patient> patientTable;
    @FXML private TableColumn<Patient, String> colNom;
    @FXML private TableColumn<Patient, String> colPrenom;
    @FXML private TableColumn<Patient, String> colTelephone;

    @FXML private TextField txtNom;
    @FXML private TextField txtPrenom;
    @FXML private TextField txtTelephone;
    private int selectedIndex = -1;
    private final ObservableList<Patient> patients = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colTelephone.setCellValueFactory(new PropertyValueFactory<>("telephone"));

        patientTable.setItems(patients);

        // Exemple initial
        patients.add(new Patient("Ali", "Bennani", "0600000000"));
        patientTable.setOnMouseClicked(event -> {
            Patient selected = patientTable.getSelectionModel().getSelectedItem();
            selectedIndex = patientTable.getSelectionModel().getSelectedIndex();
            
            if (selected != null) {
                txtNom.setText(selected.getNom());
                txtPrenom.setText(selected.getPrenom());
                txtTelephone.setText(selected.getTelephone());
            }
        });
    }

    @FXML
    private void ajouterPatient() {
        String nom = txtNom.getText().trim();
        String prenom = txtPrenom.getText().trim();
        String tel = txtTelephone.getText().trim();

        if (!nom.isEmpty() && !prenom.isEmpty() && !tel.isEmpty()) {
            patients.add(new Patient(nom, prenom, tel));
            clearForm();
        }
    }

    @FXML
    private void modifierPatient() {
        if (selectedIndex >= 0) {
            Patient selected = patientTable.getItems().get(selectedIndex);

            // Keep old values if fields are empty
            String nom = txtNom.getText().isEmpty() ? selected.getNom() : txtNom.getText();
            String prenom = txtPrenom.getText().isEmpty() ? selected.getPrenom() : txtPrenom.getText();
            String telephone = txtTelephone.getText().isEmpty() ? selected.getTelephone() : txtTelephone.getText();

            // Update patient
            selected.setNom(nom);
            selected.setPrenom(prenom);
            selected.setTelephone(telephone);

            // Refresh table
            patientTable.refresh();

            // Optional: clear selection and fields
            patientTable.getSelectionModel().clearSelection();
            selectedIndex = -1;
            txtNom.clear();
            txtPrenom.clear();
            txtTelephone.clear();
        } else {
            System.out.println("Veuillez sélectionner un patient à modifier.");
        }
    }


    @FXML
    private void supprimerPatient() {
        Patient selected = patientTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            patients.remove(selected);
            clearForm();
        }
    }

    private void clearForm() {
        txtNom.clear();
        txtPrenom.clear();
        txtTelephone.clear();
    }
}
