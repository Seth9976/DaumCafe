package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke;

public abstract class d {
    public static final int[] a;

    static {
        int[] arr_v = new int[GeneratedMessageLite.MethodToInvoke.values().length];
        d.a = arr_v;
        try {
            arr_v[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            d.a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            d.a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            d.a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            d.a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            d.a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            d.a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

