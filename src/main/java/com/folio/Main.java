package com.folio;

import ai.onnxruntime.*;

import java.io.InputStream;
import java.nio.FloatBuffer;
import java.util.Collections;

public class Main {
    public static void main(String[] args) throws OrtException {
        float entrada = 48.0f;
        String etiqueta = "NORMAL";
        if (args.length >= 2) {
            entrada = Float.parseFloat(args[0]);
            etiqueta = args[1];
        } else if (args.length == 1) {
            entrada = Float.parseFloat(args[0]);
        }
        String rutaModelo = "modelo_knn.onnx";
        try (OrtEnvironment env = OrtEnvironment.getEnvironment()) {

            // 1. Cargar el modelo desde resources como bytes
            byte[] modelBytes;
            try (InputStream is = Main.class.getClassLoader().getResourceAsStream(rutaModelo)) {
                if (is == null) {
                    throw new RuntimeException("No se encontró el archivo: " + rutaModelo);
                }
                modelBytes = is.readAllBytes();
            }

            // 2. Crear la sesión de predicción
            try (OrtSession session = env.createSession(modelBytes, new OrtSession.SessionOptions())) {

                System.out.println("Modelo cargado correctamente.");
                System.out.println("Entrada: " + entrada + ", Etiqueta: " + etiqueta);

                // --- AJUSTA ESTO SEGÚN TU EXCEL ---
                // El modelo espera: ENTRADA + one-hot de ETIQUETA (CHATARRERO, NORMAL)
                float etiqueta_chatarrero = etiqueta.equals("CHATARRERO") ? 1.0f : 0.0f;
                float etiqueta_normal = etiqueta.equals("NORMAL") ? 1.0f : 0.0f;
                float[] misEntradasExcel = {entrada, etiqueta_chatarrero, etiqueta_normal};
                long[] shape = { 1, 3 }; // 1 fila, 3 columnas

                // Nombre de la entrada (comúnmente "float_input", "input" o "X")
                String nombreEntrada = session.getInputNames().iterator().next();
                // ----------------------------------

                // 3. Crear el Tensor de entrada
                try (OnnxTensor inputTensor = OnnxTensor.createTensor(env, FloatBuffer.wrap(misEntradasExcel), shape)) {

                    // 4. Ejecutar la predicción
                    try (OrtSession.Result results = session
                            .run(Collections.singletonMap(nombreEntrada, inputTensor))) {

                        // 5. Obtener y mostrar el resultado
                        long[] prediccion = (long[]) results.get(0).getValue();
                        System.out.println("La categoría predicha es: " + prediccion[0]);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error ejecutando el modelo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
