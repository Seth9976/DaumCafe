package androidx.constraintlayout.core;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class SolverVariable.Type extends Enum {
    private static final SolverVariable.Type[] $VALUES;
    public static final enum SolverVariable.Type CONSTANT;
    public static final enum SolverVariable.Type ERROR;
    public static final enum SolverVariable.Type SLACK;
    public static final enum SolverVariable.Type UNKNOWN;
    public static final enum SolverVariable.Type UNRESTRICTED;

    private static SolverVariable.Type[] $values() [...] // Inlined contents

    static {
        SolverVariable.Type.UNRESTRICTED = new SolverVariable.Type("UNRESTRICTED", 0);
        SolverVariable.Type.CONSTANT = new SolverVariable.Type("CONSTANT", 1);
        SolverVariable.Type.SLACK = new SolverVariable.Type("SLACK", 2);
        SolverVariable.Type.ERROR = new SolverVariable.Type("ERROR", 3);
        SolverVariable.Type.UNKNOWN = new SolverVariable.Type("UNKNOWN", 4);
        SolverVariable.Type.$VALUES = new SolverVariable.Type[]{SolverVariable.Type.UNRESTRICTED, SolverVariable.Type.CONSTANT, SolverVariable.Type.SLACK, SolverVariable.Type.ERROR, SolverVariable.Type.UNKNOWN};
    }

    private SolverVariable.Type(String s, int v) {
        super(s, v);
    }

    public static SolverVariable.Type valueOf(String s) {
        return (SolverVariable.Type)Enum.valueOf(SolverVariable.Type.class, s);
    }

    public static SolverVariable.Type[] values() {
        return (SolverVariable.Type[])SolverVariable.Type.$VALUES.clone();
    }
}

