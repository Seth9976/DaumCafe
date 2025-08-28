package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;

public abstract class t {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[KotlinClassHeader.Kind.values().length];
        try {
            arr_v[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[KotlinClassHeader.Kind.SYNTHETIC_CLASS.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[KotlinClassHeader.Kind.UNKNOWN.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[KotlinClassHeader.Kind.CLASS.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        t.$EnumSwitchMapping$0 = arr_v;
    }
}

