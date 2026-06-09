@echo off

if not exist bin mkdir bin

javac -d bin ^
src\Main.java ^
src\game\GamePanel.java ^
src\game\Player.java ^
src\game\Item.java ^
src\game\GameMap.java ^
src\inventory\Inventory.java ^
src\tsp\TSP.java ^
src\pathfinding\BFS.java ^
src\ui\Window.java

java -cp bin Main

pause