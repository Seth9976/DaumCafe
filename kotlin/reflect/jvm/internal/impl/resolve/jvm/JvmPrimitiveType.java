package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class JvmPrimitiveType extends Enum {
    private static final JvmPrimitiveType[] $VALUES;
    public static final enum JvmPrimitiveType BOOLEAN;
    public static final enum JvmPrimitiveType BYTE;
    public static final enum JvmPrimitiveType CHAR;
    public static final enum JvmPrimitiveType DOUBLE;
    public static final enum JvmPrimitiveType FLOAT;
    public static final enum JvmPrimitiveType INT;
    public static final enum JvmPrimitiveType LONG;
    public static final enum JvmPrimitiveType SHORT;
    private static final Map TYPE_BY_DESC;
    private static final Map TYPE_BY_NAME;
    private static final Map TYPE_BY_PRIMITIVE_TYPE;
    private static final Set WRAPPERS_CLASS_NAMES;
    private final String desc;
    private final String name;
    private final PrimitiveType primitiveType;
    private final d wrapperFqName;

    private static void $$$reportNull$$$0(int v) {
        Object[] arr_object = new Object[(v == 2 || v == 4 || (v == 10 || v == 11 || v == 12 || v == 13) ? 2 : 3)];
        switch(v) {
            case 3: {
                arr_object[0] = "type";
                break;
            }
            case 6: {
                arr_object[0] = "primitiveType";
                break;
            }
            case 1: 
            case 7: {
                arr_object[0] = "name";
                break;
            }
            case 5: 
            case 8: {
                arr_object[0] = "desc";
                break;
            }
            case 9: {
                arr_object[0] = "wrapperClassName";
                break;
            }
            case 2: 
            case 4: 
            case 10: 
            case 11: 
            case 12: 
            case 13: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            }
            default: {
                arr_object[0] = "className";
            }
        }
        if(v == 2 || v == 4) {
            arr_object[1] = "get";
        }
        else {
            switch(v) {
                case 10: {
                    arr_object[1] = "getPrimitiveType";
                    break;
                }
                case 11: {
                    arr_object[1] = "getJavaKeywordName";
                    break;
                }
                case 12: {
                    arr_object[1] = "getDesc";
                    break;
                }
                case 13: {
                    arr_object[1] = "getWrapperFqName";
                    break;
                }
                default: {
                    arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                }
            }
        }
        switch(v) {
            case 1: 
            case 3: {
                arr_object[2] = "get";
                break;
            }
            case 5: {
                arr_object[2] = "getByDesc";
                break;
            }
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                arr_object[2] = "<init>";
                break;
            }
            case 2: 
            case 4: 
            case 10: 
            case 11: 
            case 12: 
            case 13: {
                break;
            }
            default: {
                arr_object[2] = "isWrapperClassName";
            }
        }
        String s = String.format((v == 2 || v == 4 || (v == 10 || v == 11 || v == 12 || v == 13) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 2 || v == 4 || (v == 10 || v == 11 || v == 12 || v == 13) ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    static {
        JvmPrimitiveType.BOOLEAN = new JvmPrimitiveType("BOOLEAN", 0, PrimitiveType.BOOLEAN, "boolean", "Z", "java.lang.Boolean");
        JvmPrimitiveType.CHAR = new JvmPrimitiveType("CHAR", 1, PrimitiveType.CHAR, "char", "C", "java.lang.Character");
        JvmPrimitiveType.BYTE = new JvmPrimitiveType("BYTE", 2, PrimitiveType.BYTE, "byte", "B", "java.lang.Byte");
        JvmPrimitiveType.SHORT = new JvmPrimitiveType("SHORT", 3, PrimitiveType.SHORT, "short", "S", "java.lang.Short");
        JvmPrimitiveType.INT = new JvmPrimitiveType("INT", 4, PrimitiveType.INT, "int", "I", "java.lang.Integer");
        JvmPrimitiveType.FLOAT = new JvmPrimitiveType("FLOAT", 5, PrimitiveType.FLOAT, "float", "F", "java.lang.Float");
        JvmPrimitiveType.LONG = new JvmPrimitiveType("LONG", 6, PrimitiveType.LONG, "long", "J", "java.lang.Long");
        JvmPrimitiveType.DOUBLE = new JvmPrimitiveType("DOUBLE", 7, PrimitiveType.DOUBLE, "double", "D", "java.lang.Double");
        JvmPrimitiveType.$VALUES = new JvmPrimitiveType[]{JvmPrimitiveType.BOOLEAN, JvmPrimitiveType.CHAR, JvmPrimitiveType.BYTE, JvmPrimitiveType.SHORT, JvmPrimitiveType.INT, JvmPrimitiveType.FLOAT, JvmPrimitiveType.LONG, JvmPrimitiveType.DOUBLE};
        JvmPrimitiveType.WRAPPERS_CLASS_NAMES = new HashSet();
        JvmPrimitiveType.TYPE_BY_NAME = new HashMap();
        JvmPrimitiveType.TYPE_BY_PRIMITIVE_TYPE = new EnumMap(PrimitiveType.class);
        JvmPrimitiveType.TYPE_BY_DESC = new HashMap();
        JvmPrimitiveType[] arr_jvmPrimitiveType = (JvmPrimitiveType[])JvmPrimitiveType.$VALUES.clone();
        for(int v = 0; v < arr_jvmPrimitiveType.length; ++v) {
            JvmPrimitiveType jvmPrimitiveType0 = arr_jvmPrimitiveType[v];
            d d0 = jvmPrimitiveType0.getWrapperFqName();
            JvmPrimitiveType.WRAPPERS_CLASS_NAMES.add(d0);
            String s = jvmPrimitiveType0.getJavaKeywordName();
            JvmPrimitiveType.TYPE_BY_NAME.put(s, jvmPrimitiveType0);
            PrimitiveType primitiveType0 = jvmPrimitiveType0.getPrimitiveType();
            JvmPrimitiveType.TYPE_BY_PRIMITIVE_TYPE.put(primitiveType0, jvmPrimitiveType0);
            String s1 = jvmPrimitiveType0.getDesc();
            JvmPrimitiveType.TYPE_BY_DESC.put(s1, jvmPrimitiveType0);
        }
    }

    private JvmPrimitiveType(String s, int v, PrimitiveType primitiveType0, String s1, String s2, String s3) {
        if(primitiveType0 == null) {
            JvmPrimitiveType.$$$reportNull$$$0(6);
        }
        if(s1 == null) {
            JvmPrimitiveType.$$$reportNull$$$0(7);
        }
        if(s2 == null) {
            JvmPrimitiveType.$$$reportNull$$$0(8);
        }
        if(s3 == null) {
            JvmPrimitiveType.$$$reportNull$$$0(9);
        }
        super(s, v);
        this.primitiveType = primitiveType0;
        this.name = s1;
        this.desc = s2;
        this.wrapperFqName = new d(s3);
    }

    public static JvmPrimitiveType get(String s) {
        if(s == null) {
            JvmPrimitiveType.$$$reportNull$$$0(1);
        }
        JvmPrimitiveType jvmPrimitiveType0 = (JvmPrimitiveType)JvmPrimitiveType.TYPE_BY_NAME.get(s);
        if(jvmPrimitiveType0 == null) {
            throw new AssertionError("Non-primitive type name passed: " + s);
        }
        return jvmPrimitiveType0;
    }

    public static JvmPrimitiveType get(PrimitiveType primitiveType0) {
        if(primitiveType0 == null) {
            JvmPrimitiveType.$$$reportNull$$$0(3);
        }
        JvmPrimitiveType jvmPrimitiveType0 = (JvmPrimitiveType)JvmPrimitiveType.TYPE_BY_PRIMITIVE_TYPE.get(primitiveType0);
        if(jvmPrimitiveType0 == null) {
            JvmPrimitiveType.$$$reportNull$$$0(4);
        }
        return jvmPrimitiveType0;
    }

    public String getDesc() {
        String s = this.desc;
        if(s == null) {
            JvmPrimitiveType.$$$reportNull$$$0(12);
        }
        return s;
    }

    public String getJavaKeywordName() {
        String s = this.name;
        if(s == null) {
            JvmPrimitiveType.$$$reportNull$$$0(11);
        }
        return s;
    }

    public PrimitiveType getPrimitiveType() {
        PrimitiveType primitiveType0 = this.primitiveType;
        if(primitiveType0 == null) {
            JvmPrimitiveType.$$$reportNull$$$0(10);
        }
        return primitiveType0;
    }

    public d getWrapperFqName() {
        d d0 = this.wrapperFqName;
        if(d0 == null) {
            JvmPrimitiveType.$$$reportNull$$$0(13);
        }
        return d0;
    }

    public static JvmPrimitiveType valueOf(String s) {
        return (JvmPrimitiveType)Enum.valueOf(JvmPrimitiveType.class, s);
    }

    public static JvmPrimitiveType[] values() [...] // Inlined contents
}

