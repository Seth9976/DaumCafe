package a6;

import F4.b;
import P4.a;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.runtime.J;
import com.google.android.gms.internal.measurement.U3;
import com.google.android.gms.internal.measurement.j5;
import com.google.android.material.internal.V;
import com.google.android.material.tabs.TabLayout;
import u5.m;

public class d implements b, J, U3, n1.b {
    public static RectF a(TabLayout tabLayout0, View view0) {
        if(view0 == null) {
            return new RectF();
        }
        if(!tabLayout0.isTabIndicatorFullWidth() && view0 instanceof m) {
            int v = ((m)view0).getContentWidth();
            int v1 = ((m)view0).getContentHeight();
            int v2 = (int)V.dpToPx(((m)view0).getContext(), 24);
            if(v < v2) {
                v = v2;
            }
            int v3 = ((m)view0).getLeft();
            int v4 = (((m)view0).getRight() + v3) / 2;
            int v5 = ((m)view0).getTop();
            int v6 = (((m)view0).getBottom() + v5) / 2;
            return new RectF(((float)(v4 - v / 2)), ((float)(v6 - v1 / 2)), ((float)(v / 2 + v4)), ((float)(v4 / 2 + v6)));
        }
        return new RectF(((float)view0.getLeft()), ((float)view0.getTop()), ((float)view0.getRight()), ((float)view0.getBottom()));
    }

    public void b(TabLayout tabLayout0, View view0, View view1, float f, Drawable drawable0) {
        RectF rectF0 = d.a(tabLayout0, view0);
        RectF rectF1 = d.a(tabLayout0, view1);
        drawable0.setBounds(a.lerp(((int)rectF0.left), ((int)rectF1.left), f), drawable0.getBounds().top, a.lerp(((int)rectF0.right), ((int)rectF1.right), f), drawable0.getBounds().bottom);
    }

    public static boolean c(byte[] arr_b, int v, int v1) {
        while(v < v1 && arr_b[v] >= 0) {
            ++v;
        }
        if(v < v1) {
            while(v < v1) {
                int v2 = v + 1;
                int v3 = arr_b[v];
                if(v3 < 0) {
                    if(v3 < 0xFFFFFFE0) {
                        if(v2 >= v1) {
                            return v3 == 0;
                        }
                        else if(v3 >= -62) {
                            v += 2;
                            if(arr_b[v2] <= -65) {
                                continue;
                            }
                            return false;
                        }
                    }
                    else if(v3 < -16) {
                        if(v2 >= v1 - 1) {
                            return j5.c(arr_b, v2, v1) == 0;
                        }
                        int v4 = v + 2;
                        int v5 = arr_b[v2];
                        if(v5 <= -65 && (v3 != 0xFFFFFFE0 || v5 >= 0xFFFFFFA0) && (v3 != -19 || v5 < 0xFFFFFFA0)) {
                            v += 3;
                            if(arr_b[v4] <= -65) {
                                continue;
                            }
                            return false;
                        }
                    }
                    else {
                        if(v2 >= v1 - 2) {
                            return j5.c(arr_b, v2, v1) == 0;
                        }
                        int v6 = arr_b[v2];
                        if(v6 <= -65 && v6 + 0x70 + (v3 << 28) >> 30 == 0) {
                            int v7 = v + 3;
                            if(arr_b[v + 2] <= -65) {
                                v += 4;
                                if(arr_b[v7] <= -65) {
                                    continue;
                                }
                                return false;
                            }
                        }
                    }
                    return false;
                }
                v = v2;
            }
        }
        return true;
    }
}

