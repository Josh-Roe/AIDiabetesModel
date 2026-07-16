import sys
print("Python executable:", sys.executable)
print("Python version:", sys.version)
print("Arguments received:", sys.argv)

try:
    import tensorflow as tf
    print("TensorFlow version:", tf.__version__)
except ImportError as e:
    print("TensorFlow import error:", e)

try:
    import sklearn
    print("Scikit-learn available")
except ImportError as e:
    print("Scikit-learn import error:", e)

try:
    import pandas as pd
    print("Pandas available")
except ImportError as e:
    print("Pandas import error:", e)

print("Simple test completed successfully!")
