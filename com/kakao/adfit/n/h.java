package com.kakao.adfit.n;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;

final class h extends a {
    static class com.kakao.adfit.n.h.a {
        private final Rect a;
        private float b;

        public com.kakao.adfit.n.h.a(Rect rect0) {
            this(rect0, 0.0f);
        }

        public com.kakao.adfit.n.h.a(Rect rect0, float f) {
            super();
            this.a = rect0;
            this.b = f;
        }

        public static float a(com.kakao.adfit.n.h.a h$a0, float f) {
            h$a0.b = f;
            return f;
        }

        public static Rect a(com.kakao.adfit.n.h.a h$a0) {
            return h$a0.a;
        }

        public static float b(com.kakao.adfit.n.h.a h$a0) {
            return h$a0.b;
        }
    }

    private final List a;
    private final Rect b;
    private final Rect c;
    private final float d;

    public h(Rect rect0, float f) {
        super();
        ArrayList arrayList0 = new ArrayList();
        this.a = arrayList0;
        this.b = new Rect();
        this.c = new Rect();
        arrayList0.add(new com.kakao.adfit.n.h.a(new Rect(rect0)));
        this.d = f;
    }

    public static float a(float f, float f1) {
        return (1.0f - f) * f1 + f;
    }

    @Override  // com.kakao.adfit.n.i0$a
    public int a() {
        int v = 0;
        for(Object object0: this.a) {
            Rect rect0 = com.kakao.adfit.n.h.a.a(((com.kakao.adfit.n.h.a)object0));
            int v1 = rect0.width();
            v += rect0.height() * v1;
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
            com.kakao.adfit.n.h.a h$a0 = (com.kakao.adfit.n.h.a)list0.get(v3);
            Rect rect2 = com.kakao.adfit.n.h.a.a(h$a0);
            if(rect1.intersect(rect2)) {
                Rect rect3 = this.c;
                int v4 = rect2.top;
                int v5 = rect1.top;
                if(v4 < v5) {
                    rect3.set(rect2.left, v4, rect2.right, v5);
                }
                if(rect2.bottom > rect1.bottom) {
                    if(!rect3.isEmpty()) {
                        list0.add(new com.kakao.adfit.n.h.a(new Rect(rect3), com.kakao.adfit.n.h.a.b(h$a0)));
                    }
                    rect3.set(rect2.left, rect1.bottom, rect2.right, rect2.bottom);
                }
                if(rect2.left < rect1.left) {
                    if(!rect3.isEmpty()) {
                        list0.add(new com.kakao.adfit.n.h.a(new Rect(rect3), com.kakao.adfit.n.h.a.b(h$a0)));
                    }
                    rect3.set(rect2.left, rect1.top, rect1.left, rect1.bottom);
                }
                if(rect2.right > rect1.right) {
                    if(!rect3.isEmpty()) {
                        list0.add(new com.kakao.adfit.n.h.a(new Rect(rect3), com.kakao.adfit.n.h.a.b(h$a0)));
                    }
                    rect3.set(rect1.right, rect1.top, rect2.right, rect1.bottom);
                }
                float f = h.a(com.kakao.adfit.n.h.a.b(h$a0), h.e(view0));
                if(f <= this.d) {
                    if(!rect3.isEmpty()) {
                        list0.add(new com.kakao.adfit.n.h.a(new Rect(rect3), com.kakao.adfit.n.h.a.b(h$a0)));
                        rect3.setEmpty();
                    }
                    rect2.set(rect1);
                    com.kakao.adfit.n.h.a.a(h$a0, f);
                }
                else if(rect3.isEmpty()) {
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

    private static float d(View view0) {
        float f = view0.getAlpha();
        for(ViewParent viewParent0 = view0.getParent(); f > 0.0f && viewParent0 instanceof View; viewParent0 = ((View)viewParent0).getParent()) {
            f *= ((View)viewParent0).getAlpha();
        }
        return f;
    }

    private static float e(View view0) {
        Drawable drawable0 = view0.getBackground();
        float f = 1.0f;
        if(drawable0 != null) {
            float f1 = ((float)drawable0.getAlpha()) / 255.0f;
            Drawable drawable1 = a.b(view0);
            return drawable1 == null ? f1 * h.d(view0) : z.a(1.0f, f1, ((float)drawable1.getAlpha()) / 255.0f, f1) * h.d(view0);
        }
        Drawable drawable2 = a.b(view0);
        if(drawable2 != null) {
            f = ((float)drawable2.getAlpha()) / 255.0f;
        }
        return f * h.d(view0);
    }
}

