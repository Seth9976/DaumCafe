package m8;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.MemberKind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Visibility;

public abstract class f {
    public static final e CLASS_KIND;
    public static final c DECLARES_DEFAULT_VALUE;
    public static final c DEFINITELY_NOT_NULL_TYPE;
    public static final c HAS_ANNOTATIONS;
    public static final c HAS_CONSTANT;
    public static final c HAS_GETTER;
    public static final c HAS_SETTER;
    public static final c IS_CONST;
    public static final c IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES;
    public static final c IS_CROSSINLINE;
    public static final c IS_DATA;
    public static final c IS_DELEGATED;
    public static final c IS_EXPECT_CLASS;
    public static final c IS_EXPECT_FUNCTION;
    public static final c IS_EXPECT_PROPERTY;
    public static final c IS_EXTERNAL_ACCESSOR;
    public static final c IS_EXTERNAL_CLASS;
    public static final c IS_EXTERNAL_FUNCTION;
    public static final c IS_EXTERNAL_PROPERTY;
    public static final c IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES;
    public static final c IS_FUN_INTERFACE;
    public static final c IS_INFIX;
    public static final c IS_INLINE;
    public static final c IS_INLINE_ACCESSOR;
    public static final c IS_INNER;
    public static final c IS_LATEINIT;
    public static final c IS_NEGATED;
    public static final c IS_NOINLINE;
    public static final c IS_NOT_DEFAULT;
    public static final c IS_NULL_CHECK_PREDICATE;
    public static final c IS_OPERATOR;
    public static final c IS_SECONDARY;
    public static final c IS_SUSPEND;
    public static final c IS_TAILREC;
    public static final c IS_UNSIGNED;
    public static final c IS_VALUE_CLASS;
    public static final c IS_VAR;
    public static final e MEMBER_KIND;
    public static final e MODALITY;
    public static final c SUSPEND_TYPE;
    public static final e VISIBILITY;

    static {
        c c0 = e.booleanFirst();
        f.SUSPEND_TYPE = c0;
        f.DEFINITELY_NOT_NULL_TYPE = e.booleanAfter(c0);
        c c1 = e.booleanFirst();
        f.HAS_ANNOTATIONS = c1;
        e e0 = e.after(c1, ProtoBuf.Visibility.values());
        f.VISIBILITY = e0;
        e e1 = e.after(e0, ProtoBuf.Modality.values());
        f.MODALITY = e1;
        e e2 = e.after(e1, Kind.values());
        f.CLASS_KIND = e2;
        c c2 = e.booleanAfter(e2);
        f.IS_INNER = c2;
        c c3 = e.booleanAfter(c2);
        f.IS_DATA = c3;
        c c4 = e.booleanAfter(c3);
        f.IS_EXTERNAL_CLASS = c4;
        c c5 = e.booleanAfter(c4);
        f.IS_EXPECT_CLASS = c5;
        c c6 = e.booleanAfter(c5);
        f.IS_VALUE_CLASS = c6;
        f.IS_FUN_INTERFACE = e.booleanAfter(c6);
        c c7 = e.booleanAfter(e0);
        f.IS_SECONDARY = c7;
        f.IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES = e.booleanAfter(c7);
        e e3 = e.after(e1, ProtoBuf.MemberKind.values());
        f.MEMBER_KIND = e3;
        c c8 = e.booleanAfter(e3);
        f.IS_OPERATOR = c8;
        c c9 = e.booleanAfter(c8);
        f.IS_INFIX = c9;
        c c10 = e.booleanAfter(c9);
        f.IS_INLINE = c10;
        c c11 = e.booleanAfter(c10);
        f.IS_TAILREC = c11;
        c c12 = e.booleanAfter(c11);
        f.IS_EXTERNAL_FUNCTION = c12;
        c c13 = e.booleanAfter(c12);
        f.IS_SUSPEND = c13;
        c c14 = e.booleanAfter(c13);
        f.IS_EXPECT_FUNCTION = c14;
        f.IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES = e.booleanAfter(c14);
        c c15 = e.booleanAfter(e3);
        f.IS_VAR = c15;
        c c16 = e.booleanAfter(c15);
        f.HAS_GETTER = c16;
        c c17 = e.booleanAfter(c16);
        f.HAS_SETTER = c17;
        c c18 = e.booleanAfter(c17);
        f.IS_CONST = c18;
        c c19 = e.booleanAfter(c18);
        f.IS_LATEINIT = c19;
        c c20 = e.booleanAfter(c19);
        f.HAS_CONSTANT = c20;
        c c21 = e.booleanAfter(c20);
        f.IS_EXTERNAL_PROPERTY = c21;
        c c22 = e.booleanAfter(c21);
        f.IS_DELEGATED = c22;
        f.IS_EXPECT_PROPERTY = e.booleanAfter(c22);
        c c23 = e.booleanAfter(c1);
        f.DECLARES_DEFAULT_VALUE = c23;
        c c24 = e.booleanAfter(c23);
        f.IS_CROSSINLINE = c24;
        f.IS_NOINLINE = e.booleanAfter(c24);
        c c25 = e.booleanAfter(e1);
        f.IS_NOT_DEFAULT = c25;
        c c26 = e.booleanAfter(c25);
        f.IS_EXTERNAL_ACCESSOR = c26;
        f.IS_INLINE_ACCESSOR = e.booleanAfter(c26);
        c c27 = e.booleanFirst();
        f.IS_NEGATED = c27;
        f.IS_NULL_CHECK_PREDICATE = e.booleanAfter(c27);
        f.IS_UNSIGNED = e.booleanFirst();
    }

    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 2: {
                arr_object[0] = "kind";
                break;
            }
            case 6: 
            case 9: {
                arr_object[0] = "memberKind";
                break;
            }
            case 1: 
            case 5: 
            case 8: 
            case 11: {
                arr_object[0] = "modality";
                break;
            }
            default: {
                arr_object[0] = "visibility";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch(v) {
            case 3: {
                arr_object[2] = "getConstructorFlags";
                break;
            }
            case 4: 
            case 5: 
            case 6: {
                arr_object[2] = "getFunctionFlags";
                break;
            }
            case 7: 
            case 8: 
            case 9: {
                arr_object[2] = "getPropertyFlags";
                break;
            }
            case 10: 
            case 11: {
                arr_object[2] = "getAccessorFlags";
                break;
            }
            default: {
                arr_object[2] = "getClassFlags";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    public static int getAccessorFlags(boolean z, ProtoBuf.Visibility protoBuf$Visibility0, ProtoBuf.Modality protoBuf$Modality0, boolean z1, boolean z2, boolean z3) {
        if(protoBuf$Visibility0 != null) {
            if(protoBuf$Modality0 != null) {
                return f.HAS_ANNOTATIONS.toFlags(Boolean.valueOf(z)) | f.MODALITY.toFlags(protoBuf$Modality0) | f.VISIBILITY.toFlags(protoBuf$Visibility0) | f.IS_NOT_DEFAULT.toFlags(Boolean.valueOf(z1)) | f.IS_EXTERNAL_ACCESSOR.toFlags(Boolean.valueOf(z2)) | f.IS_INLINE_ACCESSOR.toFlags(Boolean.valueOf(z3));
            }
            f.a(11);
            throw null;
        }
        f.a(10);
        throw null;
    }
}

