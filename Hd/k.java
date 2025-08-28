package hd;

import U7.l;
import androidx.compose.foundation.text.z;
import androidx.compose.ui.text.input.Y;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class k implements l {
    public final int b;
    public final i c;
    public final l d;

    public k(i i0, l l0, int v) {
        this.b = v;
        this.c = i0;
        this.d = l0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((Y)object0), "it");
            if(this.c.getHasFocus()) {
                this.d.invoke(((Y)object0));
            }
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((z)object0), "$this$KeyboardActions");
        i i0 = this.c;
        if(i0.getQuery().getText().length() > 0) {
            String s = i0.getQuery().getText();
            this.d.invoke(s);
        }
        return L.INSTANCE;
    }
}

