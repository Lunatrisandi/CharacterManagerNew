package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import java.text.ParseException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

import javax.swing.border.Border;

public class CharacterFormPanel extends JPanel {

    // =========================
    // KONSTANTA VALIDASI
    // =========================

    private static final int MIN_NAME_LENGTH = 3;
    private static final int MAX_NAME_LENGTH = 30;

    private static final int MIN_LEVEL = 1;
    private static final int MAX_LEVEL = 99;

    // =========================
    // MODEL
    // =========================

    private final CharacterManager manager;

    // Callback untuk memperbarui MainWindow
    private Runnable onCharacterAdded;

    // =========================
    // KOMPONEN FORM
    // =========================

    private final JTextField nameField;

    private final JComboBox<CharacterType> typeComboBox;

    private final JSpinner levelSpinner;

    private final JButton addButton;

    private final JLabel errorLabel;

    // =========================
    // BORDER
    // =========================

    private final Border originalNameBorder;

    private final Border originalLevelBorder;

    private final Border errorBorder =
            BorderFactory.createLineBorder(Color.RED, 2);

    // =========================
    // CONSTRUCTOR
    // =========================

    public CharacterFormPanel(CharacterManager manager) {

        this(manager, null);
    }

    public CharacterFormPanel(
            CharacterManager manager,
            Runnable onCharacterAdded
    ) {

        if (manager == null) {
            throw new IllegalArgumentException(
                    "CharacterManager tidak boleh null"
            );
        }

        this.manager = manager;
        this.onCharacterAdded = onCharacterAdded;

        setLayout(new BorderLayout(10, 10));

        setBorder(
                BorderFactory.createTitledBorder(
                        "Tambah Karakter Baru"
                )
        );

        // =========================
        // INPUT NAMA
        // =========================

        nameField = new JTextField(20);

        // =========================
        // INPUT ROLE
        // =========================

        typeComboBox = new JComboBox<>(
                CharacterType.values()
        );

        // =========================
        // INPUT LEVEL
        // =========================

        levelSpinner = new JSpinner(
                new SpinnerNumberModel(
                        1,
                        MIN_LEVEL,
                        MAX_LEVEL,
                        1
                )
        );

        // =========================
        // TOMBOL
        // =========================

        addButton = new JButton(
                "Tambah Karakter"
        );

        // =========================
        // PESAN ERROR
        // =========================

        errorLabel = new JLabel(" ");

        errorLabel.setForeground(Color.RED);

        // =========================
        // SIMPAN BORDER ASLI
        // =========================

        originalNameBorder = nameField.getBorder();

        originalLevelBorder = levelSpinner.getBorder();

        // =========================
        // PANEL INPUT
        // =========================

        JPanel inputPanel = new JPanel(
                new GridLayout(3, 2, 10, 10)
        );

        inputPanel.add(new JLabel("Nama:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Role:"));
        inputPanel.add(typeComboBox);

        inputPanel.add(new JLabel("Level:"));
        inputPanel.add(levelSpinner);

        // =========================
        // PANEL BAGIAN BAWAH
        // =========================

        JPanel bottomPanel = new JPanel(
                new BorderLayout(5, 5)
        );

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        buttonPanel.add(addButton);

        bottomPanel.add(
                errorLabel,
                BorderLayout.CENTER
        );

        bottomPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // =========================
        // SUSUN FORM
        // =========================

        add(inputPanel, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

        // =========================
        // EVENT TOMBOL
        // =========================

        addButton.addActionListener(e -> {
            addCharacter();
        });

        // Enter pada nama juga dapat
        // menjalankan proses penambahan
        nameField.addActionListener(e -> {
            addCharacter();
        });
    }

    // =================================
    // VALIDASI NAMA
    // =================================

    private String validateName(String name) {

        // 1. KELENGKAPAN

        if (name == null || name.trim().isEmpty()) {

            return "Nama karakter tidak boleh kosong.";
        }

        String cleanName = name.trim();

        // 2. PANJANG NAMA

        if (cleanName.length() < MIN_NAME_LENGTH
                || cleanName.length() > MAX_NAME_LENGTH) {

            return "Nama harus terdiri dari "
                    + MIN_NAME_LENGTH
                    + " sampai "
                    + MAX_NAME_LENGTH
                    + " karakter.";
        }

        // 3. FORMAT NAMA

        if (!cleanName.matches("[a-zA-Z ]+")) {

            return "Nama hanya boleh berisi huruf dan spasi.";
        }

        // Aturan tambahan:
        // Tidak boleh ada spasi berurutan

        if (cleanName.contains("  ")) {

            return "Nama tidak boleh mengandung spasi berurutan.";
        }

        // 4. KEUNIKAN

        if (manager.isNameTaken(cleanName)) {

            return "Nama karakter sudah digunakan.";
        }

        // Nama valid
        return null;
    }

    // =================================
    // PROSES TAMBAH KARAKTER
    // =================================

    private void addCharacter() {

        // Bersihkan tampilan error sebelumnya
        resetError();

        // Ambil input nama
        String name = nameField.getText().trim();

        // Jalankan validasi nama
        String validationMessage = validateName(name);

        if (validationMessage != null) {

            showNameError(validationMessage);

            return;
        }

        // Ambil role
        CharacterType type =
                (CharacterType) typeComboBox.getSelectedItem();

        if (type == null) {

            showGeneralError(
                    "Silakan pilih role karakter."
            );

            typeComboBox.requestFocusInWindow();

            return;
        }

        // =========================
        // COMMIT SPINNER
        // =========================

        try {

            levelSpinner.commitEdit();

        } catch (ParseException e) {

            showLevelError(
                    "Level harus berupa angka yang valid."
            );

            return;
        }

        // =========================
        // AMBIL NILAI LEVEL
        // =========================

        Object spinnerValue = levelSpinner.getValue();

        if (!(spinnerValue instanceof Number)) {

            showLevelError(
                    "Nilai level tidak valid."
            );

            return;
        }

        int level = ((Number) spinnerValue).intValue();

        // =========================
        // VALIDASI RANGE
        // =========================

        if (level < MIN_LEVEL || level > MAX_LEVEL) {

            showLevelError(
                    "Level harus antara 1 sampai 99."
            );

            return;
        }

        // =========================
        // SIMPAN KE MODEL
        // =========================

        try {

            Character character = new Character(
                    name,
                    type,
                    level
            );

            manager.addCharacter(character);

            // Bersihkan form
            clearForm();

            // Beri tahu MainWindow
            if (onCharacterAdded != null) {

                onCharacterAdded.run();
            }

        } catch (IllegalArgumentException e) {

            // Pesan validasi berasal dari Model
            showGeneralError(e.getMessage());

        }
    }

    // =================================
    // TAMPILKAN ERROR NAMA
    // =================================

    private void showNameError(String message) {

        errorLabel.setText(message);

        nameField.setBorder(errorBorder);

        SwingUtilities.invokeLater(() -> {

            nameField.requestFocusInWindow();

        });
    }

    // =================================
    // TAMPILKAN ERROR LEVEL
    // =================================

    private void showLevelError(String message) {

        errorLabel.setText(message);

        levelSpinner.setBorder(errorBorder);

        SwingUtilities.invokeLater(() -> {

            if (levelSpinner.getEditor()
                    instanceof JSpinner.DefaultEditor) {

                JFormattedTextField editor =
                        ((JSpinner.DefaultEditor)
                        levelSpinner.getEditor())
                        .getTextField();

                editor.requestFocusInWindow();

            } else {

                levelSpinner.requestFocusInWindow();
            }
        });
    }

    // =================================
    // TAMPILKAN ERROR MODEL
    // =================================

    private void showGeneralError(String message) {

        if (message == null || message.trim().isEmpty()) {

            message = "Data karakter tidak valid.";
        }

        errorLabel.setText(message);
    }

    // =================================
    // RESET ERROR
    // =================================

    private void resetError() {

        errorLabel.setText(" ");

        nameField.setBorder(originalNameBorder);

        levelSpinner.setBorder(originalLevelBorder);
    }

    // =================================
    // BERSIHKAN FORM
    // =================================

    private void clearForm() {

        nameField.setText("");

        if (typeComboBox.getItemCount() > 0) {

            typeComboBox.setSelectedIndex(0);
        }

        levelSpinner.setValue(1);

        resetError();

        SwingUtilities.invokeLater(() -> {

            nameField.requestFocusInWindow();

        });
    }

    // =================================
    // CALLBACK MAINWINDOW
    // =================================

    public void setOnCharacterAdded(
            Runnable onCharacterAdded
    ) {

        this.onCharacterAdded = onCharacterAdded;
    }
}    