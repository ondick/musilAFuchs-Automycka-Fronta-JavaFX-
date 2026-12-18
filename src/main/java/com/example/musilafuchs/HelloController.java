package com.example.musilafuchs;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {

    @FXML
    private TextField spzField;
    @FXML private ToggleGroup programGroup;
    @FXML private RadioButton rbZakladni;
    @FXML private RadioButton rbStandard;
    @FXML private RadioButton rbPremium;
    @FXML private CheckBox cbVoskovani;
    @FXML private Label cenaLabel;

    @FXML private Label naRadeSpzLabel;
    @FXML private Label naRadeProgramLabel;
    @FXML private Label naRadeVoskLabel;
    @FXML private Label naRadeCenaLabel;

    @FXML private Label cekajicichLabel;
    @FXML private Label umytychLabel;
    @FXML private Label trzbaLabel;
    @FXML private Label posledniLabel;

    private final AutomobilFronta fronta = new AutomobilFronta();
    private int pocetUmytych = 0;
    private int celkovaTrzba = 0;
    private Automobil posledniUmyty = null;

    @FXML
    public void initialize() {
        aktualizujCenu();
        aktualizujUI();
    }

    @FXML
    private void aktualizujCenu() {
        cenaLabel.setText(vypocitejCenu() + " Kč");
    }

    private int vypocitejCenu() {
        int cena = 0;
        if (rbZakladni.isSelected()) cena = 100;
        else if (rbStandard.isSelected()) cena = 200;
        else if (rbPremium.isSelected()) cena = 300;

        if (cena > 0 && cbVoskovani.isSelected()) {
            cena += 50;
        }
        return cena;
    }

    private String getNazevProgramu() {
        if (rbZakladni.isSelected()) return "Základní";
        if (rbStandard.isSelected()) return "Standard";
        if (rbPremium.isSelected()) return "Premium";
        return null;
    }

    @FXML
    private void onPridatDoFronty() {
        String spz = spzField.getText().trim();
        String program = getNazevProgramu();

        if (spz.isEmpty()) {
            zobrazVarovani("Chybějící SPZ", "Zadejte prosím SPZ automobilu.");
            return;
        }
        if (program == null) {
            zobrazVarovani("Nevybraný program", "Vyberte prosím mycí program.");
            return;
        }
        if (fronta.jePlna()) {
            zobrazVarovani("Fronta je plná", "Automyčka má plnou kapacitu (max 5 aut).");
            return;
        }

        Automobil auto = new Automobil(spz, program, cbVoskovani.isSelected(), vypocitejCenu());
        fronta.vloz(auto);

        spzField.clear();
        programGroup.selectToggle(null);
        cbVoskovani.setSelected(false);

        aktualizujCenu();
        aktualizujUI();
    }

    @FXML
    private void onUmytAuto() {
        if (fronta.jePrazdna()) {
            zobrazVarovani("Fronta je prázdná", "Ve frontě nečeká žádný automobil.");
            return;
        }

        Automobil umyteAuto = fronta.odeber();
        pocetUmytych++;
        celkovaTrzba += umyteAuto.getCelkovaCena();
        posledniUmyty = umyteAuto;

        aktualizujUI();
    }

    @FXML
    private void onVyprazdnitFrontu() {
        fronta.vymaz();
        aktualizujUI();
    }

    @FXML
    private void onReset() {
        fronta.vymaz();
        pocetUmytych = 0;
        celkovaTrzba = 0;
        posledniUmyty = null;
        aktualizujUI();
    }

    @FXML
    private void onKonec() {
        Platform.exit();
    }

    @FXML
    private void onOAplikaci() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("O aplikaci");
        alert.setHeaderText(null);
        alert.setContentText("Dobry den pani ucitelko");
        alert.showAndWait();
    }

    private void aktualizujUI() {
        if (fronta.jePrazdna()) {
            naRadeSpzLabel.setText("-");
            naRadeProgramLabel.setText("-");
            naRadeVoskLabel.setText("-");
            naRadeCenaLabel.setText("-");
        } else {
            Automobil prvni = fronta.prvni();
            naRadeSpzLabel.setText(prvni.getSpz());
            naRadeProgramLabel.setText(prvni.getNazevProgramu());
            naRadeVoskLabel.setText(prvni.isVoskovani() ? "ANO" : "NE");
            naRadeCenaLabel.setText(prvni.getCelkovaCena() + " Kč");
        }

        cekajicichLabel.setText(fronta.velikost() + "/5");
        umytychLabel.setText(String.valueOf(pocetUmytych));
        trzbaLabel.setText(celkovaTrzba + " Kč");

        if (posledniUmyty == null) {
            posledniLabel.setText("-");
        } else {
            String voskText = posledniUmyty.isVoskovani() ? "s voskem" : "bez vosku";
            posledniLabel.setText(posledniUmyty.getNazevProgramu() + " (" + voskText + ") - " + posledniUmyty.getSpz());
        }
    }

    private void zobrazVarovani(String nadpis, String text) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Upozornění");
        alert.setHeaderText(nadpis);
        alert.setContentText(text);
        alert.showAndWait();
    }
}