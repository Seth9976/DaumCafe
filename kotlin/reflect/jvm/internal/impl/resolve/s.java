package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.Modality;

public abstract class s {
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        int[] arr_v = new int[Modality.values().length];
        s.c = arr_v;
        try {
            arr_v[Modality.FINAL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.c[Modality.SEALED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.c[Modality.OPEN.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.c[Modality.ABSTRACT.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v1 = new int[OverridingUtil.OverrideCompatibilityInfo.Result.values().length];
        s.b = arr_v1;
        try {
            arr_v1[OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.b[OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.b[OverridingUtil.OverrideCompatibilityInfo.Result.INCOMPATIBLE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v2 = new int[ExternalOverridabilityCondition.Result.values().length];
        s.a = arr_v2;
        try {
            arr_v2[ExternalOverridabilityCondition.Result.OVERRIDABLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.a[ExternalOverridabilityCondition.Result.CONFLICT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.a[ExternalOverridabilityCondition.Result.INCOMPATIBLE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.a[ExternalOverridabilityCondition.Result.UNKNOWN.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

