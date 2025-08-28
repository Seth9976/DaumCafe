package aa;

import U7.l;
import kotlin.L;

public final class m implements l {
    public final int b;
    public final w c;

    public m(w w0, int v) {
        this.b = v;
        this.c = w0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ((Boolean)object0).booleanValue();
        if(this.b != 0) {
            this.c.hideSoftKeyboard();
            return L.INSTANCE;
        }
        this.c.hideSoftKeyboard();
        return L.INSTANCE;
    }
}

