package N;

import kotlin.jvm.internal.s;

public final class k {
    public k(s s0) {
        super();
    }

    public final int from-LGGHU18$ui_release(int v) {
        switch(v) {
            case 0: {
                return this.getNone-A48pgw8();
            }
            case 1: {
                return this.getText-A48pgw8();
            }
            case 2: {
                return this.getToggle-A48pgw8();
            }
            case 3: {
                return this.getList-A48pgw8();
            }
            case 4: {
                return this.getDate-A48pgw8();
            }
            default: {
                throw new IllegalArgumentException("Invalid autofill type value: " + v);
            }
        }
    }

    public final int getDate-A48pgw8() {
        return l.d;
    }

    public final int getList-A48pgw8() {
        return l.c;
    }

    public final int getNone-A48pgw8() {
        return l.f;
    }

    public final int getText-A48pgw8() {
        return l.b;
    }

    public final int getToggle-A48pgw8() {
        return l.e;
    }
}

