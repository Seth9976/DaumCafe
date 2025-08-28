package n3;

import I7.a;
import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.b;

public final class w implements b {
    public final a a;
    public final a b;
    public final a c;

    public w(a a0, a a1, a a2) {
        super();
        this.a = a0;
        this.b = a1;
        this.c = a2;
    }

    public static w create(a a0, a a1, a a2) {
        return new w(a0, a1, a2);
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public v get() {
        return w.newInstance(((Context)this.a.get()), ((String)this.b.get()), ((int)(((Integer)this.c.get()))));
    }

    public static v newInstance(Context context0, String s, int v) {
        return new v(context0, s, v);
    }
}

