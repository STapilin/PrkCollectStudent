package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StudentStorage {
    private Map<Long, Student> studentStorageMap = new HashMap<> ();
    private SurnameStorage studentSurnameStorage = new SurnameStorage();



    private Long currentId = 0L;

    public Long createStudent (Student student) {
        Long nextId = getNextId();
        studentStorageMap.put(nextId, student);
        studentSurnameStorage.studentCreated(nextId, student.getSurname());
        System.out.println("Cтудент с идентификатором " + nextId + " добавлен!");
        return nextId;
    }

    public boolean updateStudent (Long id, Student student) {
        if (!studentStorageMap.containsKey(id)) {
            return false;
        } else {
            String newSurname = student.getSurname();
            String oldSurname = studentStorageMap.get(id).getSurname();
            studentSurnameStorage.studentUpdated(id, oldSurname, newSurname);
            studentStorageMap.put(id, student);
            System.out.println("Данные о студенте с идентификатором " + id + " изменены!");
            return true;
        }
    }

    public boolean deleteStudent (Long id) {
        Student removed = studentStorageMap.remove(id);
        if (removed != null) {
            String surname = removed.getSurname();
            studentSurnameStorage.studentDeleted(id, surname);
        }
        System.out.println("Студент с идентификатором " + id + (removed == null ? " не существует и не" : removed) + " удален!");
            return removed != null;
    }

    public void search(String surname1, String surname2) {
        Set<Long> students = studentSurnameStorage.getStudentSurnamesLess(surname1, surname2);

        for (Long studentId : students) {
            Student student = studentStorageMap.get(studentId);
            System.out.println(student);
        }

    }

    private Long getNextId () {
       return ++currentId;
    }

    public void printAll() {
        System.out.println(studentStorageMap);
    }
    public void printMap(Map<String, Long> data) {
        data.entrySet().stream().forEach(e ->{
            System.out.println(e.getKey() + " - " + e.getValue());
        });
    }

    public Map<String, Long> getCountByCource () {
        /*Map<String, Long> res = new HashMap<>();
        for (Student student : studentStorageMap.values()) {
            String key = student.getCource();
            Long count = res.getOrDefault(key, 0L);
            count++;
            res.put(key, count);
        }
        return res;*/

        Map<String, Long> res = studentStorageMap.values().stream()
                .collect(Collectors.toMap(
                student -> student.getCource(),
                student -> 1L,
                        (count1, count2) ->count1 + count2
                ));
        return res;
    }

    //задание 2. Статистика по городам
    public Map<String, Long> getCountByCity () {

        Map<String, Long> res = studentStorageMap.values().stream()
                .collect(Collectors.toMap(
                        student -> student.getCity(),
                        student -> 1L,
                        (count1, count2) ->count1 + count2
                ));
        return res;
    }
}
