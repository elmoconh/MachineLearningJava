# 🧠 Resumen del Módulo de Machine Learning

Este documento resume los componentes y el funcionamiento de la lógica de Machine Learning ubicada en la carpeta `machineLearning`. 🚀

## 📂 Contenido de la Carpeta

- **Entrenamiento3.xlsx**: 📊 Conjunto de datos de entrenamiento en formato Excel. Contiene las columnas `ENTRADA` y `ETIQUETA` como características, y `SALIDA` como la variable objetivo.
- **FolioVer2.ipynb**: 📓 Notebook de Jupyter que contiene todo el ciclo de vida del desarrollo del modelo, incluyendo:
  - Análisis exploratorio de datos (visualización con Seaborn y Matplotlib). 📈
  - Preprocesamiento de datos (codificación One-Hot para etiquetas categóricas y escalamiento de características con `StandardScaler`). ⚙️
  - Entrenamiento de un modelo de clasificación utilizando el algoritmo **K-Nearest Neighbors (KNN)**. 🤖
  - Evaluación de métricas de precisión y optimización del hiperparámetro $k$. ✅
- **modelo_knn.onnx**: 📦 El modelo entrenado exportado al formato estándar **ONNX** para su uso en diferentes plataformas e interoperabilidad.

## 🛠️ Funcionamiento del Modelo

El modelo está diseñado para clasificar entradas basadas en características numéricas y categóricas. Utiliza el algoritmo KNN para predecir un valor de "SALIDA" a partir de una combinación de "ENTRADA" y el tipo de "ETIQUETA" proporcionado. 💡

## ☕ Integración en Java

El modelo exportado se consume en la aplicación a través del servicio:

- **calcularFoliosServices.java**:
  - Utiliza la librería **ONNX Runtime** (`ai.onnxruntime`). 🏗️
  - Carga el archivo `modelo_knn.onnx` como un recurso del sistema (ubicado en `src/main/resources/machineLearning/` para que esté disponible en el classpath). 📁
  - Prepara los tensores de entrada (basados en los datos definidos en el entrenamiento). 🔢
  - Ejecuta la inferencia para obtener la categoría predicha. 🎯
