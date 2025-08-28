package com.kakao.emoticon.model;

import B6.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DrawType extends Enum {
    private static final DrawType[] $VALUES;
    public static final enum DrawType EMOTICON;
    public static final enum DrawType ICON_OFF;
    public static final enum DrawType ICON_ON;
    public static final enum DrawType THUMB;
    public static final enum DrawType TITLE;
    private int placeHolder;

    static {
        DrawType.THUMB = new DrawType("THUMB", 0, d.emoticon_not_found_padding);
        DrawType.EMOTICON = new DrawType("EMOTICON", 1);
        DrawType.TITLE = new DrawType("TITLE", 2);
        DrawType.ICON_ON = new DrawType("ICON_ON", 3, -1);
        DrawType.ICON_OFF = new DrawType("ICON_OFF", 4, -1);
        DrawType.$VALUES = new DrawType[]{DrawType.THUMB, DrawType.EMOTICON, DrawType.TITLE, DrawType.ICON_ON, DrawType.ICON_OFF};
    }

    private DrawType(String s, int v) {
        super(s, v);
        this.placeHolder = d.emoticon_not_found;
    }

    private DrawType(String s, int v, int v1) {
        super(s, v);
        this.placeHolder = v1;
    }

    public int getPlaceHolder() {
        return this.placeHolder;
    }

    public static DrawType valueOf(String s) {
        return (DrawType)Enum.valueOf(DrawType.class, s);
    }

    public static DrawType[] values() {
        return (DrawType[])DrawType.$VALUES.clone();
    }
}

