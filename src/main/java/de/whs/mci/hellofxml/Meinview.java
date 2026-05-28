package de.whs.mci.hellofxml;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.util.StringConverter;

import java.net.URL;
import java.util.*;
  public class Meinview implements Initializable {

    // Bestellinformationen
    @FXML
    private TextField bestellnummerBuchstaben;
    @FXML
    private TextField bestellnummerZiffern;

    // Weindetails
    @FXML
    private TextField weinName;
    @FXML
    private Spinner<Integer> jahrgang;
    @FXML
    private RadioButton farbeWeiss;
    @FXML
    private RadioButton farbeRot;
    @FXML
    private RadioButton farbeRose;
    @FXML
    private ToggleGroup farbeGroup;

    // Herkunft
    @FXML
    private ComboBox<String> herkunftsland;
    @FXML
    private ComboBox<String> anbaugebiet;

    // Eigenschaften
    @FXML
    private CheckBox alkoholfrei;
    @FXML
    private Spinner<Double> alkoholgehalt;
    @FXML
    private CheckBox sulfite;
    @FXML
    private CheckBox vegan;

    // Flasche und Preis
    @FXML
    private ComboBox<Integer> flaschengroesse;
    @FXML
    private TextField preisBrutto;
    @FXML
    private TextField preisNetto;
    @FXML
    private TextField literpreisBrutto;
    @FXML
    private TextField literpreisNetto;

    // Bemerkungen
    @FXML
    private TextArea bemerkungen;

    // Buttons
    @FXML
    private Button hinzufuegenButton;
    @FXML
    private Button abbrechenButton;

    // Anbaugebiete nach Land
    private Map<String, List<String>> anbaugebieteMap;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
      initializeBestellnummer();
      initializeJahrgang();
      initializeHerkunft();
      initializeAlkoholgehalt();
      initializeFlaschengroesse();
      initializePreisfelder();
    }

    private void initializeBestellnummer() {
      // Textfeld für Buchstaben: nur Großbuchstaben, maximal 4 Zeichen
      bestellnummerBuchstaben.textProperty().addListener((obs, oldVal, newVal) -> {
        if (newVal.length() > 4) {
          bestellnummerBuchstaben.setText(oldVal);
        } else {
          bestellnummerBuchstaben.setText(newVal.toUpperCase());
        }
      });

      // Textfeld für Ziffern: nur Zahlen, maximal 4 Zeichen
      bestellnummerZiffern.textProperty().addListener((obs, oldVal, newVal) -> {
        if (!newVal.matches("\\d*")) {
          bestellnummerZiffern.setText(oldVal);
        } else if (newVal.length() > 4) {
          bestellnummerZiffern.setText(oldVal);
        }
      });
    }

    private void initializeJahrgang() {
      int currentYear = java.time.Year.now().getValue();
      SpinnerValueFactory<Integer> jahrgangFactory =
          new SpinnerValueFactory.IntegerSpinnerValueFactory(1900, currentYear + 1, currentYear);
      jahrgang.setValueFactory(jahrgangFactory);
      jahrgang.setEditable(true);
    }

    private void initializeHerkunft() {
      // Initialisierung der Anbaugebiete-Map
      anbaugebieteMap = new HashMap<>();

      // Deutschland
      anbaugebieteMap.put("Deutschland", Arrays.asList(
          "Mosel", "Rheingau", "Pfalz", "Baden", "Württemberg", "Franken",
          "Rheinhessen", "Nahe", "Ahr", "Mittelrhein", "Hessische Bergstraße",
          "Saale-Unstrut", "Sachsen"
      ));

      // Frankreich
      anbaugebieteMap.put("Frankreich", Arrays.asList(
          "Bordeaux", "Burgund", "Champagne", "Rhône", "Loire", "Elsass",
          "Provence", "Languedoc-Roussillon", "Beaujolais", "Sud-Ouest"
      ));

      // Italien
      anbaugebieteMap.put("Italien", Arrays.asList(
          "Toskana", "Piemont", "Venetien", "Sizilien", "Apulien", "Südtirol",
          "Lombardei", "Abruzzen", "Kampanien", "Friaul"
      ));

      // Spanien
      anbaugebieteMap.put("Spanien", Arrays.asList(
          "Rioja", "Ribera del Duero", "Priorat", "Rías Baixas", "Penedès",
          "La Mancha", "Jerez", "Navarra", "Rueda", "Somontano"
      ));

      // Portugal
      anbaugebieteMap.put("Portugal", Arrays.asList(
          "Douro", "Alentejo", "Vinho Verde", "Dão", "Bairrada",
          "Lisboa", "Tejo", "Setúbal"
      ));

      // Österreich
      anbaugebieteMap.put("Österreich", Arrays.asList(
          "Niederösterreich", "Burgenland", "Steiermark", "Wien",
          "Wachau", "Kremstal", "Kamptal"
      ));

      // USA
      anbaugebieteMap.put("USA", Arrays.asList(
          "Napa Valley", "Sonoma", "Paso Robles", "Central Coast",
          "Oregon", "Washington State", "Finger Lakes"
      ));

      // Australien
      anbaugebieteMap.put("Australien", Arrays.asList(
          "Barossa Valley", "Hunter Valley", "Margaret River", "McLaren Vale",
          "Yarra Valley", "Coonawarra", "Clare Valley"
      ));

      // Chile
      anbaugebieteMap.put("Chile", Arrays.asList(
          "Maipo Valley", "Colchagua Valley", "Casablanca Valley",
          "Cachapoal Valley", "Maule Valley"
      ));

      // Argentinien
      anbaugebieteMap.put("Argentinien", Arrays.asList(
          "Mendoza", "Salta", "San Juan", "Patagonia"
      ));

      // Südafrika
      anbaugebieteMap.put("Südafrika", Arrays.asList(
          "Stellenbosch", "Paarl", "Franschhoek", "Constantia",
          "Swartland", "Walker Bay"
      ));

      // Neuseeland
      anbaugebieteMap.put("Neuseeland", Arrays.asList(
          "Marlborough", "Hawke's Bay", "Central Otago", "Martinborough"
      ));

      // Herkunftsland ComboBox füllen
      ObservableList<String> laender = FXCollections.observableArrayList(
          anbaugebieteMap.keySet()
      );
      FXCollections.sort(laender);
      herkunftsland.setItems(laender);

      // Listener für Landauswahl - aktualisiert Anbaugebiete
      herkunftsland.setOnAction(e -> {
        String selectedLand = herkunftsland.getValue();
        if (selectedLand != null) {
          List<String> gebiete = anbaugebieteMap.get(selectedLand);
          anbaugebiet.setItems(FXCollections.observableArrayList(gebiete));
          anbaugebiet.setDisable(false);
          anbaugebiet.setPromptText("Bitte wählen...");
          anbaugebiet.setValue(null);
        }
      });

      anbaugebiet.setDisable(true);
    }

    private void initializeAlkoholgehalt() {
      // Spinner für Alkoholgehalt: 7.5 - 25.0 in 0.5er-Schritten
      SpinnerValueFactory<Double> alkoholFactory =
          new SpinnerValueFactory.DoubleSpinnerValueFactory(7.5, 25.0, 12.5, 0.5);

      alkoholFactory.setConverter(new StringConverter<Double>() {
        @Override
        public String toString(Double value) {
          return String.format("%.1f", value);
        }

        @Override
        public Double fromString(String string) {
          try {
            double val = Double.parseDouble(string.replace(',', '.'));
            return Math.max(7.5, Math.min(25.0, val));
          } catch (NumberFormatException e) {
            return 12.5;
          }
        }
      });

      alkoholgehalt.setValueFactory(alkoholFactory);

      // Alkoholfrei Checkbox - deaktiviert Spinner wenn aktiviert
      alkoholfrei.setOnAction(e -> {
        alkoholgehalt.setDisable(alkoholfrei.isSelected());
      });
    }

    private void initializeFlaschengroesse() {
      ObservableList<Integer> groessen = FXCollections.observableArrayList(
          187, 250, 375, 500, 620, 700, 750, 800, 1000, 1500
      );
      flaschengroesse.setItems(groessen);
      flaschengroesse.setValue(750); // Standardflasche

      flaschengroesse.setConverter(new StringConverter<Integer>() {
        @Override
        public String toString(Integer value) {
          return value == null
                 ? ""
                 : value + " ml";
        }

        @Override
        public Integer fromString(String string) {
          return null;
        }
      });
    }

    private void initializePreisfelder() {
      // Preis-TextFields: nur Zahlen und Punkt/Komma erlauben
      setupPriceField(preisBrutto);
      setupPriceField(preisNetto);
      setupPriceField(literpreisBrutto);
      setupPriceField(literpreisNetto);
    }

    private void setupPriceField(TextField field) {
      field.textProperty().addListener((obs, oldVal, newVal) -> {
        if (!newVal.matches("\\d*([.,]\\d{0,2})?")) {
          field.setText(oldVal);
        }
      });
    }
  }