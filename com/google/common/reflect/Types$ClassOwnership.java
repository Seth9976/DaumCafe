package com.google.common.reflect;

import java.lang.reflect.ParameterizedType;
import java.util.Objects;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class Types.ClassOwnership extends Enum {
    private static final Types.ClassOwnership[] $VALUES;
    static final Types.ClassOwnership JVM_BEHAVIOR;
    public static final enum Types.ClassOwnership LOCAL_CLASS_HAS_NO_OWNER;
    public static final enum Types.ClassOwnership OWNED_BY_ENCLOSING_CLASS;

    private static Types.ClassOwnership[] $values() [...] // Inlined contents

    static {
        Types.ClassOwnership.OWNED_BY_ENCLOSING_CLASS = new Types.ClassOwnership("OWNED_BY_ENCLOSING_CLASS", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.reflect.Types$ClassOwnership
            public Class getOwnerType(Class class0) {
                return class0.getEnclosingClass();
            }
        };
        Types.ClassOwnership.LOCAL_CLASS_HAS_NO_OWNER = new Types.ClassOwnership("LOCAL_CLASS_HAS_NO_OWNER", 1) {
            {
                super(s, v, null);
            }

            // 去混淆评级： 低(20)
            @Override  // com.google.common.reflect.Types$ClassOwnership
            public Class getOwnerType(Class class0) {
                return class0.isLocalClass() ? null : class0.getEnclosingClass();
            }
        };
        Types.ClassOwnership.$VALUES = new Types.ClassOwnership[]{Types.ClassOwnership.OWNED_BY_ENCLOSING_CLASS, Types.ClassOwnership.LOCAL_CLASS_HAS_NO_OWNER};
        Class class0 = z.class;
        ParameterizedType parameterizedType0 = (ParameterizedType)class0.getGenericSuperclass();
        Objects.requireNonNull(parameterizedType0);
        Types.ClassOwnership[] arr_types$ClassOwnership = Types.ClassOwnership.values();
        for(int v = 0; v < arr_types$ClassOwnership.length; ++v) {
            Types.ClassOwnership types$ClassOwnership0 = arr_types$ClassOwnership[v];
            if(types$ClassOwnership0.getOwnerType(class0) == parameterizedType0.getOwnerType()) {
                Types.ClassOwnership.JVM_BEHAVIOR = types$ClassOwnership0;
                return;
            }
        }
        throw new AssertionError();
    }

    private Types.ClassOwnership(String s, int v) {
        super(s, v);
    }

    public Types.ClassOwnership(String s, int v, y y0) {
        this(s, v);
    }

    private static Types.ClassOwnership detectJvmBehavior() [...] // Inlined contents

    public abstract Class getOwnerType(Class arg1);

    public static Types.ClassOwnership valueOf(String s) {
        return (Types.ClassOwnership)Enum.valueOf(Types.ClassOwnership.class, s);
    }

    public static Types.ClassOwnership[] values() {
        return (Types.ClassOwnership[])Types.ClassOwnership.$VALUES.clone();
    }
}

