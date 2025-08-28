package retrofit2;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.d0;
import okhttp3.q;
import okhttp3.t0;

public final class f0 {
    public final Y a;
    public q b;
    public d0 c;
    public final ArrayList d;
    public final ArrayList e;
    public Executor f;
    public boolean g;

    public f0() {
        super();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.a = Y.b;
    }

    public f0(g0 g00) {
        super();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.a = Y.b;
        this.b = g00.b;
        this.c = g00.c;
        List list0 = g00.d;
        int v = list0.size();
        Y.b.getClass();
        for(int v1 = 1; v1 < v - 1; ++v1) {
            r r0 = (r)list0.get(v1);
            this.d.add(r0);
        }
        List list1 = g00.e;
        int v2 = list1.size();
        this.a.getClass();
        for(int v3 = 0; v3 < v2 - 2; ++v3) {
            i i0 = (i)list1.get(v3);
            this.e.add(i0);
        }
        this.f = g00.f;
        this.g = g00.g;
    }

    public f0 addCallAdapterFactory(i i0) {
        Objects.requireNonNull(i0, "factory == null");
        this.e.add(i0);
        return this;
    }

    public f0 addConverterFactory(r r0) {
        Objects.requireNonNull(r0, "factory == null");
        this.d.add(r0);
        return this;
    }

    public f0 baseUrl(String s) {
        Objects.requireNonNull(s, "baseUrl == null");
        return this.baseUrl(d0.get(s));
    }

    public f0 baseUrl(URL uRL0) {
        Objects.requireNonNull(uRL0, "baseUrl == null");
        return this.baseUrl(d0.get(uRL0.toString()));
    }

    public f0 baseUrl(d0 d00) {
        Objects.requireNonNull(d00, "baseUrl == null");
        List list0 = d00.pathSegments();
        if(!"".equals(list0.get(list0.size() - 1))) {
            throw new IllegalArgumentException("baseUrl must end in /: " + d00);
        }
        this.c = d00;
        return this;
    }

    public g0 build() {
        if(this.c == null) {
            throw new IllegalStateException("Base URL required.");
        }
        q q0 = this.b;
        if(q0 == null) {
            q0 = new t0();
        }
        Executor executor0 = this.f;
        Y y0 = this.a;
        if(executor0 == null) {
            executor0 = y0.defaultCallbackExecutor();
        }
        ArrayList arrayList0 = new ArrayList(this.e);
        y0.getClass();
        w w0 = new w(executor0);
        arrayList0.addAll(Arrays.asList(new i[]{retrofit2.q.a, w0}));
        ArrayList arrayList1 = new ArrayList(this.d.size() + 2);
        g g0 = new g();  // 初始化器: Lretrofit2/r;-><init>()V
        g0.a = true;
        arrayList1.add(g0);
        arrayList1.addAll(this.d);
        arrayList1.addAll(Collections.singletonList(J.a));
        return new g0(q0, this.c, Collections.unmodifiableList(arrayList1), Collections.unmodifiableList(arrayList0), executor0, this.g);
    }

    public List callAdapterFactories() {
        return this.e;
    }

    public f0 callFactory(q q0) {
        Objects.requireNonNull(q0, "factory == null");
        this.b = q0;
        return this;
    }

    public f0 callbackExecutor(Executor executor0) {
        Objects.requireNonNull(executor0, "executor == null");
        this.f = executor0;
        return this;
    }

    public f0 client(t0 t00) {
        Objects.requireNonNull(t00, "client == null");
        return this.callFactory(t00);
    }

    public List converterFactories() {
        return this.d;
    }

    public f0 validateEagerly(boolean z) {
        this.g = z;
        return this;
    }
}

