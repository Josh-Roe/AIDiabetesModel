@echo off
echo Testing Python installation...
echo.

python --version
if %errorlevel% neq 0 (
    echo.
    echo Python is not found in PATH.
    echo Please reinstall Python and make sure to check "Add Python to PATH"
    pause
    exit /b 1
)

echo.
echo Python installation verified!
echo.
echo Now setting up virtual environment...

REM Remove old broken environment
if exist myenv (
    echo Removing old broken environment...
    rmdir /s /q myenv
)

REM Create new virtual environment
echo Creating new virtual environment...
python -m venv myenv

REM Activate and install packages
echo.
echo Installing required packages (this may take a few minutes)...
myenv\Scripts\python.exe -m pip install --upgrade pip
myenv\Scripts\python.exe -m pip install tensorflow scikit-learn pandas numpy

echo.
echo Testing the installation...
myenv\Scripts\python.exe -c "import tensorflow as tf; import sklearn; import pandas as pd; print('All packages installed successfully!')"

echo.
echo Setup complete! Your Java application should now work.
pause
