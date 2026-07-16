import os
import sys

# Suppress TensorFlow warnings
os.environ['TF_CPP_MIN_LOG_LEVEL'] = '1'
os.environ['TF_ENABLE_ONEDNN_OPTS'] = '0'

import tensorflow as tf
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import StandardScaler
import pandas as pd

print("All packages loaded successfully!")
print("TensorFlow version:", tf.__version__)

# Test with sample data (similar to your test.py)
try:
    # Test if dataset file exists
    dataset_path = 'C:/Users/roejo/OneDrive/Desktop/aifx/src/main/java/org/openjfx/diabetes_prediction.csv'
    if os.path.exists(dataset_path):
        print("✅ Dataset file found")
        dataset = pd.read_csv(dataset_path)
        print("✅ Dataset loaded successfully")
        print("Dataset shape:", dataset.shape)
    else:
        print("❌ Dataset file not found at:", dataset_path)
        
    # Test if model exists
    model_path = 'C:/Users/roejo/OneDrive/Desktop/aifx/src/main/java/org/openjfx/diabetes_model'
    if os.path.exists(model_path):
        print("✅ Model directory found")
        # Try to load the model
        model = tf.saved_model.load(model_path)
        print("✅ Model loaded successfully")
    else:
        print("❌ Model directory not found at:", model_path)
        
except Exception as e:
    print("❌ Error:", str(e))

print("\nEnvironment test completed!")
