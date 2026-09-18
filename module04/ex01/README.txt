To make a package you need to:
1. enter the ImageToChar directory

2. remove the target if already existed
rm -rf target

3. Run compiler with target attribute
javac -d target src/java/fr/_42/printer/app/Program.java src/java/fr/_42/printer/app/ArgumentParser.java src/java/fr/_42/printer/logic/Converter.java


4. Copy resources
cp -R ./src/resources ./target/

5. Make jar
jar cvmf src/manifest.txt target/images-to-chars-printer.jar -C target .

6. Run application with jar
java -jar target/images-to-chars-printer.jar --whiteColor=. --blackColor=0

Args :
    --whiteColor : represent the char that will replace white pixels
    --blackColor : represent the char that will replace black pixels
