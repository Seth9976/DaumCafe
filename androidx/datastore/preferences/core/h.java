package androidx.datastore.preferences.core;

import androidx.datastore.preferences.PreferencesProto.Value.ValueCase;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[PreferencesProto.Value.ValueCase.values().length];
        try {
            arr_v[PreferencesProto.Value.ValueCase.BOOLEAN.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PreferencesProto.Value.ValueCase.FLOAT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PreferencesProto.Value.ValueCase.DOUBLE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PreferencesProto.Value.ValueCase.INTEGER.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PreferencesProto.Value.ValueCase.LONG.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PreferencesProto.Value.ValueCase.STRING.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PreferencesProto.Value.ValueCase.STRING_SET.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PreferencesProto.Value.ValueCase.BYTES.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PreferencesProto.Value.ValueCase.VALUE_NOT_SET.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

