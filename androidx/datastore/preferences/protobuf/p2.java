package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;

public final class p2 {
    public final ArrayList a;
    public ProtoSyntax b;
    public boolean c;
    public boolean d;
    public int[] e;
    public Object f;

    public p2() {
        super();
        this.e = null;
        this.a = new ArrayList();
    }

    public p2(int v) {
        super();
        this.e = null;
        this.a = new ArrayList(v);
    }

    public q2 build() {
        if(this.c) {
            throw new IllegalStateException("Builder can only build once");
        }
        if(this.b == null) {
            throw new IllegalStateException("Must specify a proto syntax");
        }
        this.c = true;
        Collections.sort(this.a);
        return new q2(this.b, this.d, this.e, ((K0[])this.a.toArray(new K0[0])), this.f);
    }

    public void withCheckInitialized(int[] arr_v) {
        this.e = arr_v;
    }

    public void withDefaultInstance(Object object0) {
        this.f = object0;
    }

    public void withField(K0 k00) {
        if(this.c) {
            throw new IllegalStateException("Builder can only build once");
        }
        this.a.add(k00);
    }

    public void withMessageSetWireFormat(boolean z) {
        this.d = z;
    }

    public void withSyntax(ProtoSyntax protoSyntax0) {
        j1.a(protoSyntax0, "syntax");
        this.b = protoSyntax0;
    }
}

