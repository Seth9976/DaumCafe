package androidx.compose.foundation.lazy.layout;

import U7.l;

public interface h {
    void forEach(int arg1, int arg2, l arg3);

    static void forEach$default(h h0, int v, int v1, l l0, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forEach");
        }
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = ((i0)h0).getSize() - 1;
        }
        ((i0)h0).forEach(v, v1, l0);
    }

    g get(int arg1);

    int getSize();
}

