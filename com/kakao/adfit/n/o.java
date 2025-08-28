package com.kakao.adfit.n;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

final class o extends a {
    private final List a;
    private final Rect b;
    private final Rect c;

    public o(Rect rect0) {
        super();
        ArrayList arrayList0 = new ArrayList();
        this.a = arrayList0;
        this.b = new Rect();
        this.c = new Rect();
        arrayList0.add(new Rect(rect0));
    }

    @Override  // com.kakao.adfit.n.i0$a
    public int a() {
        int v = 0;
        for(Object object0: this.a) {
            int v1 = ((Rect)object0).width();
            v += ((Rect)object0).height() * v1;
        }
        return v;
    }

    @Override  // com.kakao.adfit.n.f0$a
    public void a(View view0, Rect rect0) {
        Rect rect1 = this.b;
        rect1.set(rect0);
        List list0 = this.a;
        int v = list0.size() - 1;
        int v1 = rect1.width();
        int v2 = rect1.height() * v1;
        for(int v3 = 0; v3 <= v; ++v3) {
            Rect rect2 = (Rect)list0.get(v3);
            if(rect1.intersect(rect2)) {
                Rect rect3 = this.c;
                int v4 = rect2.top;
                int v5 = rect1.top;
                if(v4 < v5) {
                    rect3.set(rect2.left, v4, rect2.right, v5);
                }
                if(rect2.bottom > rect1.bottom) {
                    if(!rect3.isEmpty()) {
                        list0.add(new Rect(rect3));
                    }
                    rect3.set(rect2.left, rect1.bottom, rect2.right, rect2.bottom);
                }
                if(rect2.left < rect1.left) {
                    if(!rect3.isEmpty()) {
                        list0.add(new Rect(rect3));
                    }
                    rect3.set(rect2.left, rect1.top, rect1.left, rect1.bottom);
                }
                if(rect2.right > rect1.right) {
                    if(!rect3.isEmpty()) {
                        list0.add(new Rect(rect3));
                    }
                    rect3.set(rect1.right, rect1.top, rect2.right, rect1.bottom);
                }
                if(rect3.isEmpty()) {
                    list0.remove(v3);
                    --v;
                    --v3;
                }
                else {
                    rect2.set(rect3);
                    rect3.setEmpty();
                }
                int v6 = rect1.width();
                v2 -= rect1.height() * v6;
                if(v2 <= 0) {
                    return;
                }
                rect1.set(rect0);
            }
        }
    }
}

