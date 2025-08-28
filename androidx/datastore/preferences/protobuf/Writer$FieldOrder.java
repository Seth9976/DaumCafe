package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Writer.FieldOrder extends Enum {
    private static final Writer.FieldOrder[] $VALUES;
    public static final enum Writer.FieldOrder ASCENDING;
    public static final enum Writer.FieldOrder DESCENDING;

    static {
        Writer.FieldOrder.ASCENDING = new Writer.FieldOrder("ASCENDING", 0);
        Writer.FieldOrder.DESCENDING = new Writer.FieldOrder("DESCENDING", 1);
        Writer.FieldOrder.$VALUES = new Writer.FieldOrder[]{Writer.FieldOrder.ASCENDING, Writer.FieldOrder.DESCENDING};
    }

    private Writer.FieldOrder(String s, int v) {
        super(s, v);
    }

    public static Writer.FieldOrder valueOf(String s) {
        return (Writer.FieldOrder)Enum.valueOf(Writer.FieldOrder.class, s);
    }

    public static Writer.FieldOrder[] values() {
        return (Writer.FieldOrder[])Writer.FieldOrder.$VALUES.clone();
    }
}

