package androidx.recyclerview.widget;

import java.util.ArrayList;

public final class g0 implements Runnable {
    public final f0 b;
    public final int c;
    public final o0 d;

    public g0(o0 o00, f0 f00, int v) {
        super();
        this.d = o00;
        this.b = f00;
        this.c = v;
    }

    @Override
    public void run() {
        o0 o00 = this.d;
        if(o00.r != null && o00.r.isAttachedToWindow()) {
            f0 f00 = this.b;
            if(!f00.l) {
                z1 z10 = f00.f;
                if(z10.getAbsoluteAdapterPosition() != -1) {
                    Y0 y00 = o00.r.getItemAnimator();
                    if(y00 == null || !y00.isRunning(null)) {
                        ArrayList arrayList0 = o00.p;
                        int v = arrayList0.size();
                        for(int v1 = 0; v1 < v; ++v1) {
                            if(!((m0)arrayList0.get(v1)).m) {
                                o00.r.post(this);
                                return;
                            }
                        }
                        o00.m.onSwiped(z10, this.c);
                        return;
                    }
                    o00.r.post(this);
                }
            }
        }
    }
}

