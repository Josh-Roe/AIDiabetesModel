@echo off
echo Setting up Python environment for AI Diabetes Detector...

REM Check if Python is installed
python --version >nul 2>&1
if %errorlevel% neq 0 (
    echo Python is not installed or not in PATH.
    echo Please install Python from https://python.org/downloads/
    echo Make sure to check "Add Python to PATH" during installation.
    pause
    exit /b 1
)

REM Remove old broken environment
if exist myenv (
    echo Removing old broken environment...
    rmdir /s /q myenv
)

REM Create new virtual environment
echo Creating new virtual environment...
python -m venv myenv

REM Activate and install packages
echo Installing required packages...
myenv\Scripts\pip install tensorflow scikit-learn pandas numpy

echo Setup complete! Your Java application should now work.
pause
