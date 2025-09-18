package br.unifesp.gsferreira16.complementaryhours;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ComplementaryHours {

    private final Map<String, Integer> hoursMaxLimit = new HashMap<String, Integer>();
    private final Map<String, Integer> hoursCertificateCap = new HashMap<String, Integer>();
    private final Map<String, Integer> semesterGap = new HashMap<>();

    public ComplementaryHours() {}

    public void putHoursType(String key, int limit, int certificateCap, int semesterLimit) {
        hoursMaxLimit.put(key, limit);
        hoursCertificateCap.put(key, certificateCap);
        semesterGap.put(key, semesterLimit);
    }

    public int getLimitForType(String type) {
        return hoursMaxLimit.get(type);
    }

    public int getCertificateCapForType(String type) {
        return hoursCertificateCap.get(type);
    }

    public int getSemesterGapForType(String type) {
        return semesterGap.get(type);
    }

    public Set<String> getKeys() {
        return hoursMaxLimit.keySet();
    }

    public int checkLimitForType(String type, int hoursAmount, int storedCurrent) {
        if (hoursCertificateCap.get(type) == -1) {
            return Math.min(hoursMaxLimit.get(type), storedCurrent + hoursAmount);
        }
        int hoursToAdd = Math.min(hoursCertificateCap.get(type), hoursAmount);
        hoursToAdd = Math.min(hoursMaxLimit.get(type), storedCurrent+hoursToAdd);
        return hoursToAdd;
    }

}
