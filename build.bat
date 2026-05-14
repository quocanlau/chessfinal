@echo off
echo Compiling Chess Game...
javac --release 21 -d bin src/main/*.java src/view/*.java src/controller/*.java src/model/*.java src/model/pieces/*.java
echo Compilation complete!
