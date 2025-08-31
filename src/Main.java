import java.io.*;
import java.util.*;

import Antlr.Filelexer;
import Antlr.Fileparser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import AST.*; // كل كلاس AST لازم يكون فيه generate()
import CodeGen.CodeGenerator; // الكلاس يلي أضفناه للتوليد

public class Main {
    public static void main(String[] args) throws IOException {
        File folder = new File("D:\\three\\compiler2\\src\\Test");
        File[] files = folder.listFiles();

        if (files == null || files.length == 0) {
            System.out.println("⚠️ No test files found.");
            return;
        }

        File outputFolder = new File("D:\\three\\compiler2\\output");
        if (!outputFolder.exists()) {
            outputFolder.mkdirs();
        }

        for (File file : files) {
            if (!file.isFile()) continue;

            System.out.println("\n🔍 Analyzing File: " + file.getName());


            CharStream cs = CharStreams.fromFileName(file.getPath());
            Filelexer lexer = new Filelexer(cs);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            Fileparser parser = new Fileparser(tokens);


            ParseTree tree = parser.program();
            System.out.println("=== Parse Tree ===");
            System.out.println(tree.toStringTree(parser));


            Set<String> identifiers = new HashSet<>();
            DeclarationCollector collector = new DeclarationCollector(identifiers);
            collector.visit(tree);


            Visitor visitor = new Visitor(identifiers);
            Object result = visitor.visit(tree);

            if (result instanceof Program program) {
                System.out.println("=== AST ===");
                System.out.println(program);


                for (String error : visitor.getSemanticErrors()) {
                    System.out.println("Semantic Error: " + error);
                }
                visitor.getSemanticErrorReporter().printErrors();


                CodeGenerator generator = new CodeGenerator(program, outputFolder);
                generator.generateFiles(file.getName());
                generator.generateJsFile(file.getName());
                generator.generateCssFile(file.getName());

                            System.out.println("Identifiers found:");
            for (String id : identifiers) {
                System.out.println(id);
            }

                visitor.getCssPropertySymbolTable().printSymbolTable();
        }
    }
}}
