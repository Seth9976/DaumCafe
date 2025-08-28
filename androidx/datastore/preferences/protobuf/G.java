package androidx.datastore.preferences.protobuf;

public abstract class g {
    public static final int[] a;

    static {
        int[] arr_v = new int[WireFormat.FieldType.values().length];
        g.a = arr_v;
        try {
            arr_v[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.FLOAT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.INT64.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.UINT64.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.INT32.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.UINT32.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.FIXED64.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.SFIXED64.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.FIXED32.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.BOOL.ordinal()] = 11;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.SINT32.ordinal()] = 12;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.SINT64.ordinal()] = 13;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.ENUM.ordinal()] = 14;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.BYTES.ordinal()] = 15;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.STRING.ordinal()] = 16;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.GROUP.ordinal()] = 17;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

