package l9;

import U7.a;
import android.widget.TextView;
import kotlin.L;

public final class d implements a {
    public final int b;
    public final e c;

    public d(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            TextView textView0 = this.c.getComment();
            this.c.n.onClick(textView0);
            return L.INSTANCE;
        }
        this.c.n.onClick(this.c);
        return L.INSTANCE;
    }
}

