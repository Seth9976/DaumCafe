package androidx.datastore.preferences;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class PreferencesProto.Value.ValueCase extends Enum {
    private static final PreferencesProto.Value.ValueCase[] $VALUES;
    public static final enum PreferencesProto.Value.ValueCase BOOLEAN;
    public static final enum PreferencesProto.Value.ValueCase BYTES;
    public static final enum PreferencesProto.Value.ValueCase DOUBLE;
    public static final enum PreferencesProto.Value.ValueCase FLOAT;
    public static final enum PreferencesProto.Value.ValueCase INTEGER;
    public static final enum PreferencesProto.Value.ValueCase LONG;
    public static final enum PreferencesProto.Value.ValueCase STRING;
    public static final enum PreferencesProto.Value.ValueCase STRING_SET;
    public static final enum PreferencesProto.Value.ValueCase VALUE_NOT_SET;
    private final int value;

    private static PreferencesProto.Value.ValueCase[] $values() [...] // Inlined contents

    static {
        PreferencesProto.Value.ValueCase.BOOLEAN = new PreferencesProto.Value.ValueCase("BOOLEAN", 0, 1);
        PreferencesProto.Value.ValueCase.FLOAT = new PreferencesProto.Value.ValueCase("FLOAT", 1, 2);
        PreferencesProto.Value.ValueCase.INTEGER = new PreferencesProto.Value.ValueCase("INTEGER", 2, 3);
        PreferencesProto.Value.ValueCase.LONG = new PreferencesProto.Value.ValueCase("LONG", 3, 4);
        PreferencesProto.Value.ValueCase.STRING = new PreferencesProto.Value.ValueCase("STRING", 4, 5);
        PreferencesProto.Value.ValueCase.STRING_SET = new PreferencesProto.Value.ValueCase("STRING_SET", 5, 6);
        PreferencesProto.Value.ValueCase.DOUBLE = new PreferencesProto.Value.ValueCase("DOUBLE", 6, 7);
        PreferencesProto.Value.ValueCase.BYTES = new PreferencesProto.Value.ValueCase("BYTES", 7, 8);
        PreferencesProto.Value.ValueCase.VALUE_NOT_SET = new PreferencesProto.Value.ValueCase("VALUE_NOT_SET", 8, 0);
        PreferencesProto.Value.ValueCase.$VALUES = new PreferencesProto.Value.ValueCase[]{PreferencesProto.Value.ValueCase.BOOLEAN, PreferencesProto.Value.ValueCase.FLOAT, PreferencesProto.Value.ValueCase.INTEGER, PreferencesProto.Value.ValueCase.LONG, PreferencesProto.Value.ValueCase.STRING, PreferencesProto.Value.ValueCase.STRING_SET, PreferencesProto.Value.ValueCase.DOUBLE, PreferencesProto.Value.ValueCase.BYTES, PreferencesProto.Value.ValueCase.VALUE_NOT_SET};
    }

    private PreferencesProto.Value.ValueCase(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static PreferencesProto.Value.ValueCase forNumber(int v) {
        switch(v) {
            case 0: {
                return PreferencesProto.Value.ValueCase.VALUE_NOT_SET;
            }
            case 1: {
                return PreferencesProto.Value.ValueCase.BOOLEAN;
            }
            case 2: {
                return PreferencesProto.Value.ValueCase.FLOAT;
            }
            case 3: {
                return PreferencesProto.Value.ValueCase.INTEGER;
            }
            case 4: {
                return PreferencesProto.Value.ValueCase.LONG;
            }
            case 5: {
                return PreferencesProto.Value.ValueCase.STRING;
            }
            case 6: {
                return PreferencesProto.Value.ValueCase.STRING_SET;
            }
            case 7: {
                return PreferencesProto.Value.ValueCase.DOUBLE;
            }
            case 8: {
                return PreferencesProto.Value.ValueCase.BYTES;
            }
            default: {
                return null;
            }
        }
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static PreferencesProto.Value.ValueCase valueOf(int v) {
        return PreferencesProto.Value.ValueCase.forNumber(v);
    }

    public static PreferencesProto.Value.ValueCase valueOf(String s) {
        return (PreferencesProto.Value.ValueCase)Enum.valueOf(PreferencesProto.Value.ValueCase.class, s);
    }

    public static PreferencesProto.Value.ValueCase[] values() {
        return (PreferencesProto.Value.ValueCase[])PreferencesProto.Value.ValueCase.$VALUES.clone();
    }
}

