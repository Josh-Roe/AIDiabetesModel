import sys
import os
import warnings
import tensorflow as tf
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import StandardScaler
import pandas as pd
import numpy as np

# Suppress warnings
warnings.filterwarnings('ignore')
os.environ['TF_CPP_MIN_LOG_LEVEL'] = '3'  # Suppress all TensorFlow messages
os.environ['TF_ENABLE_ONEDNN_OPTS'] = '0'

# Load dataset
dataset = pd.read_csv('C:/Users/roejo/OneDrive/Desktop/aifx/src/main/java/org/openjfx/diabetes_prediction.csv')
x = dataset.drop(columns=["diabetes"])
y = dataset["diabetes"]

x_train, x_test, y_train, y_test = train_test_split(x, y, test_size=0.2, random_state=42)
scaler = StandardScaler()
scaler.fit(x_train)

# Load model as SavedModel
model = tf.saved_model.load('C:/Users/roejo/OneDrive/Desktop/aifx/src/main/java/org/openjfx/diabetes_model')

def predict_from_user_input(scaler, model, feature_names):
    #user_values = [0, 20, 0, 0, 0, 24.91, 123, 91, 32]
    user_values = sys.argv
    user_values.remove(user_values[0])
    user_values = list(map(float, user_values))

    expected_features = 9
    if len(user_values) != expected_features:
        raise ValueError(f"Expected {expected_features} features, but got {len(user_values)}")

    # Create a DataFrame with proper feature names to avoid the warning
    user_df = pd.DataFrame([user_values], columns=feature_names)
    user_values_scaled = scaler.transform(user_df)
    
    # Convert user_values_scaled to tf.float32
    user_values_scaled = tf.convert_to_tensor(user_values_scaled, dtype=tf.float32)
    
    # Make predictions
    predictions = model(user_values_scaled)
    
    # Handling predictions based on its type
    if isinstance(predictions, dict):
        # If predictions is a dictionary, assume it has named outputs
        output_name = 'dense_2'  # Adjust according to your model's output name
        if output_name in predictions:
            predictions = predictions[output_name]
        else:
            raise KeyError(f"Output '{output_name}' not found in predictions dictionary.")
    elif isinstance(predictions, tf.Tensor):
        # If predictions is a tensor, access its values accordingly
        predictions = predictions.numpy()
    else:
        raise TypeError(f"Unsupported predictions type: {type(predictions)}")

    # Print the prediction value directly
    print(predictions[0].item())

predict_from_user_input(scaler, model, x.columns)
