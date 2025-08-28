package net.daum.android.cafe.schedule.edit;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Mode extends Enum {
    private static final Mode[] $VALUES;
    public static final enum Mode Edit;
    public static final enum Mode Write;

    private static Mode[] $values() [...] // Inlined contents

    static {
        Mode.Write = new Mode("Write", 0);
        Mode.Edit = new Mode("Edit", 1);
        Mode.$VALUES = new Mode[]{Mode.Write, Mode.Edit};
    }

    private Mode(String s, int v) {
        super(s, v);
    }

    public static Mode valueOf(String s) {
        return (Mode)Enum.valueOf(Mode.class, s);
    }

    public static Mode[] values() {
        return (Mode[])Mode.$VALUES.clone();
    }
}

