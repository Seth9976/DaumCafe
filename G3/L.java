package g3;

import I7.a;
import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.b;

public final class l implements b {
    public final a a;
    public final a b;
    public final a c;

    public l(a a0, a a1, a a2) {
        super();
        this.a = a0;
        this.b = a1;
        this.c = a2;
    }

    public static l create(a a0, a a1, a a2) {
        return new l(a0, a1, a2);
    }

    public k get() {
        return l.newInstance(((Context)this.a.get()), ((p3.a)this.b.get()), ((p3.a)this.c.get()));
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static k newInstance(Context context0, p3.a a0, p3.a a1) {
        return new k(context0, a0, a1);
    }
}

