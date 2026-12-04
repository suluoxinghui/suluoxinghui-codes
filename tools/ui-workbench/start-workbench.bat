@echo off
chcp 65001 >nul
cd /d "%~dp0"
echo [UEG-UI] 启动流浪地球风格 UI 工作台...
python server.py --port 8765
pause
