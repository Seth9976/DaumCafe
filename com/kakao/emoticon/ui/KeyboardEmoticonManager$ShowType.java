package com.kakao.emoticon.ui;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KeyboardEmoticonManager.ShowType extends Enum {
    private static final KeyboardEmoticonManager.ShowType[] $VALUES;
    public static final enum KeyboardEmoticonManager.ShowType ADD_VIEW;
    public static final enum KeyboardEmoticonManager.ShowType DEFAULT;
    public static final enum KeyboardEmoticonManager.ShowType POPUP;

    static {
        KeyboardEmoticonManager.ShowType.DEFAULT = new KeyboardEmoticonManager.ShowType("DEFAULT", 0);
        KeyboardEmoticonManager.ShowType.POPUP = new KeyboardEmoticonManager.ShowType("POPUP", 1);
        KeyboardEmoticonManager.ShowType.ADD_VIEW = new KeyboardEmoticonManager.ShowType("ADD_VIEW", 2);
        KeyboardEmoticonManager.ShowType.$VALUES = new KeyboardEmoticonManager.ShowType[]{KeyboardEmoticonManager.ShowType.DEFAULT, KeyboardEmoticonManager.ShowType.POPUP, KeyboardEmoticonManager.ShowType.ADD_VIEW};
    }

    private KeyboardEmoticonManager.ShowType(String s, int v) {
        super(s, v);
    }

    public static KeyboardEmoticonManager.ShowType valueOf(String s) {
        return (KeyboardEmoticonManager.ShowType)Enum.valueOf(KeyboardEmoticonManager.ShowType.class, s);
    }

    public static KeyboardEmoticonManager.ShowType[] values() {
        return (KeyboardEmoticonManager.ShowType[])KeyboardEmoticonManager.ShowType.$VALUES.clone();
    }
}

