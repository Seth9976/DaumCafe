package com.kakao.adfit.n;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

public abstract class f0 {
    public interface a {
        void a(View arg1, Rect arg2);

        boolean a(View arg1);

        boolean a(ViewGroup arg1);
    }

    private static void a(Rect rect0, View view0, a f0$a0, Rect rect1) {
        if(f0$a0.a(view0)) {
            return;
        }
        if(view0.getGlobalVisibleRect(rect1, null) && rect1.intersect(rect0) && !rect1.isEmpty()) {
            if(view0 instanceof ViewGroup && f0$a0.a(((ViewGroup)view0))) {
                int v = ((ViewGroup)view0).getChildCount();
                for(int v1 = 0; v1 < v; ++v1) {
                    f0.a(rect0, ((ViewGroup)view0).getChildAt(v1), f0$a0, rect1);
                }
                return;
            }
            f0$a0.a(view0, rect1);
        }
    }

    public static void a(View view0, Rect rect0, a f0$a0) {
        boolean z2;
        ViewParent viewParent0 = view0.getParent();
        Rect rect1 = new Rect();
        while(viewParent0 instanceof ViewGroup) {
            ViewGroup viewGroup0 = (ViewGroup)viewParent0;
            int v = viewGroup0.getChildCount();
            float f = view0.getZ();
            boolean z = v > 1 && e0.a(viewGroup0);
            if(z) {
                int v2 = 0;
                boolean z1 = false;
                while(v2 < v) {
                    int v3 = e0.a(viewGroup0, v2);
                    if(v3 < v) {
                        View view1 = viewGroup0.getChildAt(v3);
                        if(view1 == view0) {
                            z1 = true;
                        }
                        else if(!z1) {
                            if(view1.getZ() > f) {
                                f0.a(rect0, view1, f0$a0, rect1);
                            }
                        }
                        else if(view1.getZ() >= f) {
                            f0.a(rect0, view1, f0$a0, rect1);
                        }
                        ++v2;
                        continue;
                    }
                    z2 = false;
                    goto label_30;
                }
            }
            if(!z) {
                z2 = false;
            label_30:
                for(int v1 = 0; v1 < v; ++v1) {
                    View view2 = viewGroup0.getChildAt(v1);
                    if(view2 == view0) {
                        z2 = true;
                    }
                    else if(!z2) {
                        if(view2.getZ() > f) {
                            f0.a(rect0, view2, f0$a0, rect1);
                        }
                    }
                    else if(view2.getZ() >= f) {
                        f0.a(rect0, view2, f0$a0, rect1);
                    }
                }
            }
            viewParent0 = viewGroup0.getParent();
            view0 = viewGroup0;
        }
    }
}

