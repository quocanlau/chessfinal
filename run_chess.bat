@echo off
cd /d "C:\Users\My PC\Downloads\13th Chess\Chess13th5"

echo Cleaning...
rmdir /s /q out 2>nul
mkdir out

echo Compiling ALL files...
javac -cp ".;mysql-connector-j-9.5.0.jar" -d out src\main\*.java src\view\*.java src\controller\*.java src\model\*.java src\model\pieces\*.java

echo Running...
java -cp "out;mysql-connector-j-9.5.0.jar" main.Main

pause