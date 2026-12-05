@echo off
chcp 65001 >nul
setlocal
cd /d "%~dp0"

set "PY_CMD="
where python >nul 2>nul && set "PY_CMD=python"
if not defined PY_CMD (
    where py >nul 2>nul && set "PY_CMD=py -3"
)

if not defined PY_CMD (
    echo [UEG-UI] 未检测到 Python 3，请先安装 Python 3.10+ 并加入 PATH。
    pause
    exit /b 1
)

%PY_CMD% -c "import PIL" >nul 2>nul
if errorlevel 1 (
    echo [UEG-UI] 未检测到 Pillow 图像库，请先执行:
    echo     %PY_CMD% -m pip install pillow
    pause
    exit /b 1
)

echo [UEG-UI] 启动流浪地球风格 UI 可视化工作台 (http://127.0.0.1:8765) ...
%PY_CMD% server.py --port 8765
pause
