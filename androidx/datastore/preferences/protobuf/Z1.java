package androidx.datastore.preferences.protobuf;

public final class z1 implements g2 {
    public final y1 a;
    public static final w1 b;

    static {
        z1.b = new w1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public z1() {
        H1 h10;
        R0 r00;
        try {
            r00 = R0.getInstance();
            h10 = (H1)Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        }
        catch(Exception unused_ex) {
            h10 = z1.b;
        }
        y1 y10 = new y1();  // 初始化器: Ljava/lang/Object;-><init>()V
        y10.a = new H1[]{r00, h10};
        super();
        this.a = y10;
    }

    @Override  // androidx.datastore.preferences.protobuf.g2
    public f2 createSchema(Class class0) {
        C0 c01;
        h2.requireGeneratedMessage(class0);
        G1 g10 = this.a.messageInfoFor(class0);
        boolean z = g10.isMessageSetWireFormat();
        Class class1 = Y0.class;
        if(z) {
            if(class1.isAssignableFrom(class0)) {
                J1 j10 = g10.getDefaultInstance();
                return new O1(h2.unknownFieldSetLiteSchema(), D0.a, j10);
            }
            v2 v20 = h2.unknownFieldSetFullSchema();
            C0 c00 = D0.b;
            if(c00 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            return new O1(v20, c00, g10.getDefaultInstance());
        }
        if(class1.isAssignableFrom(class0)) {
            v2 v21 = h2.unknownFieldSetLiteSchema();
            return x1.a[g10.getSyntax().ordinal()] == 1 ? N1.s(g10, R1.b, u1.b, v21, null, F1.b) : N1.s(g10, R1.b, u1.b, v21, D0.a, F1.b);
        }
        P1 p10 = R1.a;
        s1 s10 = u1.a;
        v2 v22 = h2.unknownFieldSetFullSchema();
        if(x1.a[g10.getSyntax().ordinal()] == 1) {
            c01 = null;
        }
        else {
            c01 = D0.b;
            if(c01 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
        }
        return N1.s(g10, p10, s10, v22, c01, F1.a);
    }
}

