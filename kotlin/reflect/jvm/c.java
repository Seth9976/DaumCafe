package kotlin.reflect.jvm;

import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;

public abstract class c {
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
        c.$EnumSwitchMapping$0 = arr_v;
    }
}

