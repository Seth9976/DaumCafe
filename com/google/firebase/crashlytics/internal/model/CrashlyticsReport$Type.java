package com.google.firebase.crashlytics.internal.model;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class CrashlyticsReport.Type extends Enum {
    private static final CrashlyticsReport.Type[] $VALUES;
    public static final enum CrashlyticsReport.Type INCOMPLETE;
    public static final enum CrashlyticsReport.Type JAVA;
    public static final enum CrashlyticsReport.Type NATIVE;

    static {
        CrashlyticsReport.Type.INCOMPLETE = new CrashlyticsReport.Type("INCOMPLETE", 0);
        CrashlyticsReport.Type.JAVA = new CrashlyticsReport.Type("JAVA", 1);
        CrashlyticsReport.Type.NATIVE = new CrashlyticsReport.Type("NATIVE", 2);
        CrashlyticsReport.Type.$VALUES = new CrashlyticsReport.Type[]{CrashlyticsReport.Type.INCOMPLETE, CrashlyticsReport.Type.JAVA, CrashlyticsReport.Type.NATIVE};
    }

    private CrashlyticsReport.Type(String s, int v) {
        super(s, v);
    }

    public static CrashlyticsReport.Type valueOf(String s) {
        return (CrashlyticsReport.Type)Enum.valueOf(CrashlyticsReport.Type.class, s);
    }

    public static CrashlyticsReport.Type[] values() {
        return (CrashlyticsReport.Type[])CrashlyticsReport.Type.$VALUES.clone();
    }
}

