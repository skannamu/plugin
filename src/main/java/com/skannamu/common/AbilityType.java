package com.skannamu.common;

public enum AbilityType {
    WOOL("양털뿌리기"),
    TIMESTOP("시간정지"),
    DEBUFF_NULL("디버프무효"),
    LOOK_DOWN("시선바닥고정"),
    TRAP("덫 설치");

    private final String display;

    AbilityType(String display) {
        this.display = display;
    }

    public String display() {
        return display;
    }
}
