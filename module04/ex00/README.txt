To make a package do:
(from the ImageToChar directory)
1. Make a folder for target
mkdir target

2. Run compiler with target attribute
javac -d target src/java/fr/_42/printer/app/Program.java src/java/fr/_42/printer/app/ArgumentParser.java src/java/fr/_42/printer/logic/Converter.java

3. Run application with source path
java -cp target fr._42.printer.app.Program  --whiteColor=. --blackColor=0 --imagePath=/home/mohtakra/Desktop/it.bmp

Args : 
    --whiteColor : represent the char that will replace white pixels
    --blackColor : represent the char that will replace black pixels
    --imagePath  : represent the absolute path to the image you want to convert