package org.example;

import java.util.Objects;
import java.util.stream.Stream;

public enum Action {
    EXIT(0, false),
    CREATE (1, true),
    UPDATE (2, true),
    DELETE(3,true),
    STATISTBYCOURSE(4, false),
    STATISTBYCITY (5, false),
    SEARCH (6, true),

    ERROR(-1,false);

    private Integer code;
    private boolean requaredData;

    Action(Integer code, boolean requaredData) {
        this.code = code;
        this.requaredData = requaredData;
    }

    public Integer getCode() {
        return code;
    }

    public boolean isRequaredData() {
        return requaredData;
    }

    public static Action fromCode (Integer code) {
        return Stream.of(Action.values())
                .filter(action -> Objects.equals(action.getCode(), code))
                .findFirst()
                .orElseGet(() -> {
                    System.out.println("Неверный код действия " + code);
                return Action.ERROR;
                });
    }
}
