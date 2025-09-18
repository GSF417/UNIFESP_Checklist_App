package br.unifesp.gsferreira16.classmenumanager;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Paths;
import java.util.*;

public class ClassMenuManager {

    private static final Map<String, ClassMenu> classMenuMap = new HashMap<String, ClassMenu>();
    private static final Map<String, List<String>> classLinking = new HashMap<>();

    public static void addClassMenu(ClassMenu classMenu) {
        if (classMenuMap.get(classMenu.getCode()) != null) {
            return;
        }
        classMenuMap.put(classMenu.getCode(), classMenu);
    }

    private static ClassMenu getClassMenuFromJSON(String code) {
        code = code.trim();
        ClassMenu classMenu = null;
        //System.out.println("Searching for ClassMenu of code: "+code);
        File jsonFile = FileSystems.getDefault().getPath("res", "UC_JSON", code+".json").toFile();
        if (!jsonFile.exists()) {
            //System.out.println("JSON not found for code: "+code+" at path "+jsonFile.toString());
            return null;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            classMenu = objectMapper.readerFor(ClassMenu.class).readValue(jsonFile);
        } catch (IOException e) {
            //System.out.println("[ERROR: Could not read ClassMenu of code: "+code+"]");
            return null;
        }
        return classMenu;
    }

    private static ClassMenu getLinkedClass(String code) {
        List<String> linkedClasses = getLinkForCode(code);
        if (linkedClasses == null) {
            return null;
        }
        ClassMenu classMenu = null;
        for (String s: linkedClasses) {
            classMenu = classMenuMap.get(s);
            if (classMenu == null) {
                classMenu = getClassMenuFromJSON(s);
            }
            if (classMenu != null) {
                return classMenu;
            }
        }
        return classMenu;
    }

    public static ClassMenu getClassMenu(String code) {
        ClassMenu classMenu = classMenuMap.get(code);
        if (classMenu == null) {
            classMenu = getLinkedClass(code);
        }
        if (classMenu == null) {
            if ((classMenu = getClassMenuFromJSON(code)) == null) {
                System.out.println(code);
                classMenuMap.put(code, classMenu);
            }
        }
        return classMenu;
    }

    public static List<String> getLinkForCode(String code) {
        return classLinking.get(code);
    }

    public static void setupLinksFromFile(String filePath) {
        try {
            Scanner scanner = new Scanner(Paths.get(filePath));
            while (scanner.hasNextLine()) {
                Scanner lineScanner = new Scanner(scanner.nextLine());
                lineScanner.useDelimiter("=");
                String source = lineScanner.next();
                String target = lineScanner.next();
                addClassLink(source, target);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void addClassLink(String source, String target) {
        List<String> sourceList;
        List<String> targetList;
        if (classLinking.get(source) == null) {
            sourceList = new ArrayList<String>();
            classLinking.put(source, sourceList);
        }
        else {
            sourceList = classLinking.get(source);
        }
        if (classLinking.get(target) == null) {
            targetList = new ArrayList<String>();
            classLinking.put(target, targetList);
        }
        else {
            targetList = classLinking.get(target);
        }
        sourceList.add(target);
        targetList.add(source);
    }

    public static String classMenusToString() {
        StringBuilder stringToReturn = new StringBuilder();
        Set<Map.Entry<String, ClassMenu>> classMenus = classMenuMap.entrySet();
        for (Map.Entry<String, ClassMenu> c: classMenus) {
            stringToReturn.append(c.toString()).append("\n");
        }
        return stringToReturn.toString();
    }

}
