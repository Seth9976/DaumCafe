package com.google.common.reflect;

import com.google.common.base.j0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.R1;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class Types.JavaVersion extends Enum {
    private static final Types.JavaVersion[] $VALUES;
    static final Types.JavaVersion CURRENT;
    public static final enum Types.JavaVersion JAVA6;
    public static final enum Types.JavaVersion JAVA7;
    public static final enum Types.JavaVersion JAVA8;
    public static final enum Types.JavaVersion JAVA9;

    private static Types.JavaVersion[] $values() [...] // Inlined contents

    static {
        com.google.common.reflect.Types.JavaVersion.1 types$JavaVersion$10 = new Types.JavaVersion("JAVA6", 0) {
            {
                super(s, v, null);
            }

            public GenericArrayType newArrayType(Type type0) {
                return new Types.GenericArrayTypeImpl(type0);
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public Type newArrayType(Type type0) {
                return this.newArrayType(type0);
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public Type usedInGenericType(Type type0) {
                j0.checkNotNull(type0);
                return type0 instanceof Class && ((Class)type0).isArray() ? new Types.GenericArrayTypeImpl(((Class)type0).getComponentType()) : type0;
            }
        };
        Types.JavaVersion.JAVA6 = types$JavaVersion$10;
        com.google.common.reflect.Types.JavaVersion.2 types$JavaVersion$20 = new Types.JavaVersion("JAVA7", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public Type newArrayType(Type type0) {
                return type0 instanceof Class ? Array.newInstance(((Class)type0), 0).getClass() : new Types.GenericArrayTypeImpl(type0);
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public Type usedInGenericType(Type type0) {
                return (Type)j0.checkNotNull(type0);
            }
        };
        Types.JavaVersion.JAVA7 = types$JavaVersion$20;
        com.google.common.reflect.Types.JavaVersion.3 types$JavaVersion$30 = new Types.JavaVersion("JAVA8", 2) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public Type newArrayType(Type type0) {
                return Types.JavaVersion.JAVA7.newArrayType(type0);
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public String typeName(Type type0) {
                try {
                    return (String)Type.class.getMethod("getTypeName", null).invoke(type0, null);
                }
                catch(NoSuchMethodException unused_ex) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                }
                catch(InvocationTargetException invocationTargetException0) {
                    throw new RuntimeException(invocationTargetException0);
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new RuntimeException(illegalAccessException0);
                }
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public Type usedInGenericType(Type type0) {
                return Types.JavaVersion.JAVA7.usedInGenericType(type0);
            }
        };
        Types.JavaVersion.JAVA8 = types$JavaVersion$30;
        com.google.common.reflect.Types.JavaVersion.4 types$JavaVersion$40 = new Types.JavaVersion("JAVA9", 3) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public boolean jdkTypeDuplicatesOwnerName() {
                return false;
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public Type newArrayType(Type type0) {
                return Types.JavaVersion.JAVA8.newArrayType(type0);
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public String typeName(Type type0) {
                return Types.JavaVersion.JAVA8.typeName(type0);
            }

            @Override  // com.google.common.reflect.Types$JavaVersion
            public Type usedInGenericType(Type type0) {
                return Types.JavaVersion.JAVA8.usedInGenericType(type0);
            }
        };
        Types.JavaVersion.JAVA9 = types$JavaVersion$40;
        Types.JavaVersion.$VALUES = new Types.JavaVersion[]{Types.JavaVersion.JAVA6, Types.JavaVersion.JAVA7, Types.JavaVersion.JAVA8, Types.JavaVersion.JAVA9};
        if(AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
            if(new A().capture().toString().contains("java.util.Map.java.util.Map")) {  // 初始化器: Lcom/google/common/reflect/f;-><init>()V
                Types.JavaVersion.CURRENT = types$JavaVersion$30;
                return;
            }
            Types.JavaVersion.CURRENT = types$JavaVersion$40;
            return;
        }
        if(new A().capture() instanceof Class) {  // 初始化器: Lcom/google/common/reflect/f;-><init>()V
            Types.JavaVersion.CURRENT = types$JavaVersion$20;
            return;
        }
        Types.JavaVersion.CURRENT = types$JavaVersion$10;
    }

    private Types.JavaVersion(String s, int v) {
        super(s, v);
    }

    public Types.JavaVersion(String s, int v, y y0) {
        this(s, v);
    }

    public boolean jdkTypeDuplicatesOwnerName() {
        return true;
    }

    public abstract Type newArrayType(Type arg1);

    // 去混淆评级： 低(20)
    public String typeName(Type type0) {
        return type0 instanceof Class ? ((Class)type0).getName() : type0.toString();
    }

    public final ImmutableList usedInGenericType(Type[] arr_type) {
        R1 r10 = ImmutableList.builder();
        for(int v = 0; v < arr_type.length; ++v) {
            r10.add(this.usedInGenericType(arr_type[v]));
        }
        return r10.build();
    }

    public abstract Type usedInGenericType(Type arg1);

    public static Types.JavaVersion valueOf(String s) {
        return (Types.JavaVersion)Enum.valueOf(Types.JavaVersion.class, s);
    }

    public static Types.JavaVersion[] values() {
        return (Types.JavaVersion[])Types.JavaVersion.$VALUES.clone();
    }
}

