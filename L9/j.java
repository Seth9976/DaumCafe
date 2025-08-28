package l9;

import U7.a;
import android.widget.TextView;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class j implements a {
    public final int b;
    public final k c;

    public j(k k0, int v) {
        this.b = v;
        this.c = k0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            f f0 = this.c.j;
            TextView textView0 = this.c.g;
            if(textView0 == null) {
                A.throwUninitializedPropertyAccessException("comment");
                textView0 = null;
            }
            f0.onClick(textView0);
            return L.INSTANCE;
        }
        this.c.j.onClick(this.c);
        return L.INSTANCE;
    }
}

