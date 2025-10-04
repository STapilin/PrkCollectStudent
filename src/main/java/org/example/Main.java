package org.example;

import javax.annotation.processing.SupportedOptions;
import java.util.Scanner;
import java.util.regex.Matcher;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static CommandHandler COMMAND_HANDLER = new CommandHandler();
    private static String regexCreate = "[а-яА-Я]+,[а-яА-Я]+,[а-яА-Я]+,[а-яА-Я]+,\\d{2}";
    private static String regexUpdate = "\\d+,[а-яА-Я]+,[а-яА-Я]+,[а-яА-Я]+,[а-яА-Я]+,\\d{2}";
    private static String regexSearch = "[а-яА-Я\s]+||,[а-яА-Я\s]+||[а-яА-Я\s]+,[а-яА-Я\s]+||[а-яА-Я\s]+,";
    private static String regex;

    public static void main(String[] args) {
        while (true) {
            menuItem();
            Command command = readCommand();
            if (command.getAction() == Action.EXIT) {
                return;
            } else if (command.getAction() == Action.ERROR) {
                continue;
            } else {
                COMMAND_HANDLER.processCommand(command);
            }

        }

    }

    private static Command readCommand() {
        Scanner scan = new Scanner(System.in);

        try {
            String code = scan.nextLine();
            Integer actionCode = Integer.valueOf(code);
            Action action = Action.fromCode(actionCode);

                //задание 1 проверка ввода данных
                if (action.isRequaredData()) {
                    switch (action) {
                        case CREATE -> {
                            System.out.println("Введите данные через запятую без пробелов:\n Фамилия,Имя,Курс,Город,Возраст");
                            regex = regexCreate;
                            break;
                        }
                        case UPDATE -> {
                            System.out.println("Введите данные через запятую без пробелов:\n ID, Фамилия,Имя,Курс,Город,Возраст");
                            regex = regexUpdate;
                            break;
                        }
                        case SEARCH -> {
                            System.out.println("Введите: " +
                                    "\n\"фамилию\" - для поиска студента " +
                                    "\n\",фамилию\" - для вывода студентов с начала списка до указанной фамилии " +
                                    "\n\"фамилию,фамилию\" - для вывода студентов в указанном диапазоне фамилий " +
                                    "\n\"фамилию,\" - для вывода студентов от указанной фамилии до конца списка " +
                                    "\n\"Enter\" - для вывода всего списка студентов");
                            regex = regexSearch;
                            break;
                        }
                        case DELETE -> {
                            System.out.println("Введите ID для удаления");
                            regex = "\\d+";
                            break;
                        }
                    }

                    String data = scan.nextLine();

                    if (data.matches(regex)) {
                        return new Command(action, data);
                    } else {
                        System.out.println("Ошибка!\nДанные: \"" + data + "\" не соответствуют формату ввода!");
                        return new Command(Action.ERROR);
                    }

                } else {
                    return new Command(action);
                }

        } catch (Exception ex) {
            System.out.println("Проблема обработки ввода команды ");
            return new Command(Action.ERROR);
        }
    }

    private static void menuItem() {
        System.out.println("------------------------------------------------------------------------------------------------------");
        System.out.println("1.Добавить\t2.Обновить\t3.Удалить\t4.Статистика по курсам\t5.Статистика по городам\t6.Поиск\t 0.Выход");
        System.out.println("-------------------------------------------------------------------------------------------------------");
    }
}