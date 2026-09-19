To make a package you need to:
1. enter the ImageToChar directory

2. remove the target if already existed
rm -rf target

3. Run compiler with target attribute
javac -d target -cp lib/JCDP-4.0.2.jar:lib/jcommander-1.82.jar src/java/fr/_42/printer/app/Program.java src/java/fr/_42/printer/logic/Converter.java


4. Copy resources
cp -R ./src/resources ./target/

5. extract JColor and jcommander into the target folder
jar xf lib/JCDP-4.0.2.jar -C target
jar xf lib/jcommander-1.82.jar -C target

6. Make jar
jar cvmf src/manifest.txt target/images-to-chars-printer.jar -C target .

7. Run application with jar
java -jar target/images-to-chars-printer.jar --white=RED --black=BLUE

Args :
    --white : represent the char that will replace white pixels
    --black : represent the char that will replace black pixels


