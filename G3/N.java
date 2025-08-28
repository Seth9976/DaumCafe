package g3;

import I7.a;
import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.b;

public final class n implements b {
    public final a a;
    public final a b;

    public n(a a0, a a1) {
        super();
        this.a = a0;
        this.b = a1;
    }

    public static n create(a a0, a a1) {
        return new n(a0, a1);
    }

    public m get() {
        return n.newInstance(((Context)this.a.get()), this.b.get());
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static m newInstance(Context context0, Object object0) {
        return new m(context0, ((k)object0));
    }
}

