package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.Type;

public abstract class d {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Type.values().length];
        try {
            arr_v[Type.BYTE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.CHAR.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.SHORT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.INT.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.LONG.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.FLOAT.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.DOUBLE.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.BOOLEAN.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.STRING.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.CLASS.ordinal()] = 10;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.ENUM.ordinal()] = 11;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.ANNOTATION.ordinal()] = 12;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Type.ARRAY.ordinal()] = 13;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d.$EnumSwitchMapping$0 = arr_v;
    }
}

