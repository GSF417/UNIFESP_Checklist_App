package br.unifesp.gsferreira16.classmenumanager;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ClassMenu {

    private String name, code;
    private String[] preReq; //Store preReqs from their codes
    private int totalTime;
    private int theoryTime;
    private int practicalTime;
    private int extensionTime;

    public ClassMenu() {}

    public ClassMenu(String name,
                     String code,
                     String[] preReq,
                     int totalTime,
                     int theoryTime,
                     int practicalTime,
                     int extensionTime) {
        this.name = name;
        this.code = code;
        this.preReq = preReq;
        this.totalTime = totalTime;
        this.theoryTime = theoryTime;
        this.practicalTime = practicalTime;
        this.extensionTime = extensionTime;
    }

    @JsonSetter("name")
    public void setName(String name) {
        this.name = name;
    }

    @JsonSetter("code")
    public void setCode(String code) {
        this.code = code.trim();
    }

    @JsonSetter("prereqs")
    public void setPreReq(String preReq) {
        String[] split = preReq.split("[\\[,\\]]");
        for (int i = 0; i < split.length; i++) {
            split[i] = split[i].trim();
        }
        if (split.length <= 1) {
            this.preReq = new String[0];
            return;
        }
        this.preReq = new String[split.length - 1];
        System.arraycopy(split, 1, this.preReq, 0, split.length - 1);
    }

    @JsonSetter("total time")
    public void setTotalTime(int totalTime) {
        this.totalTime = totalTime;
    }

    @JsonSetter("theory time")
    public void setTheoryTime(int theoryTime) {
        this.theoryTime = theoryTime;
    }

    @JsonSetter("practical time")
    public void setPracticalTime(int practicalTime) {
        this.practicalTime = practicalTime;
    }

    @JsonSetter("extension time")
    public void setExtensionTime(int extensionTime) {
        this.extensionTime = extensionTime;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public int preReqCount() {
        return preReq.length;
    }

    public String[] getPreReqs() {
        return preReq;
    }

    public String preReqsToString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < preReq.length; i++) {
            String string = preReq[i];
            if (i >= 1) stringBuilder.append(", ");
            stringBuilder.append(string);
        }
        return stringBuilder.toString();
    }

    public int getTotalTime() {
        return totalTime;
    }

    public int getExtensionTime() {
        return extensionTime;
    }

    public String toString() {
        StringBuilder stringToReturn = new StringBuilder();
        stringToReturn.append("Nome: ").append(name).append("; Código: ").append(code).append("; Pré-requisitos: ");
        for (String s: preReq) {
            stringToReturn.append(s);
        }
        stringToReturn.append("; Carga horária total: ").append(totalTime);
        stringToReturn.append("; Carga horária teórica: ").append(theoryTime);
        stringToReturn.append("; Carga horária prática: ").append(practicalTime);
        stringToReturn.append("; Carga horária extensionista: ").append(extensionTime);
        return stringToReturn.toString();
    }

    @JsonValue
    public Map<String, String> toJSON() {
        Map<String, String> values = new HashMap<>();
        values.put("name", name);
        values.put("code", code);
        values.put("prereqs", Arrays.toString(preReq));
        values.put("total time", totalTime + "");
        values.put("theory time", theoryTime + "");
        values.put("practical time", practicalTime + "");
        values.put("extension time", extensionTime + "");
        return values;
    }

    public int getTheoryTime() {
        return theoryTime;
    }

    public int getPracticalTime() {
        return practicalTime;
    }
}
