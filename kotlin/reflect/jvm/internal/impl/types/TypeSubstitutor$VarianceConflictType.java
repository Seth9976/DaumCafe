package kotlin.reflect.jvm.internal.impl.types;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class TypeSubstitutor.VarianceConflictType extends Enum {
    private static final TypeSubstitutor.VarianceConflictType[] $VALUES;
    public static final enum TypeSubstitutor.VarianceConflictType IN_IN_OUT_POSITION;
    public static final enum TypeSubstitutor.VarianceConflictType NO_CONFLICT;
    public static final enum TypeSubstitutor.VarianceConflictType OUT_IN_IN_POSITION;

    static {
        TypeSubstitutor.VarianceConflictType.NO_CONFLICT = new TypeSubstitutor.VarianceConflictType("NO_CONFLICT", 0);
        TypeSubstitutor.VarianceConflictType.IN_IN_OUT_POSITION = new TypeSubstitutor.VarianceConflictType("IN_IN_OUT_POSITION", 1);
        TypeSubstitutor.VarianceConflictType.OUT_IN_IN_POSITION = new TypeSubstitutor.VarianceConflictType("OUT_IN_IN_POSITION", 2);
        TypeSubstitutor.VarianceConflictType.$VALUES = new TypeSubstitutor.VarianceConflictType[]{TypeSubstitutor.VarianceConflictType.NO_CONFLICT, TypeSubstitutor.VarianceConflictType.IN_IN_OUT_POSITION, TypeSubstitutor.VarianceConflictType.OUT_IN_IN_POSITION};
    }

    private TypeSubstitutor.VarianceConflictType(String s, int v) {
        super(s, v);
    }

    public static TypeSubstitutor.VarianceConflictType valueOf(String s) {
        return (TypeSubstitutor.VarianceConflictType)Enum.valueOf(TypeSubstitutor.VarianceConflictType.class, s);
    }

    public static TypeSubstitutor.VarianceConflictType[] values() {
        return (TypeSubstitutor.VarianceConflictType[])TypeSubstitutor.VarianceConflictType.$VALUES.clone();
    }
}

