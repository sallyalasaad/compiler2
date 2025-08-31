package CodeGen;

import AST.Program;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CodeGenerator {
    private Program root;
    private File outputFolder;

    public CodeGenerator(Program root, File outputFolder) {
        this.root = root;
        this.outputFolder = outputFolder;
    }

    public void generateFiles(String inputFileName) {
        try {
            String code = root.generate();

            String baseName = inputFileName.contains(".")
                    ? inputFileName.substring(0, inputFileName.lastIndexOf('.'))
                    : inputFileName;
            File outputFile = new File(outputFolder, baseName + ".html");

            FileWriter fw = new FileWriter(outputFile);
            fw.write(code);
            fw.close();

            System.out.println("✅ HTML File generated: " + outputFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void generateJsFile(String inputFileName) {
        try {
            String code = root.generateJs();

            String baseName = inputFileName.contains(".")
                    ? inputFileName.substring(0, inputFileName.lastIndexOf('.'))
                    : inputFileName;
            File outputFile = new File(outputFolder, baseName + ".js");

            FileWriter fw = new FileWriter(outputFile);
            fw.write(code);
            fw.close();

            System.out.println("✅ JS File generated: " + outputFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void generateCssFile(String inputFileName) {
        try {
            String code = root.generateCss();

            String baseName = inputFileName.contains(".")
                    ? inputFileName.substring(0, inputFileName.lastIndexOf('.'))
                    : inputFileName;
            File outputFile = new File(outputFolder, baseName + ".css");

            FileWriter fw = new FileWriter(outputFile);
            fw.write(code);
            fw.close();

            System.out.println("✅ CSS File generated: " + outputFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
