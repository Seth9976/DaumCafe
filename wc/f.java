package Wc;

import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;

public final class f implements p {
    public final int b;
    public final q c;
    public final Y0 d;

    public f(q q0, Y0 y00, int v) {
        this.b = v;
        this.c = q0;
        this.d = y00;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        int v = (int)(((Integer)object1));
        switch(this.b) {
            case 0: {
                if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                this.c.invoke(this.d, ((o)object0), 0);
                return L.INSTANCE;
            }
            case 1: {
                if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                this.c.invoke(this.d, ((o)object0), 0);
                return L.INSTANCE;
            }
            case 2: {
                if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                this.c.invoke(this.d, ((o)object0), 0);
                return L.INSTANCE;
            }
            default: {
                if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                this.c.invoke(this.d, ((o)object0), 0);
                return L.INSTANCE;
            }
        }
    }
}

