package com.google.android.material.internal;

import O4.l;
import Q9.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.G0;
import androidx.core.view.S1;
import f5.a;
import java.util.ArrayList;
import java.util.List;
import u0.h;

public abstract class V {
    public static final int EDGE_TO_EDGE_FLAGS = 0x300;

    public static void addOnGlobalLayoutListener(View view0, ViewTreeObserver.OnGlobalLayoutListener viewTreeObserver$OnGlobalLayoutListener0) {
        if(view0 != null) {
            view0.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserver$OnGlobalLayoutListener0);
        }
    }

    public static Rect calculateOffsetRectFromBounds(View view0, View view1) {
        int[] arr_v = new int[2];
        view1.getLocationOnScreen(arr_v);
        int v = arr_v[0];
        int v1 = arr_v[1];
        int[] arr_v1 = new int[2];
        view0.getLocationOnScreen(arr_v1);
        int v2 = v - arr_v1[0];
        int v3 = v1 - arr_v1[1];
        return new Rect(v2, v3, view1.getWidth() + v2, view1.getHeight() + v3);
    }

    public static Rect calculateRectFromBounds(View view0) {
        return V.calculateRectFromBounds(view0, 0);
    }

    public static Rect calculateRectFromBounds(View view0, int v) {
        return new Rect(view0.getLeft(), view0.getTop() + v, view0.getRight(), view0.getBottom() + v);
    }

    public static void doOnApplyWindowInsets(View view0, AttributeSet attributeSet0, int v, int v1) {
        V.doOnApplyWindowInsets(view0, attributeSet0, v, v1, null);
    }

    public static void doOnApplyWindowInsets(View view0, AttributeSet attributeSet0, int v, int v1, T t0) {
        TypedArray typedArray0 = view0.getContext().obtainStyledAttributes(attributeSet0, l.Insets, v, v1);
        boolean z = typedArray0.getBoolean(l.Insets_paddingBottomSystemWindowInsets, false);
        boolean z1 = typedArray0.getBoolean(l.Insets_paddingLeftSystemWindowInsets, false);
        boolean z2 = typedArray0.getBoolean(l.Insets_paddingRightSystemWindowInsets, false);
        typedArray0.recycle();
        V.doOnApplyWindowInsets(view0, new P(z, z1, z2, t0));
    }

    public static void doOnApplyWindowInsets(View view0, T t0) {
        G0.setOnApplyWindowInsetsListener(view0, new Q(t0, new U(G0.getPaddingStart(view0), view0.getPaddingTop(), G0.getPaddingEnd(view0), view0.getPaddingBottom())));
        V.requestApplyInsetsWhenAttached(view0);
    }

    public static float dpToPx(Context context0, int v) {
        return TypedValue.applyDimension(1, ((float)v), context0.getResources().getDisplayMetrics());
    }

    public static Integer getBackgroundColor(View view0) {
        ColorStateList colorStateList0 = a.getColorStateListOrNull(view0.getBackground());
        return colorStateList0 == null ? null : colorStateList0.getDefaultColor();
    }

    public static List getChildren(View view0) {
        List list0 = new ArrayList();
        if(view0 instanceof ViewGroup) {
            for(int v = 0; v < ((ViewGroup)view0).getChildCount(); ++v) {
                ((ArrayList)list0).add(((ViewGroup)view0).getChildAt(v));
            }
        }
        return list0;
    }

    public static ViewGroup getContentView(View view0) {
        if(view0 == null) {
            return null;
        }
        View view1 = view0.getRootView();
        ViewGroup viewGroup0 = (ViewGroup)view1.findViewById(0x1020002);
        if(viewGroup0 != null) {
            return viewGroup0;
        }
        return view1 == view0 || !(view1 instanceof ViewGroup) ? null : ((ViewGroup)view1);
    }

    public static O getContentViewOverlay(View view0) {
        return V.getOverlay(V.getContentView(view0));
    }

    public static O getOverlay(View view0) {
        return view0 == null ? null : new N(view0);
    }

    public static float getParentAbsoluteElevation(View view0) {
        ViewParent viewParent0 = view0.getParent();
        float f = 0.0f;
        while(viewParent0 instanceof View) {
            f += G0.getElevation(((View)viewParent0));
            viewParent0 = viewParent0.getParent();
        }
        return f;
    }

    public static void hideKeyboard(View view0) {
        V.hideKeyboard(view0, true);
    }

    public static void hideKeyboard(View view0, boolean z) {
        if(z) {
            S1 s10 = G0.getWindowInsetsController(view0);
            if(s10 != null) {
                s10.hide(8);
                return;
            }
        }
        InputMethodManager inputMethodManager0 = (InputMethodManager)h.getSystemService(view0.getContext(), InputMethodManager.class);
        if(inputMethodManager0 != null) {
            inputMethodManager0.hideSoftInputFromWindow(view0.getWindowToken(), 0);
        }
    }

    public static boolean isLayoutRtl(View view0) {
        return G0.getLayoutDirection(view0) == 1;
    }

    public static PorterDuff.Mode parseTintMode(int v, PorterDuff.Mode porterDuff$Mode0) {
        switch(v) {
            case 3: {
                return PorterDuff.Mode.SRC_OVER;
            }
            case 5: {
                return PorterDuff.Mode.SRC_IN;
            }
            case 9: {
                return PorterDuff.Mode.SRC_ATOP;
            }
            case 14: {
                return PorterDuff.Mode.MULTIPLY;
            }
            case 15: {
                return PorterDuff.Mode.SCREEN;
            }
            case 16: {
                return PorterDuff.Mode.ADD;
            }
            default: {
                return porterDuff$Mode0;
            }
        }
    }

    public static void removeOnGlobalLayoutListener(View view0, ViewTreeObserver.OnGlobalLayoutListener viewTreeObserver$OnGlobalLayoutListener0) {
        if(view0 != null) {
            V.removeOnGlobalLayoutListener(view0.getViewTreeObserver(), viewTreeObserver$OnGlobalLayoutListener0);
        }
    }

    public static void removeOnGlobalLayoutListener(ViewTreeObserver viewTreeObserver0, ViewTreeObserver.OnGlobalLayoutListener viewTreeObserver$OnGlobalLayoutListener0) {
        viewTreeObserver0.removeOnGlobalLayoutListener(viewTreeObserver$OnGlobalLayoutListener0);
    }

    public static void requestApplyInsetsWhenAttached(View view0) {
        if(G0.isAttachedToWindow(view0)) {
            G0.requestApplyInsets(view0);
            return;
        }
        view0.addOnAttachStateChangeListener(new S());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static void requestFocusAndShowKeyboard(View view0) {
        V.requestFocusAndShowKeyboard(view0, true);
    }

    public static void requestFocusAndShowKeyboard(View view0, boolean z) {
        view0.requestFocus();
        view0.post(new i(view0, z, 2));
    }

    public static void setBoundsFromRect(View view0, Rect rect0) {
        view0.setLeft(rect0.left);
        view0.setTop(rect0.top);
        view0.setRight(rect0.right);
        view0.setBottom(rect0.bottom);
    }

    public static void showKeyboard(View view0) {
        V.showKeyboard(view0, true);
    }

    public static void showKeyboard(View view0, boolean z) {
        if(z) {
            S1 s10 = G0.getWindowInsetsController(view0);
            if(s10 != null) {
                s10.show(8);
                return;
            }
        }
        ((InputMethodManager)h.getSystemService(view0.getContext(), InputMethodManager.class)).showSoftInput(view0, 1);
    }
}

