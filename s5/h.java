package s5;

import android.animation.ValueAnimator;
import android.os.Handler.Callback;
import android.os.Message;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.G0;
import com.google.android.material.snackbar.BaseTransientBottomBar.Behavior;
import java.util.List;
import q0.f;

public final class h implements Handler.Callback {
    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
        switch(message0.what) {
            case 0: {
                v v0 = (v)message0.obj;
                u u0 = v0.i;
                if(u0.getParent() == null) {
                    ViewGroup.LayoutParams viewGroup$LayoutParams0 = u0.getLayoutParams();
                    if(viewGroup$LayoutParams0 instanceof f) {
                        BaseTransientBottomBar.Behavior baseTransientBottomBar$Behavior0 = v0.x == null ? new BaseTransientBottomBar.Behavior() : v0.x;
                        baseTransientBottomBar$Behavior0.m.setBaseTransientBottomBar(v0);
                        baseTransientBottomBar$Behavior0.setListener(new n(v0));
                        ((f)viewGroup$LayoutParams0).setBehavior(baseTransientBottomBar$Behavior0);
                        if(v0.getAnchorView() == null) {
                            ((f)viewGroup$LayoutParams0).insetEdge = 80;
                        }
                    }
                    u0.l = true;
                    v0.g.addView(u0);
                    u0.l = false;
                    v0.c();
                    u0.setVisibility(4);
                }
                if(G0.isLaidOut(u0)) {
                    v0.d();
                    return true;
                }
                v0.v = true;
                return true;
            }
            case 1: {
                v v1 = (v)message0.obj;
                int v2 = message0.arg1;
                AccessibilityManager accessibilityManager0 = v1.y;
                if(accessibilityManager0 == null) {
                label_29:
                    u u1 = v1.i;
                    if(u1.getVisibility() == 0) {
                        if(u1.getAnimationMode() == 1) {
                            ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
                            valueAnimator0.setInterpolator(v1.d);
                            valueAnimator0.addUpdateListener(new b(v1));
                            valueAnimator0.setDuration(((long)v1.b));
                            valueAnimator0.addListener(new a(v1, v2));
                            valueAnimator0.start();
                            return true;
                        }
                        ValueAnimator valueAnimator1 = new ValueAnimator();
                        int v3 = u1.getHeight();
                        ViewGroup.LayoutParams viewGroup$LayoutParams1 = u1.getLayoutParams();
                        if(viewGroup$LayoutParams1 instanceof ViewGroup.MarginLayoutParams) {
                            v3 += ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams1).bottomMargin;
                        }
                        valueAnimator1.setIntValues(new int[]{0, v3});
                        valueAnimator1.setInterpolator(v1.e);
                        valueAnimator1.setDuration(((long)v1.c));
                        valueAnimator1.addListener(new s5.f(v1, v2));
                        valueAnimator1.addUpdateListener(new g(v1));
                        valueAnimator1.start();
                        return true;
                    }
                }
                else {
                    List list0 = accessibilityManager0.getEnabledAccessibilityServiceList(1);
                    if(list0 != null && list0.isEmpty()) {
                        goto label_29;
                    }
                }
                v1.a(v2);
                return true;
            }
            default: {
                return false;
            }
        }
    }
}

