package kotlin.reflect.jvm.internal.impl.builtins.jvm;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class JvmBuiltInsCustomizer.JDKMemberStatus extends Enum {
    private static final JvmBuiltInsCustomizer.JDKMemberStatus[] $VALUES;
    public static final enum JvmBuiltInsCustomizer.JDKMemberStatus DROP;
    public static final enum JvmBuiltInsCustomizer.JDKMemberStatus HIDDEN;
    public static final enum JvmBuiltInsCustomizer.JDKMemberStatus NOT_CONSIDERED;
    public static final enum JvmBuiltInsCustomizer.JDKMemberStatus VISIBLE;

    private static final JvmBuiltInsCustomizer.JDKMemberStatus[] $values() [...] // Inlined contents

    static {
        JvmBuiltInsCustomizer.JDKMemberStatus.HIDDEN = new JvmBuiltInsCustomizer.JDKMemberStatus("HIDDEN", 0);
        JvmBuiltInsCustomizer.JDKMemberStatus.VISIBLE = new JvmBuiltInsCustomizer.JDKMemberStatus("VISIBLE", 1);
        JvmBuiltInsCustomizer.JDKMemberStatus.NOT_CONSIDERED = new JvmBuiltInsCustomizer.JDKMemberStatus("NOT_CONSIDERED", 2);
        JvmBuiltInsCustomizer.JDKMemberStatus.DROP = new JvmBuiltInsCustomizer.JDKMemberStatus("DROP", 3);
        JvmBuiltInsCustomizer.JDKMemberStatus.$VALUES = new JvmBuiltInsCustomizer.JDKMemberStatus[]{JvmBuiltInsCustomizer.JDKMemberStatus.HIDDEN, JvmBuiltInsCustomizer.JDKMemberStatus.VISIBLE, JvmBuiltInsCustomizer.JDKMemberStatus.NOT_CONSIDERED, JvmBuiltInsCustomizer.JDKMemberStatus.DROP};
    }

    private JvmBuiltInsCustomizer.JDKMemberStatus(String s, int v) {
        super(s, v);
    }

    public static JvmBuiltInsCustomizer.JDKMemberStatus valueOf(String s) {
        return (JvmBuiltInsCustomizer.JDKMemberStatus)Enum.valueOf(JvmBuiltInsCustomizer.JDKMemberStatus.class, s);
    }

    public static JvmBuiltInsCustomizer.JDKMemberStatus[] values() {
        return (JvmBuiltInsCustomizer.JDKMemberStatus[])JvmBuiltInsCustomizer.JDKMemberStatus.$VALUES.clone();
    }
}

