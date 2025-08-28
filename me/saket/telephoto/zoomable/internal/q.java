package me.saket.telephoto.zoomable.internal;

import O.i;

public interface q {
    void transformBy-0DeBYlg(float arg1, long arg2, float arg3, long arg4);

    static void transformBy-0DeBYlg$default(q q0, float f, long v, float f1, long v1, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transformBy-0DeBYlg");
        }
        if((v2 & 1) != 0) {
            f = 1.0f;
        }
        if((v2 & 2) != 0) {
            v = i.Companion.getZero-F1C5BW0();
        }
        if((v2 & 4) != 0) {
            f1 = 0.0f;
        }
        if((v2 & 8) != 0) {
            v1 = i.Companion.getZero-F1C5BW0();
        }
        ((a)q0).transformBy-0DeBYlg(f, v, f1, v1);
    }
}

