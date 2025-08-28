package com.kakao.tiara.data;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ActionType extends Enum {
    private static final ActionType[] $VALUES;
    public static final enum ActionType App;
    public static final enum ActionType Ecommerce;
    public static final enum ActionType Event;
    public static final enum ActionType Extra;
    public static final enum ActionType Location;
    public static final enum ActionType Pageview;
    public static final enum ActionType Usage;
    public static final enum ActionType ViewImp;

    static {
        ActionType.Pageview = new ActionType("Pageview", 0);
        ActionType.Event = new ActionType("Event", 1);
        ActionType.Ecommerce = new ActionType("Ecommerce", 2);
        ActionType.Usage = new ActionType("Usage", 3);
        ActionType.ViewImp = new ActionType("ViewImp", 4);
        ActionType.Location = new ActionType("Location", 5);
        ActionType.Extra = new ActionType("Extra", 6);
        ActionType.App = new ActionType("App", 7);
        ActionType.$VALUES = new ActionType[]{ActionType.Pageview, ActionType.Event, ActionType.Ecommerce, ActionType.Usage, ActionType.ViewImp, ActionType.Location, ActionType.Extra, ActionType.App};
    }

    private ActionType(String s, int v) {
        super(s, v);
    }

    public static ActionType valueOf(String s) {
        return (ActionType)Enum.valueOf(ActionType.class, s);
    }

    public static ActionType[] values() {
        return (ActionType[])ActionType.$VALUES.clone();
    }
}

