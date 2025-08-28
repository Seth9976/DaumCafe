package androidx.datastore.preferences.protobuf;

public final class q2 implements G1 {
    public final ProtoSyntax a;
    public final boolean b;
    public final int[] c;
    public final K0[] d;
    public final J1 e;

    public q2(ProtoSyntax protoSyntax0, boolean z, int[] arr_v, K0[] arr_k0, Object object0) {
        super();
        this.a = protoSyntax0;
        this.b = z;
        this.c = arr_v;
        this.d = arr_k0;
        j1.a(object0, "defaultInstance");
        this.e = (J1)object0;
    }

    public int[] getCheckInitialized() {
        return this.c;
    }

    @Override  // androidx.datastore.preferences.protobuf.G1
    public J1 getDefaultInstance() {
        return this.e;
    }

    public K0[] getFields() {
        return this.d;
    }

    @Override  // androidx.datastore.preferences.protobuf.G1
    public ProtoSyntax getSyntax() {
        return this.a;
    }

    @Override  // androidx.datastore.preferences.protobuf.G1
    public boolean isMessageSetWireFormat() {
        return this.b;
    }

    public static p2 newBuilder() {
        return new p2();
    }

    public static p2 newBuilder(int v) {
        return new p2(v);
    }
}

