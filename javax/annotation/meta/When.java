package javax.annotation.meta;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class When extends Enum {
    private static final When[] $VALUES;
    public static final enum When ALWAYS;
    public static final enum When MAYBE;
    public static final enum When NEVER;
    public static final enum When UNKNOWN;

    static {
        When.ALWAYS = new When("ALWAYS", 0);
        When.UNKNOWN = new When("UNKNOWN", 1);
        When.MAYBE = new When("MAYBE", 2);
        When.NEVER = new When("NEVER", 3);
        When.$VALUES = new When[]{When.ALWAYS, When.UNKNOWN, When.MAYBE, When.NEVER};
    }

    private When(String s, int v) {
        super(s, v);
    }

    public static When valueOf(String s) {
        return (When)Enum.valueOf(When.class, s);
    }

    public static When[] values() {
        return (When[])When.$VALUES.clone();
    }
}

