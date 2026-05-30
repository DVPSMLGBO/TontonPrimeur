package vue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import dao.ArticleDAO;
import dao.FournisseurDAO;
import model.Article; 
import model.Fournisseur;

public class FenetrePrincipale extends JFrame {

    private JTable tableArticles;
    private DefaultTableModel tableModel;
    private ArticleDAO articleDAO;
    private FournisseurDAO fournisseurDAO;

    private JTextField txtNom;
    private JComboBox<String> comboType;
    private JTextField txtPrix;
    private JTextField txtStock;
    private JComboBox<Fournisseur> comboFournisseurs; 
    private JButton btnAjouter, btnModifier, btnSupprimer;
    
    private int idArticleSelectionne = -1; 

    private final Color COLOR_PRIMARY = new Color(46, 204, 113);   
    private final Color COLOR_BACKGROUND = new Color(245, 247, 250); 
    private final Color COLOR_SIDEBAR = new Color(44, 62, 80);      
    private final Color COLOR_DANGER = new Color(231, 76, 60);      

    private final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 18);
    private final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 13);
    private final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 14);

    public FenetrePrincipale() {
        setTitle("Tonton Primeur — Tableau de Bord");
        setSize(1050, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel conteneurPrincipal = new JPanel(new BorderLayout(15, 15));
        conteneurPrincipal.setBackground(COLOR_BACKGROUND);
        conteneurPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(conteneurPrincipal);

        articleDAO = new ArticleDAO();
        fournisseurDAO = new FournisseurDAO();

        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(COLOR_SIDEBAR);
        panelHeader.setBorder(new EmptyBorder(15, 20, 15, 20));
        
        JLabel lblTitre = new JLabel("🍍 TONTON PRIMEUR — GESTION DES STOCKS");
        lblTitre.setFont(FONT_TITLE);
        lblTitre.setForeground(Color.WHITE);
        panelHeader.add(lblTitre, BorderLayout.WEST);
        
        conteneurPrincipal.add(panelHeader, BorderLayout.NORTH);

        String[] colonnes = {"ID", "Nom du Produit", "Catégorie", "Prix Unitaire", "Stock Disponible", "Fournisseur"};
        tableModel = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; } 
        };
        tableArticles = new JTable(tableModel);
        
        tableArticles.setFont(FONT_INPUT);
        tableArticles.setForeground(Color.BLACK); 
        tableArticles.setRowHeight(30); 
        tableArticles.setGridColor(new Color(220, 224, 230));
        tableArticles.setSelectionBackground(new Color(212, 239, 223)); 
        tableArticles.setSelectionForeground(Color.BLACK);
        
        JTableHeader headerTableau = tableArticles.getTableHeader();
        headerTableau.setFont(new Font("Segoe UI", Font.BOLD, 13));
        headerTableau.setBackground(COLOR_SIDEBAR);
        headerTableau.setForeground(Color.WHITE);
        headerTableau.setPreferredSize(new Dimension(100, 35));

        JScrollPane scrollPane = new JScrollPane(tableArticles);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(218, 223, 230)));
        conteneurPrincipal.add(scrollPane, BorderLayout.CENTER);

        JPanel panelFormulaire = new JPanel(new GridLayout(5, 2, 10, 15));
        panelFormulaire.setBackground(Color.WHITE);
        
        TitledBorder bordureStylee = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(230, 235, 240), 2), " Fiche Produit "
        );
        bordureStylee.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
        bordureStylee.setTitleColor(COLOR_SIDEBAR);
        
        JPanel panelConteneurForm = new JPanel(new BorderLayout(10, 10));
        panelConteneurForm.setBackground(Color.WHITE);
        panelConteneurForm.setBorder(BorderFactory.createCompoundBorder(bordureStylee, new EmptyBorder(15, 15, 15, 15)));

        panelFormulaire.add(creerLabelStylise("Nom du produit :"));
        txtNom = creerChampTexte();
        panelFormulaire.add(txtNom);

        panelFormulaire.add(creerLabelStylise("Catégorie :"));
        comboType = new JComboBox<>(new String[]{"fruit", "legume"});
        comboType.setFont(FONT_INPUT);
        comboType.setForeground(Color.BLACK); 
        comboType.setBackground(Color.WHITE);
        panelFormulaire.add(comboType);

        panelFormulaire.add(creerLabelStylise("Prix Unitaire (€) :"));
        txtPrix = creerChampTexte();
        panelFormulaire.add(txtPrix);

        panelFormulaire.add(creerLabelStylise("Quantité en Stock :"));
        txtStock = creerChampTexte();
        panelFormulaire.add(txtStock);

        panelFormulaire.add(creerLabelStylise("Fournisseur :"));
        comboFournisseurs = new JComboBox<>();
        comboFournisseurs.setFont(FONT_INPUT);
        comboFournisseurs.setForeground(Color.BLACK); 
        comboFournisseurs.setBackground(Color.WHITE);
        panelFormulaire.add(comboFournisseurs);

        panelConteneurForm.add(panelFormulaire, BorderLayout.CENTER);

        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBoutons.setBackground(Color.WHITE);

        btnAjouter = creerBoutonStylise("Ajouter", COLOR_PRIMARY);
        btnModifier = creerBoutonStylise("Modifier", new Color(52, 152, 219)); 
        btnSupprimer = creerBoutonStylise("Supprimer", COLOR_DANGER);

        panelBoutons.add(btnAjouter);
        panelBoutons.add(btnModifier);
        panelBoutons.add(btnSupprimer);
        
        panelConteneurForm.add(panelBoutons, BorderLayout.SOUTH);

        panelConteneurForm.setPreferredSize(new Dimension(360, 0));
        conteneurPrincipal.add(panelConteneurForm, BorderLayout.EAST);

        chargerFournisseurs();

        tableArticles.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int ligne = tableArticles.getSelectedRow();
                if (ligne != -1) {
                    idArticleSelectionne = (int) tableModel.getValueAt(ligne, 0);
                    txtNom.setText(tableModel.getValueAt(ligne, 1).toString());
                    comboType.setSelectedItem(tableModel.getValueAt(ligne, 2).toString());
                    
                    String prixStr = tableModel.getValueAt(ligne, 3).toString().replace(" €", "").replace(",", ".");
                    txtPrix.setText(prixStr);
                    txtStock.setText(tableModel.getValueAt(ligne, 4).toString());
                    
                    String nomFourn = tableModel.getValueAt(ligne, 5).toString();
                    for (int i = 0; i < comboFournisseurs.getItemCount(); i++) {
                        if (comboFournisseurs.getItemAt(i).getNom().equals(nomFourn)) {
                            comboFournisseurs.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            }
        });

        btnAjouter.addActionListener(e -> {
            try {
                String nom = txtNom.getText().trim();
                String type = comboType.getSelectedItem().toString();
                double prix = Double.parseDouble(txtPrix.getText().trim());
                int stock = Integer.parseInt(txtStock.getText().trim());
                Fournisseur fSelectionne = (Fournisseur) comboFournisseurs.getSelectedItem();
                
                if (nom.isEmpty() || fSelectionne == null) {
                    JOptionPane.showMessageDialog(this, "Erreur : Veuillez remplir convenablement tous les champs.");
                    return;
                }

                Article nouvelArticle = new Article(0, nom, type, prix, stock, fSelectionne);

                if (articleDAO.ajouterArticle(nouvelArticle)) {
                    JOptionPane.showMessageDialog(this, "Produit ajouté au stock avec succès !");
                    rafraichirTableau();
                    viderChamps();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Erreur : Les formats du prix ou de la quantité sont invalides.");
            }
        });

        btnModifier.addActionListener(e -> {
            if (idArticleSelectionne == -1) {
                JOptionPane.showMessageDialog(this, "Veuillez d'abord sélectionner un produit dans le tableau.");
                return;
            }
            try {
                String nom = txtNom.getText().trim();
                String type = comboType.getSelectedItem().toString();
                double prix = Double.parseDouble(txtPrix.getText().trim());
                int stock = Integer.parseInt(txtStock.getText().trim());
                Fournisseur fSelectionne = (Fournisseur) comboFournisseurs.getSelectedItem();

                Article articleModifie = new Article(idArticleSelectionne, nom, type, prix, stock, fSelectionne);

                if (articleDAO.modifierArticle(articleModifie)) {
                    JOptionPane.showMessageDialog(this, "Le produit a bien été modifié !");
                    rafraichirTableau();
                    viderChamps();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Erreur : Valeurs numériques invalides.");
            }
        });

        btnSupprimer.addActionListener(e -> {
            if (idArticleSelectionne == -1) {
                JOptionPane.showMessageDialog(this, "Veuillez d'abord sélectionner un produit à supprimer.");
                return;
            }
            int choix = JOptionPane.showConfirmDialog(this, "Voulez-vous vraiment retirer ce produit du stock ?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if (choix == JOptionPane.YES_OPTION) {
                if (articleDAO.supprimerArticle(idArticleSelectionne)) {
                    JOptionPane.showMessageDialog(this, "Produit retiré du stock !");
                    rafraichirTableau();
                    viderChamps();
                }
            }
        });

        rafraichirTableau();
    }

    private void chargerFournisseurs() {
        comboFournisseurs.removeAllItems();
        List<Fournisseur> liste = fournisseurDAO.recupererTousLesFournisseurs();
        for (Fournisseur f : liste) {
            comboFournisseurs.addItem(f); 
        }
    }

    private void viderChamps() {
        txtNom.setText("");
        txtPrix.setText("");
        txtStock.setText("");
        comboType.setSelectedIndex(0);
        if (comboFournisseurs.getItemCount() > 0) comboFournisseurs.setSelectedIndex(0);
        idArticleSelectionne = -1;
        tableArticles.clearSelection();
    }

    private JLabel creerLabelStylise(String texte) {
        JLabel label = new JLabel(texte);
        label.setFont(FONT_LABEL);
        label.setForeground(Color.BLACK); 
        return label;
    }

    private JTextField creerChampTexte() {
        JTextField tf = new JTextField();
        tf.setFont(FONT_INPUT);
        tf.setForeground(Color.BLACK); 
        tf.setCaretColor(Color.BLACK);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 205, 210), 1),
            BorderFactory.createEmptyBorder(5, 7, 5, 7)
        ));
        return tf;
    }

    private JButton creerBoutonStylise(String texte, Color couleurFond) {
        JButton btn = new JButton(texte);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(couleurFond);
        btn.setForeground(Color.WHITE); 
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public void rafraichirTableau() {
        tableModel.setRowCount(0);
        List<Article> listeArticles = articleDAO.recupererTousLesArticles();

        for (Article art : listeArticles) {
            Object[] ligne = {
                art.getIdArticle(),
                art.getNom(),
                art.getType(),
                String.format("%.2f €", art.getPrixUnitaire()),
                art.getQuantiteStock(),
                art.getFournisseur().getNom()
            };
            tableModel.addRow(ligne);
        }
    }
}