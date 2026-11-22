package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import java.awt.*;

public class CharacterFormPanel extends JPanel {

    private CharacterManager manager;
    private Runnable refreshCallback;

    private JTextField txtName;
    private JComboBox<CharacterType> cmbRole;
    private JSpinner spLevel;
    private JButton btnAdd;

    public CharacterFormPanel(
            CharacterManager manager,
            Runnable refreshCallback) {

        this.manager = manager;
        this.refreshCallback = refreshCallback;

        initComponents();
    }

    private void initComponents() {

        setLayout(new FlowLayout(FlowLayout.LEFT));

        txtName = new JTextField(15);

        cmbRole = new JComboBox<>(
                CharacterType.values()
        );

        spLevel = new JSpinner(
                new SpinnerNumberModel(
                        1,
                        1,
                        99,
                        1
                )
        );

        btnAdd = new JButton(
                "Tambah Character"
        );

        add(new JLabel("Nama"));
        add(txtName);

        add(new JLabel("Role"));
        add(cmbRole);

        add(new JLabel("Level"));
        add(spLevel);

        add(btnAdd);

        btnAdd.addActionListener(
                e -> addCharacter()
        );
    }

    private void addCharacter() {

        try {

            String originalText =
                    txtName.getText();

            if (originalText.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Nama wajib diisi"
                );

                return;
            }

            // VALIDASI BARU (VIEW)
            if (originalText.startsWith(" ")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Nama tidak boleh diawali spasi"
                );

                return;
            }

            String name =
                    originalText.trim();

            if (manager.isNameTaken(name)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Nama sudah digunakan"
                );

                return;
            }

            CharacterType type =
                    (CharacterType)
                            cmbRole.getSelectedItem();

            int level =
                    (Integer)
                            spLevel.getValue();

            Character character =
                    new Character(
                            name,
                            type,
                            level
                    );

            manager.addCharacter(character);

            txtName.setText("");
            spLevel.setValue(1);

            refreshCallback.run();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}