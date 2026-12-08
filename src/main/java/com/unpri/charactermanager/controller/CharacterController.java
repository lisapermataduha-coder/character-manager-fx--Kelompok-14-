
package com.unpri.charactermanager.controller;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class CharacterController {

    @FXML
    private Label lblAverageLevel;

    @FXML
    private TextField txtName;

    @FXML
    private ComboBox<CharacterType> cmbType;

    @FXML
    private TextField txtLevel;

    @FXML
    private Button btnSave;

    @FXML
    private Button btnReset;

    @FXML
    private ListView<Character> listCharacters;

    @FXML
    private Button btnDelete;

    @FXML
    private Label lblStatus;

    private final CharacterManager manager = new CharacterManager();

    @FXML
    public void initialize() {
        cmbType.setItems(
            FXCollections.observableArrayList(CharacterType.values())
        );

        lblStatus.setText("Siap");
        refreshView();
    }

    @FXML
    private void handleSave() {
        try {
            String name = txtName.getText();
            CharacterType type = cmbType.getValue();
            String levelText = txtLevel.getText();

            // Validasi level kosong
            if (levelText == null || levelText.trim().isEmpty()) {
                lblStatus.setText("Error: Level karakter wajib diisi.");
                return;
            }

            // Validasi angka
            int level = Integer.parseInt(levelText.trim());

            // Membuat karakter (validasi nama, tipe, dan level di Model)
            Character newCharacter = new Character(name, type, level);

           if (!manager.addCharacter(newCharacter)) {
    lblStatus.setText("Error: Nama karakter sudah digunakan.");
    return;
}

    refreshView();
    clearForm();

            lblStatus.setText(
                "Berhasil menyimpan karakter: " + newCharacter.getName()
            );

        } catch (NumberFormatException e) {
            lblStatus.setText(
                "Error: Level harus berupa angka bulat."
            );

        } catch (IllegalArgumentException e) {
            lblStatus.setText(
                "Error: " + e.getMessage()
            );

        } catch (Exception e) {
            lblStatus.setText(
                "Terjadi kesalahan: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    @FXML
    private void handleReset() {
        clearForm();
        lblStatus.setText("Form telah direset.");
    }

    @FXML
    private void handleDelete() {
        Character selected =
            listCharacters.getSelectionModel().getSelectedItem();

        if (selected == null) {
            lblStatus.setText(
                "Pilih karakter dari daftar terlebih dahulu untuk dihapus."
            );
            return;
        }

        manager.removeCharacter(selected);

        refreshView();

        lblStatus.setText(
            "Karakter dihapus: " + selected.getName()
        );
    }

    private void refreshView() {
        listCharacters.setItems(
            FXCollections.observableArrayList(manager.getAllCharacters())
        );

        lblAverageLevel.setText(
            String.format(
                "Rata-rata level: %.1f",
                manager.getAverageLevel()
            )
        );
    }

    private void clearForm() {
        txtName.clear();
        cmbType.getSelectionModel().clearSelection();
        txtLevel.clear();
    }
}
