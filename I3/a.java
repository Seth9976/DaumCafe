package i3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class a {
    public l a;
    public List b;
    public d c;
    public String d;

    public a() {
        super();
        this.a = null;
        this.b = new ArrayList();
        this.c = null;
        this.d = "";
    }

    public a addLogSourceMetrics(h h0) {
        this.b.add(h0);
        return this;
    }

    public b build() {
        return new b(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
    }

    public a setAppNamespace(String s) {
        this.d = s;
        return this;
    }

    public a setGlobalMetrics(d d0) {
        this.c = d0;
        return this;
    }

    public a setLogSourceMetricsList(List list0) {
        this.b = list0;
        return this;
    }

    public a setWindow(l l0) {
        this.a = l0;
        return this;
    }
}

