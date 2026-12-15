package com.example.calculadora;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.Map;

/** Interfaz gráfica de la calculadora. */
public class App extends Application {

    private static final String[][] TECLAS = {
            {"C", "⌫", "%", "÷"},
            {"7", "8", "9", "×"},
            {"4", "5", "6", "−"},
            {"1", "2", "3", "+"},
            {"±", "0", ".", "="}
    };


    private static final Map<String, String> IDS = Map.ofEntries(
            Map.entry(".", "punto"), Map.entry("+", "suma"), Map.entry("−", "resta"),
            Map.entry("×", "multiplicacion"), Map.entry("÷", "division"),
            Map.entry("=", "igual"), Map.entry("C", "limpiar"), Map.entry("⌫", "borrar"),
            Map.entry("±", "signo"), Map.entry("%", "porcentaje"));

    private final Calculadora calc = new Calculadora();
    private final Label lblExpresion = new Label();
    private final Label lblDisplay = new Label("0");

    @Override
    public void start(Stage stage) {
        stage.setTitle("Calculadora");
        stage.setScene(crearEscena());
        stage.setMinWidth(300);
        stage.setMinHeight(480);
        stage.show();
    }

    public static Scene crearEscena() {
        return new App().construir();
    }

    private Scene construir() {
        lblExpresion.getStyleClass().add("expresion");
        lblDisplay.getStyleClass().add("display");
        lblDisplay.setId("display");
        lblExpresion.setId("expresion");

        VBox pantalla = new VBox(2, lblExpresion, lblDisplay);
        pantalla.setAlignment(Pos.BOTTOM_RIGHT);
        pantalla.setPadding(new Insets(10, 8, 10, 8));
        pantalla.setMinHeight(110);
        pantalla.getStyleClass().add("pantalla");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        for (int c = 0; c < 4; c++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setPercentWidth(25);
            grid.getColumnConstraints().add(cc);
        }
        for (int f = 0; f < TECLAS.length; f++) {
            RowConstraints rc = new RowConstraints();
            rc.setPercentHeight(100.0 / TECLAS.length);
            grid.getRowConstraints().add(rc);
            for (int c = 0; c < 4; c++) {
                grid.add(crearBoton(TECLAS[f][c]), c, f);
            }
        }
        VBox.setVgrow(grid, Priority.ALWAYS);

        VBox raiz = new VBox(12, pantalla, grid);
        raiz.setPadding(new Insets(16));
        raiz.getStyleClass().add("raiz");
        raiz.setPrefSize(340, 520);

        Scene escena = new Scene(raiz);
        escena.getStylesheets().add(App.class.getResource("/estilos.css").toExternalForm());
        configurarTeclado(escena);
        actualizar();
        return escena;
    }

    private Button crearBoton(String texto) {
        Button b = new Button(texto);
        b.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        b.setFocusTraversable(false);
        b.setId("btn-" + IDS.getOrDefault(texto, texto));
        b.getStyleClass().add(switch (texto) {
            case "+", "−", "×", "÷" -> "operador";
            case "=" -> "igual";
            case "C", "⌫", "%", "±" -> "funcion";
            default -> "digito";
        });
        b.setOnAction(e -> pulsar(texto));
        return b;
    }

    private void pulsar(String tecla) {
        switch (tecla) {
            case "." -> calc.punto();
            case "+", "−", "×", "÷" -> calc.operador(tecla.charAt(0));
            case "=" -> calc.igual();
            case "C" -> calc.limpiar();
            case "⌫" -> calc.borrar();
            case "±" -> calc.negar();
            case "%" -> calc.porcentaje();
            default -> calc.digito(tecla.charAt(0));
        }
        actualizar();
    }

    private void actualizar() {
        String texto = calc.getDisplay();
        lblDisplay.setText(texto);
        lblExpresion.setText(calc.getExpresion());
        // reduce la fuente cuando el número es largo
        double tam = Math.max(24, 46 - Math.max(0, texto.length() - 9) * 2.5);
        lblDisplay.setFont(Font.font(tam));
    }

    private void configurarTeclado(Scene escena) {
        escena.setOnKeyTyped(e -> {
            String c = e.getCharacter();
            if (c.isEmpty()) return;
            switch (c.charAt(0)) {
                case '*' -> pulsar("×");
                case '/' -> pulsar("÷");
                case '-' -> pulsar("−");
                case ',' -> pulsar(".");
                case '+', '.', '%', '=' -> pulsar(c);
                default -> { if (Character.isDigit(c.charAt(0)) && c.charAt(0) < 128) pulsar(c); }
            }
        });
        escena.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) pulsar("=");
            else if (e.getCode() == KeyCode.BACK_SPACE) pulsar("⌫");
            else if (e.getCode() == KeyCode.ESCAPE || e.getCode() == KeyCode.DELETE) pulsar("C");
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}
