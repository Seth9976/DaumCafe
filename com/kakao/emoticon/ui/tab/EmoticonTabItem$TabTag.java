package com.kakao.emoticon.ui.tab;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class EmoticonTabItem.TabTag extends Enum {
    private static final EmoticonTabItem.TabTag[] $VALUES;
    public static final enum EmoticonTabItem.TabTag DOWNLOADABLE_EMOTICON;
    public static final enum EmoticonTabItem.TabTag EMOTICON;
    public static final enum EmoticonTabItem.TabTag EXPIRED_EMOTICON;
    public static final enum EmoticonTabItem.TabTag LOGIN;
    public static final enum EmoticonTabItem.TabTag SETTING;
    public static final enum EmoticonTabItem.TabTag STORE;

    static {
        EmoticonTabItem.TabTag.EMOTICON = new EmoticonTabItem.TabTag("EMOTICON", 0);
        EmoticonTabItem.TabTag.DOWNLOADABLE_EMOTICON = new EmoticonTabItem.TabTag("DOWNLOADABLE_EMOTICON", 1);
        EmoticonTabItem.TabTag.LOGIN = new EmoticonTabItem.TabTag("LOGIN", 2);
        EmoticonTabItem.TabTag.SETTING = new EmoticonTabItem.TabTag("SETTING", 3);
        EmoticonTabItem.TabTag.STORE = new EmoticonTabItem.TabTag("STORE", 4);
        EmoticonTabItem.TabTag.EXPIRED_EMOTICON = new EmoticonTabItem.TabTag("EXPIRED_EMOTICON", 5);
        EmoticonTabItem.TabTag.$VALUES = new EmoticonTabItem.TabTag[]{EmoticonTabItem.TabTag.EMOTICON, EmoticonTabItem.TabTag.DOWNLOADABLE_EMOTICON, EmoticonTabItem.TabTag.LOGIN, EmoticonTabItem.TabTag.SETTING, EmoticonTabItem.TabTag.STORE, EmoticonTabItem.TabTag.EXPIRED_EMOTICON};
    }

    private EmoticonTabItem.TabTag(String s, int v) {
        super(s, v);
    }

    public static EmoticonTabItem.TabTag valueOf(String s) {
        return (EmoticonTabItem.TabTag)Enum.valueOf(EmoticonTabItem.TabTag.class, s);
    }

    public static EmoticonTabItem.TabTag[] values() {
        return (EmoticonTabItem.TabTag[])EmoticonTabItem.TabTag.$VALUES.clone();
    }
}

