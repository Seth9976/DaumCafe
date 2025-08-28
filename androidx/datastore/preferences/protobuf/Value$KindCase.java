package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Value.KindCase extends Enum {
    private static final Value.KindCase[] $VALUES;
    public static final enum Value.KindCase BOOL_VALUE;
    public static final enum Value.KindCase KIND_NOT_SET;
    public static final enum Value.KindCase LIST_VALUE;
    public static final enum Value.KindCase NULL_VALUE;
    public static final enum Value.KindCase NUMBER_VALUE;
    public static final enum Value.KindCase STRING_VALUE;
    public static final enum Value.KindCase STRUCT_VALUE;
    private final int value;

    static {
        Value.KindCase.NULL_VALUE = new Value.KindCase("NULL_VALUE", 0, 1);
        Value.KindCase.NUMBER_VALUE = new Value.KindCase("NUMBER_VALUE", 1, 2);
        Value.KindCase.STRING_VALUE = new Value.KindCase("STRING_VALUE", 2, 3);
        Value.KindCase.BOOL_VALUE = new Value.KindCase("BOOL_VALUE", 3, 4);
        Value.KindCase.STRUCT_VALUE = new Value.KindCase("STRUCT_VALUE", 4, 5);
        Value.KindCase.LIST_VALUE = new Value.KindCase("LIST_VALUE", 5, 6);
        Value.KindCase.KIND_NOT_SET = new Value.KindCase("KIND_NOT_SET", 6, 0);
        Value.KindCase.$VALUES = new Value.KindCase[]{Value.KindCase.NULL_VALUE, Value.KindCase.NUMBER_VALUE, Value.KindCase.STRING_VALUE, Value.KindCase.BOOL_VALUE, Value.KindCase.STRUCT_VALUE, Value.KindCase.LIST_VALUE, Value.KindCase.KIND_NOT_SET};
    }

    private Value.KindCase(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static Value.KindCase forNumber(int v) {
        switch(v) {
            case 0: {
                return Value.KindCase.KIND_NOT_SET;
            }
            case 1: {
                return Value.KindCase.NULL_VALUE;
            }
            case 2: {
                return Value.KindCase.NUMBER_VALUE;
            }
            case 3: {
                return Value.KindCase.STRING_VALUE;
            }
            case 4: {
                return Value.KindCase.BOOL_VALUE;
            }
            case 5: {
                return Value.KindCase.STRUCT_VALUE;
            }
            case 6: {
                return Value.KindCase.LIST_VALUE;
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
    public static Value.KindCase valueOf(int v) {
        return Value.KindCase.forNumber(v);
    }

    public static Value.KindCase valueOf(String s) {
        return (Value.KindCase)Enum.valueOf(Value.KindCase.class, s);
    }

    public static Value.KindCase[] values() {
        return (Value.KindCase[])Value.KindCase.$VALUES.clone();
    }
}

