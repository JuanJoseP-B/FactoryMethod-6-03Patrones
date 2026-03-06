package com.globaldocs.gui;
import com.globaldocs.factory.*;
import com.globaldocs.model.*;
import com.globaldocs.service.BatchProcessor;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

public class GlobalDocsGUI extends JFrame {
    private JComboBox<Country> cbCountry = new JComboBox<>(Country.values());
    private JComboBox<DocumentType> cbType = new JComboBox<>(DocumentType.values());
    private JTextArea log = new JTextArea(12, 50);
    private File[] files;

    public GlobalDocsGUI() {
        setTitle("GlobalDocs Solution - Factory Method");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Country:")); add(cbCountry);
        add(new JLabel("Doc Type:")); add(cbType);

        JButton btnFiles = new JButton("Select Files");
        btnFiles.addActionListener(e -> {
            JFileChooser jfc = new JFileChooser();
            jfc.setMultiSelectionEnabled(true);
            if(jfc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                files = jfc.getSelectedFiles();
                log.append(files.length + " files ready to go.\n");
            }
        });

        JButton btnGo = new JButton("PROCESS ALL");
        btnGo.addActionListener(e -> {
            if(files == null) return;
            CountryCreator factory = switch((Country)cbCountry.getSelectedItem()){
                case COLOMBIA -> new ColombiaCreator();
                case MEXICO -> new MexicoCreator();
                case ARGENTINA -> new ArgentinaCreator();
                case CHILE -> new ChileCreator();
            };
            java.util.List<Document> docList = new ArrayList<>();
            for(File f : files) docList.add(new Document(f, (DocumentType)cbType.getSelectedItem(), (Country)cbCountry.getSelectedItem()));
            log.append(new BatchProcessor().runBatch(factory, docList));
        });

        add(btnFiles); add(btnGo);
        add(new JScrollPane(log));
        pack(); setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GlobalDocsGUI().setVisible(true));
    }
}