package kotlin.reflect.jvm.internal.impl.protobuf;

public abstract class l {
    public static final int[] a;
    public static final int[] b;

    static {
        int[] arr_v = new int[WireFormat.FieldType.values().length];
        l.b = arr_v;
        try {
            arr_v[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.FLOAT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.INT64.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.UINT64.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.INT32.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.FIXED64.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.FIXED32.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.BOOL.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.STRING.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.BYTES.ordinal()] = 10;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.UINT32.ordinal()] = 11;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.SFIXED32.ordinal()] = 12;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.SFIXED64.ordinal()] = 13;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.SINT32.ordinal()] = 14;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.SINT64.ordinal()] = 15;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.GROUP.ordinal()] = 16;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.MESSAGE.ordinal()] = 17;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[WireFormat.FieldType.ENUM.ordinal()] = 18;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v1 = new int[WireFormat.JavaType.values().length];
        l.a = arr_v1;
        try {
            arr_v1[WireFormat.JavaType.INT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[WireFormat.JavaType.LONG.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[WireFormat.JavaType.STRING.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[WireFormat.JavaType.ENUM.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

