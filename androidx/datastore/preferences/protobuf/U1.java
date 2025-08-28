package androidx.datastore.preferences.protobuf;

public abstract class u1 {
    public static final s1 a;
    public static final t1 b;

    static {
        s1 s10 = null;
        try {
            s10 = (s1)Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        }
        catch(Exception unused_ex) {
        }
        u1.a = s10;
        u1.b = new t1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }
}

