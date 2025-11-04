// The imports are hints...

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.Font;

public class TextEditorFrame extends JFrame implements ActionListener, ChangeListener{
   private Font currentFont;
   private JScrollPane scrollPane;       // Container adds scroll bar
   private JTextArea outputArea;         // Holds file output
   private JButton loadButton;
   private JButton saveButton;
   private JSpinner fontSizeSpinner;
   private JTextField selectedFileField;

   
   TextEditorFrame() {
      // You can use whatever font you want.
      setTitle("Text Editor");
      setLayout(new GridBagLayout());
      GridBagConstraints gbc = new GridBagConstraints();
      gbc.insets = new Insets(5, 5, 5, 5);

      currentFont = new Font("Times New Roman", 0, 15);

      outputArea = new JTextArea(10, 25);
      scrollPane = new JScrollPane(outputArea);
      outputArea.setEditable(true);
      outputArea.setFont(currentFont);

      JLabel selectedFileLabel = new JLabel("Selected file:");
        selectedFileField = new JTextField("...", 20);
        selectedFileField.setEditable(false);

        loadButton = new JButton("Open file");
        loadButton.addActionListener(this);

        saveButton = new JButton("Save file as");
        saveButton.addActionListener(this);

        JLabel fontLabel = new JLabel("Font Size:");
        fontSizeSpinner = new JSpinner(new SpinnerNumberModel(15, 8, 72, 1));
        fontSizeSpinner.addChangeListener(this);

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(loadButton, gbc);

        gbc.gridx = 1;
        add(selectedFileLabel, gbc);

        gbc.gridx = 2;
        add(selectedFileField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(saveButton, gbc);

        gbc.gridx = 1;
        add(fontLabel, gbc);

        gbc.gridx = 2;
        add(fontSizeSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        add(scrollPane, gbc);
   }

   @Override
   public void actionPerformed(ActionEvent event) {
    if (event.getSource() == loadButton) {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            selectedFileField.setText(file.getName());
            try (Scanner scanner = new Scanner(new FileInputStream(file))) {
                StringBuilder sb = new StringBuilder();
                while (scanner.hasNextLine()) {
                    sb.append(scanner.nextLine()).append("\n");
                }
                outputArea.setText(sb.toString());
                JOptionPane.showMessageDialog(this, "File loaded successfully.");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error loading file: " + e.getMessage(), "Load Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    } else if (event.getSource() == saveButton) {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            saveStringToFile(outputArea.getText(), file);
        }
    }
}


   @Override
   public void stateChanged(ChangeEvent event) {
    int newSize = (int) fontSizeSpinner.getValue();
    outputArea.setFont(currentFont.deriveFont((float) newSize));
   }


    /**
     * I took care of actually saving the file for you.
     * replace the printlns with pop up boxes
     * 
     * @param content the string to save
     * @param filePath the file  where the string will be saved
     */
    public void saveStringToFile(String content, File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(content);
            System.out.println("File saved successfully at: " + file.getPath());
        } catch (IOException e) {
            System.err.println("An error occurred while saving the file: " + e.getMessage());
        }
    }


   /* Creates a FileReadFrame and makes it visible */
   public static void main(String[] args) {
      // Creates FileReadFrame and its components
      TextEditorFrame myFrame = new TextEditorFrame();

      myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      myFrame.pack();
      myFrame.setVisible(true);
   }
}