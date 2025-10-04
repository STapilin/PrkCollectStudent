package org.example;

import java.util.Map;

public class CommandHandler {

    private StudentStorage studentStorage = new StudentStorage();

    public void processCommand (Command command) {
        Action action = command.getAction();
        switch (action) {
            case CREATE -> {
                processCreateCommand(command);
                break;
            }
            case UPDATE -> {
                processUpdateCommand(command);
                break;
            }
            case DELETE -> {
                processDeleteCommand(command);
                break;
            }
            case STATISTBYCOURSE -> {
                processStatByCourceCommand(command);
                break;
            }
            case STATISTBYCITY -> {
                processStatByCityCommand(command);
                break;
            }

            case SEARCH -> {
                processSearchCommand(command);
                break;
            }
            default -> {
                System.out.println("действие " + action + "не поддерживается");
            }
        }
        //System.out.println("Обработка команды" + command.getAction().name() +
               // "данные " + command.getData());
    }

    private void processSearchCommand(Command command) {
        String data = command.getData();
        String[] dataarray = data.split(",");

        String surname1 = (dataarray[0]);
        if (surname1.equals("") || surname1.equals(" ")) {
            surname1 = "А";
        }

        String surname2 = "Я";

        switch (dataarray.length) {
            case 1:
                if (!surname1.equals("А") && data.indexOf(",") == -1) {
                         surname2 = surname1;
                }
                break;
            case 2:
                surname2 = (dataarray[1]);
                break;
        }

        /*System.out.println("Surname1= " + surname1);
        System.out.println("Surname2= " + surname2);*/
        studentStorage.search(surname1, surname2);
    }

    private void processStatByCourceCommand(Command command) {
        Map<String, Long> data = studentStorage.getCountByCource();
        studentStorage.printMap(data);
    }

    //задание 2. Статистика по городам
    private void processStatByCityCommand(Command command) {
        Map<String, Long> data = studentStorage.getCountByCity();
        studentStorage.printMap(data);
    }

    private void processCreateCommand (Command command) {
        String data = command.getData();
        String[] dataarray = data.split(",");

        Student student = new Student();
        student.setSurname(dataarray[0]);
        student.setName(dataarray[1]);
        student.setCource(dataarray[2]);
        student.setCity(dataarray[3]);
        student.setAge(Integer.valueOf(dataarray[4]));

        studentStorage.createStudent(student);
        studentStorage.printAll();
    }

    public void processUpdateCommand (Command command) {
        String data = command.getData();
        String[] dataarray = data.split(",");

        Long id = Long.valueOf(dataarray[0]);

        Student student = new Student();
        student.setSurname(dataarray[1]);
        student.setName(dataarray[2]);
        student.setCource(dataarray[3]);
        student.setCity(dataarray[4]);
        student.setAge(Integer.valueOf(dataarray[5]));

        studentStorage.updateStudent(id, student);
        studentStorage.printAll();
    }

    public void processDeleteCommand (Command command) {
        String data = command.getData();
        Long id = Long.valueOf(data);
        studentStorage.deleteStudent(id);
        studentStorage.printAll();
    }
}
