package com.kakao.adfit.n;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

public abstract class i0 {
    static abstract class a implements com.kakao.adfit.n.f0.a {
        public a() {
            super();
        }

        private static boolean a(Drawable drawable0) {
            return drawable0 != null && drawable0.getAlpha() > 0;
        }

        public abstract int a();

        @Override  // com.kakao.adfit.n.f0$a
        public boolean a(View view0) {
            if(view0.getVisibility() != 0) {
                return true;
            }
            return view0.getAlpha() <= 0.0f ? true : view0.getClass() == View.class && a.c(view0);
        }

        @Override  // com.kakao.adfit.n.f0$a
        public boolean a(ViewGroup viewGroup0) {
            return a.c(viewGroup0);
        }

        public static Drawable b(View view0) {
            return view0.getForeground();
        }

        // 去混淆评级： 低(30)
        private static boolean c(View view0) {
            return a.a(view0.getBackground()) ? false : !a.a(a.b(view0));
        }
    }

    public static float a(View view0, float f) {
        int v = view0.getWidth();
        int v1 = view0.getHeight();
        if(v > 0 && v1 > 0) {
            View view1 = view0;
            while(view1.getVisibility() == 0 && view1.getAlpha() > 0.0f) {
                ViewParent viewParent0 = view1.getParent();
                if(viewParent0 instanceof View) {
                    view1 = (View)viewParent0;
                }
                else {
                    Rect rect0 = new Rect();
                    if(!view0.getGlobalVisibleRect(rect0, null)) {
                        return 0.0f;
                    }
                    Display display0 = view0.getDisplay();
                    if(display0 == null) {
                        return 0.0f;
                    }
                    Point point0 = j.b(display0);
                    int[] arr_v = new int[2];
                    view0.getRootView().getLocationOnScreen(arr_v);
                    if(!rect0.intersect(-arr_v[0], -arr_v[1], point0.x - arr_v[0], point0.y - arr_v[1])) {
                        return 0.0f;
                    }
                    o o0 = f <= 0.0f ? new o(rect0) : new h(rect0, f);
                    try {
                        f0.a(view0, rect0, o0);
                        return ((float)o0.a()) / ((float)(v * v1));
                    }
                    catch(Throwable throwable0) {
                        f.a(("Failed to get viewable ratio: " + throwable0), throwable0);
                        return ((float)o0.a()) / ((float)(v * v1));
                    }
                }
            }
        }
        return 0.0f;
    }

    public static float a(View view0, int v, int v1, float f) {
        return view0.getWidth() < v || view0.getHeight() < v1 ? 0.0f : i0.a(view0, f);
    }
}

