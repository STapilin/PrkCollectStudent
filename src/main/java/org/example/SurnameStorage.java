package org.example;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class SurnameStorage {
    private TreeMap<String, Set<Long>> surnamesTreeMap = new TreeMap<>();

    public void studentCreated(Long id, String surname) {
        Set<Long> existingIds = surnamesTreeMap.getOrDefault(surname, new HashSet<>());
        existingIds.add(id);
        surnamesTreeMap.put(String.valueOf(surname), existingIds);
    }

    public void studentDeleted (Long id, String surname) {
        surnamesTreeMap.get(surname).remove(id);
    }

    public void studentUpdated(Long id, String oldSurname, String newSurname) {
        studentDeleted(id, oldSurname);
        studentCreated(id, newSurname);
    }

    /*public Set <Long> getStudentSurnamesLess(String surname) {
        Set<Long> res = surnamesTreeMap.headMap(surname, true)
                .values()
                .stream()
                .flatMap(longs -> longs.stream())
                .collect(Collectors.toSet());
        return res;
    }*/

    public Set <Long> getStudentSurnamesLess(String surname1, String surname2) {

        /*    Set<Long> res = surnamesTreeMap.headMap(surname, true)
                    .values()
                    .stream()
                    .flatMap(longs -> longs.stream())
                    .collect(Collectors.toSet());
            return res;*/

        Set<Long> res = surnamesTreeMap.subMap(surname1, true, surname2, true)
                .values()
                .stream()
                .flatMap(longs -> longs.stream())
                .collect(Collectors.toSet());

        System.out.println(res);
        return res;
    }

}
