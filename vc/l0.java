package Vc;

import U7.a;
import androidx.compose.runtime.D0;
import kotlin.L;

public final class l0 implements a {
    public final int b;
    public final D0 c;

    public l0(D0 d00, int v) {
        this.b = v;
        this.c = d00;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                this.c.setValue(Boolean.TRUE);
                return L.INSTANCE;
            }
            case 1: {
                this.c.setValue(Boolean.FALSE);
                return L.INSTANCE;
            }
            case 2: {
                this.c.setValue(Boolean.TRUE);
                return L.INSTANCE;
            }
            case 3: {
                this.c.setValue(Boolean.FALSE);
                return L.INSTANCE;
            }
            case 4: {
                this.c.setValue(Boolean.FALSE);
                return L.INSTANCE;
            }
            case 5: {
                this.c.setValue(Boolean.FALSE);
                return L.INSTANCE;
            }
            case 6: {
                this.c.setValue(Boolean.TRUE);
                return L.INSTANCE;
            }
            default: {
                this.c.setValue(Boolean.FALSE);
                return L.INSTANCE;
            }
        }
    }
}

