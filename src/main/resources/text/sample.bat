@echo off
title System Info and Backup Script

:: 1. Set variables
set "source_dir=%USERPROFILE%\Documents"
set "backup_dir=C:\Backup"

:: 2. Display messages and get user input
echo Welcome, %USERNAME%!
set /p choice="Do you want to run a quick backup of your Documents? (Y/N): "

:: 3. Conditional logic
if /i "%choice%"=="Y" (
    echo Creating backup folder if it doesn't exist...
    if not exist "%backup_dir%" mkdir "%backup_dir%"
    
    echo Copying files...
    xcopy "%source_dir%\*" "%backup_dir%\" /E /I /Y
    echo Backup complete!
) else (
    echo Backup skipped.
)

:: 4. Keep the window open until a key is pressed
pause
