package m3;

import com.google.android.datatransport.Priority;
import java.util.HashMap;
import p3.a;

public final class f {
    public a a;
    public HashMap b;

    public f() {
        super();
        this.b = new HashMap();
    }

    public f addConfig(Priority priority0, h h0) {
        this.b.put(priority0, h0);
        return this;
    }

    public i build() {
        if(this.a == null) {
            throw new NullPointerException("missing required property: clock");
        }
        if(this.b.keySet().size() < Priority.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        HashMap hashMap0 = this.b;
        this.b = new HashMap();
        return new b(this.a, hashMap0);
    }

    public f setClock(a a0) {
        this.a = a0;
        return this;
    }
}

