package androidx.glance.appwidget.action;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/glance/appwidget/action/ActionTrampolineType;", "", "(Ljava/lang/String;I)V", "ACTIVITY", "BROADCAST", "SERVICE", "FOREGROUND_SERVICE", "CALLBACK", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ActionTrampolineType extends Enum {
    private static final ActionTrampolineType[] $VALUES;
    public static final enum ActionTrampolineType ACTIVITY;
    public static final enum ActionTrampolineType BROADCAST;
    public static final enum ActionTrampolineType CALLBACK;
    public static final enum ActionTrampolineType FOREGROUND_SERVICE;
    public static final enum ActionTrampolineType SERVICE;

    private static final ActionTrampolineType[] $values() [...] // Inlined contents

    static {
        ActionTrampolineType.ACTIVITY = new ActionTrampolineType("ACTIVITY", 0);
        ActionTrampolineType.BROADCAST = new ActionTrampolineType("BROADCAST", 1);
        ActionTrampolineType.SERVICE = new ActionTrampolineType("SERVICE", 2);
        ActionTrampolineType.FOREGROUND_SERVICE = new ActionTrampolineType("FOREGROUND_SERVICE", 3);
        ActionTrampolineType.CALLBACK = new ActionTrampolineType("CALLBACK", 4);
        ActionTrampolineType.$VALUES = new ActionTrampolineType[]{ActionTrampolineType.ACTIVITY, ActionTrampolineType.BROADCAST, ActionTrampolineType.SERVICE, ActionTrampolineType.FOREGROUND_SERVICE, ActionTrampolineType.CALLBACK};
    }

    private ActionTrampolineType(String s, int v) {
        super(s, v);
    }

    public static ActionTrampolineType valueOf(String s) {
        return (ActionTrampolineType)Enum.valueOf(ActionTrampolineType.class, s);
    }

    public static ActionTrampolineType[] values() {
        return (ActionTrampolineType[])ActionTrampolineType.$VALUES.clone();
    }
}

