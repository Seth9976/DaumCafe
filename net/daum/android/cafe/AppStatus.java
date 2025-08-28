package net.daum.android.cafe;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class AppStatus extends Enum {
    private static final AppStatus[] $VALUES;
    public static final enum AppStatus BACKGROUND;
    public static final enum AppStatus FOREGROUND;
    public static final enum AppStatus RETURNED_TO_FOREGROUND;

    private static AppStatus[] $values() [...] // Inlined contents

    static {
        AppStatus.BACKGROUND = new AppStatus("BACKGROUND", 0);
        AppStatus.RETURNED_TO_FOREGROUND = new AppStatus("RETURNED_TO_FOREGROUND", 1);
        AppStatus.FOREGROUND = new AppStatus("FOREGROUND", 2);
        AppStatus.$VALUES = new AppStatus[]{AppStatus.BACKGROUND, AppStatus.RETURNED_TO_FOREGROUND, AppStatus.FOREGROUND};
    }

    private AppStatus(String s, int v) {
        super(s, v);
    }

    public static AppStatus valueOf(String s) {
        return (AppStatus)Enum.valueOf(AppStatus.class, s);
    }

    public static AppStatus[] values() {
        return (AppStatus[])AppStatus.$VALUES.clone();
    }
}

