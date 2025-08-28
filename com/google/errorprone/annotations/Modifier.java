package com.google.errorprone.annotations;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Modifier extends Enum {
    private static final Modifier[] $VALUES;
    public static final enum Modifier ABSTRACT;
    public static final enum Modifier DEFAULT;
    public static final enum Modifier FINAL;
    public static final enum Modifier NATIVE;
    public static final enum Modifier PRIVATE;
    public static final enum Modifier PROTECTED;
    public static final enum Modifier PUBLIC;
    public static final enum Modifier STATIC;
    public static final enum Modifier STRICTFP;
    public static final enum Modifier SYNCHRONIZED;
    public static final enum Modifier TRANSIENT;
    public static final enum Modifier VOLATILE;

    static {
        Modifier.PUBLIC = new Modifier("PUBLIC", 0);
        Modifier.PROTECTED = new Modifier("PROTECTED", 1);
        Modifier.PRIVATE = new Modifier("PRIVATE", 2);
        Modifier.ABSTRACT = new Modifier("ABSTRACT", 3);
        Modifier.DEFAULT = new Modifier("DEFAULT", 4);
        Modifier.STATIC = new Modifier("STATIC", 5);
        Modifier.FINAL = new Modifier("FINAL", 6);
        Modifier.TRANSIENT = new Modifier("TRANSIENT", 7);
        Modifier.VOLATILE = new Modifier("VOLATILE", 8);
        Modifier.SYNCHRONIZED = new Modifier("SYNCHRONIZED", 9);
        Modifier.NATIVE = new Modifier("NATIVE", 10);
        Modifier.STRICTFP = new Modifier("STRICTFP", 11);
        Modifier.$VALUES = new Modifier[]{Modifier.PUBLIC, Modifier.PROTECTED, Modifier.PRIVATE, Modifier.ABSTRACT, Modifier.DEFAULT, Modifier.STATIC, Modifier.FINAL, Modifier.TRANSIENT, Modifier.VOLATILE, Modifier.SYNCHRONIZED, Modifier.NATIVE, Modifier.STRICTFP};
    }

    private Modifier(String s, int v) {
        super(s, v);
    }

    public static Modifier valueOf(String s) {
        return (Modifier)Enum.valueOf(Modifier.class, s);
    }

    public static Modifier[] values() {
        return (Modifier[])Modifier.$VALUES.clone();
    }
}

