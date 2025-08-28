package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;

public abstract class e {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ClassKind.values().length];
        try {
            arr_v[ClassKind.CLASS.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ClassKind.INTERFACE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ClassKind.ENUM_CLASS.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ClassKind.OBJECT.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ClassKind.ENUM_ENTRY.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        e.$EnumSwitchMapping$0 = arr_v;
    }
}

