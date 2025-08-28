package com.daimajia.swipe;

import O0.m;
import Y2.d;
import Y2.e;
import Y2.f;
import Y2.g;
import Y2.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import androidx.core.view.G0;
import androidx.core.view.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public class SwipeLayout extends FrameLayout {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class DragEdge extends Enum {
        private static final DragEdge[] $VALUES;
        public static final enum DragEdge Bottom;
        public static final enum DragEdge Left;
        public static final enum DragEdge Right;
        public static final enum DragEdge Top;

        static {
            DragEdge.Left = new DragEdge("Left", 0);
            DragEdge.Top = new DragEdge("Top", 1);
            DragEdge.Right = new DragEdge("Right", 2);
            DragEdge.Bottom = new DragEdge("Bottom", 3);
            DragEdge.$VALUES = new DragEdge[]{DragEdge.Left, DragEdge.Top, DragEdge.Right, DragEdge.Bottom};
        }

        private DragEdge(String s, int v) {
            super(s, v);
        }

        public static DragEdge valueOf(String s) {
            return (DragEdge)Enum.valueOf(DragEdge.class, s);
        }

        public static DragEdge[] values() {
            return (DragEdge[])DragEdge.$VALUES.clone();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class ShowMode extends Enum {
        private static final ShowMode[] $VALUES;
        public static final enum ShowMode LayDown;
        public static final enum ShowMode PullOut;

        static {
            ShowMode.LayDown = new ShowMode("LayDown", 0);
            ShowMode.PullOut = new ShowMode("PullOut", 1);
            ShowMode.$VALUES = new ShowMode[]{ShowMode.LayDown, ShowMode.PullOut};
        }

        private ShowMode(String s, int v) {
            super(s, v);
        }

        public static ShowMode valueOf(String s) {
            return (ShowMode)Enum.valueOf(ShowMode.class, s);
        }

        public static ShowMode[] values() {
            return (ShowMode[])ShowMode.$VALUES.clone();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class Status extends Enum {
        private static final Status[] $VALUES;
        public static final enum Status Close;
        public static final enum Status Middle;
        public static final enum Status Open;

        static {
            Status.Middle = new Status("Middle", 0);
            Status.Open = new Status("Open", 1);
            Status.Close = new Status("Close", 2);
            Status.$VALUES = new Status[]{Status.Middle, Status.Open, Status.Close};
        }

        private Status(String s, int v) {
            super(s, v);
        }

        public static Status valueOf(String s) {
            return (Status)Enum.valueOf(Status.class, s);
        }

        public static Status[] values() {
            return (Status[])Status.$VALUES.clone();
        }
    }

    @Deprecated
    public static final int EMPTY_LAYOUT = -1;
    public final int b;
    public DragEdge c;
    public final m d;
    public int e;
    public final LinkedHashMap f;
    public ShowMode g;
    public final float[] h;
    public final ArrayList i;
    public final ArrayList j;
    public final HashMap k;
    public final HashMap l;
    public boolean m;
    public final boolean[] n;
    public boolean o;
    public int p;
    public ArrayList q;
    public boolean r;
    public float s;
    public float t;
    public View.OnClickListener u;
    public View.OnLongClickListener v;
    public Rect w;
    public final GestureDetector x;
    public static final DragEdge y;

    static {
        SwipeLayout.y = DragEdge.Right;
    }

    public SwipeLayout(Context context0) {
        this(context0, null);
    }

    public SwipeLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public SwipeLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.c = SwipeLayout.y;
        this.e = 0;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        this.f = linkedHashMap0;
        float[] arr_f = new float[4];
        this.h = arr_f;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new HashMap();
        this.l = new HashMap();
        this.m = true;
        this.n = new boolean[]{true, true, true, true};
        this.o = false;
        a a0 = new a(this);
        this.p = 0;
        this.s = -1.0f;
        this.t = -1.0f;
        this.x = new GestureDetector(this.getContext(), new g(this));
        this.d = m.create(this, a0);
        this.b = ViewConfiguration.get(context0).getScaledTouchSlop();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, Y2.a.SwipeLayout);
        int v1 = typedArray0.getInt(Y2.a.SwipeLayout_drag_edge, 2);
        DragEdge swipeLayout$DragEdge0 = DragEdge.Left;
        arr_f[swipeLayout$DragEdge0.ordinal()] = typedArray0.getDimension(Y2.a.SwipeLayout_leftEdgeSwipeOffset, 0.0f);
        DragEdge swipeLayout$DragEdge1 = DragEdge.Right;
        arr_f[swipeLayout$DragEdge1.ordinal()] = typedArray0.getDimension(Y2.a.SwipeLayout_rightEdgeSwipeOffset, 0.0f);
        DragEdge swipeLayout$DragEdge2 = DragEdge.Top;
        arr_f[swipeLayout$DragEdge2.ordinal()] = typedArray0.getDimension(Y2.a.SwipeLayout_topEdgeSwipeOffset, 0.0f);
        DragEdge swipeLayout$DragEdge3 = DragEdge.Bottom;
        arr_f[swipeLayout$DragEdge3.ordinal()] = typedArray0.getDimension(Y2.a.SwipeLayout_bottomEdgeSwipeOffset, 0.0f);
        this.setClickToClose(typedArray0.getBoolean(Y2.a.SwipeLayout_clickToClose, this.o));
        if((v1 & 1) == 1) {
            linkedHashMap0.put(swipeLayout$DragEdge0, null);
        }
        if((v1 & 4) == 4) {
            linkedHashMap0.put(swipeLayout$DragEdge2, null);
        }
        if((v1 & 2) == 2) {
            linkedHashMap0.put(swipeLayout$DragEdge1, null);
        }
        if((v1 & 8) == 8) {
            linkedHashMap0.put(swipeLayout$DragEdge3, null);
        }
        this.g = ShowMode.values()[typedArray0.getInt(Y2.a.SwipeLayout_show_mode, ShowMode.PullOut.ordinal())];
        typedArray0.recycle();
    }

    public final void a(MotionEvent motionEvent0) {
        if(this.r) {
            return;
        }
        Status swipeLayout$Status0 = this.getOpenStatus();
        Status swipeLayout$Status1 = Status.Middle;
        if(swipeLayout$Status0 == swipeLayout$Status1) {
            this.r = true;
            return;
        }
        Status swipeLayout$Status2 = this.getOpenStatus();
        float f = motionEvent0.getRawX() - this.s;
        float f1 = motionEvent0.getRawY() - this.t;
        float f2 = (float)Math.toDegrees(Math.atan(Math.abs(f1 / f)));
        Status swipeLayout$Status3 = this.getOpenStatus();
        Status swipeLayout$Status4 = Status.Close;
        if(swipeLayout$Status3 == swipeLayout$Status4) {
            if(Float.compare(f2, 45.0f) < 0) {
                if(f <= 0.0f || !this.isLeftSwipeEnabled()) {
                    if(f < 0.0f && this.isRightSwipeEnabled()) {
                        this.setCurrentDragEdge(DragEdge.Right);
                        goto label_29;
                    }
                    return;
                }
                else {
                    this.setCurrentDragEdge(DragEdge.Left);
                }
            }
            else if(f1 > 0.0f && this.isTopSwipeEnabled()) {
                this.setCurrentDragEdge(DragEdge.Top);
            }
            else {
                if(f1 < 0.0f && this.isBottomSwipeEnabled()) {
                    this.setCurrentDragEdge(DragEdge.Bottom);
                    goto label_29;
                }
                return;
            }
        }
    label_29:
        DragEdge swipeLayout$DragEdge0 = this.c;
        boolean z = false;
        int v = this.b;
        int v1 = swipeLayout$DragEdge0 != DragEdge.Right || f2 <= 30.0f && (swipeLayout$Status2 == Status.Open && f > ((float)v) || swipeLayout$Status2 == swipeLayout$Status4 && f < ((float)(-v)) || swipeLayout$Status2 == swipeLayout$Status1) ? 0 : 1;
        if(swipeLayout$DragEdge0 == DragEdge.Left && (f2 > 30.0f || (swipeLayout$Status2 != Status.Open || f >= ((float)(-v))) && (swipeLayout$Status2 != swipeLayout$Status4 || f <= ((float)v)) && swipeLayout$Status2 != swipeLayout$Status1)) {
            v1 = 1;
        }
        if(swipeLayout$DragEdge0 == DragEdge.Top && (f2 < 60.0f || (swipeLayout$Status2 != Status.Open || f1 >= ((float)(-v))) && (swipeLayout$Status2 != swipeLayout$Status4 || f1 <= ((float)v)) && swipeLayout$Status2 != swipeLayout$Status1)) {
            v1 = 1;
        }
        if(swipeLayout$DragEdge0 == DragEdge.Bottom) {
            if(swipeLayout$Status2 == Status.Open && f1 > ((float)v) || swipeLayout$Status2 == swipeLayout$Status4 && f1 < ((float)(-v)) || swipeLayout$Status2 == swipeLayout$Status1) {
                z = true;
            }
            if(f2 < 60.0f || !z) {
                v1 = 1;
            }
        }
        this.r = v1 ^ 1;
    }

    public void addDrag(DragEdge swipeLayout$DragEdge0, View view0) {
        this.addDrag(swipeLayout$DragEdge0, view0, null);
    }

    public void addDrag(DragEdge swipeLayout$DragEdge0, View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(viewGroup$LayoutParams0 == null) {
            viewGroup$LayoutParams0 = this.generateDefaultLayoutParams();
        }
        if(!this.checkLayoutParams(viewGroup$LayoutParams0)) {
            viewGroup$LayoutParams0 = this.generateLayoutParams(viewGroup$LayoutParams0);
        }
        int v = 3;
        int v1 = b.a[swipeLayout$DragEdge0.ordinal()];
        if(v1 == 1) {
            v = 0x30;
        }
        else {
            switch(v1) {
                case 2: {
                    v = 80;
                    break;
                }
                case 3: {
                    break;
                }
                case 4: {
                    v = 5;
                    break;
                }
                default: {
                    v = -1;
                }
            }
        }
        if(viewGroup$LayoutParams0 instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).gravity = v;
        }
        this.addView(view0, 0, viewGroup$LayoutParams0);
    }

    public void addOnLayoutListener(e e0) {
        if(this.q == null) {
            this.q = new ArrayList();
        }
        this.q.add(e0);
    }

    public void addRevealListener(int v, c c0) {
        View view0 = this.findViewById(v);
        if(view0 == null) {
            throw new IllegalArgumentException("Child does not belong to SwipeListener.");
        }
        HashMap hashMap0 = this.l;
        if(!hashMap0.containsKey(view0)) {
            hashMap0.put(view0, Boolean.FALSE);
        }
        HashMap hashMap1 = this.k;
        if(hashMap1.get(view0) == null) {
            hashMap1.put(view0, new ArrayList());
        }
        ((ArrayList)hashMap1.get(view0)).add(c0);
    }

    public void addRevealListener(int[] arr_v, c c0) {
        for(int v = 0; v < arr_v.length; ++v) {
            this.addRevealListener(arr_v[v], c0);
        }
    }

    public void addSwipeDenier(f f0) {
        this.j.add(f0);
    }

    public void addSwipeListener(h h0) {
        this.i.add(h0);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        int v1;
        try {
            v1 = (int)(((Integer)viewGroup$LayoutParams0.getClass().getField("gravity").get(viewGroup$LayoutParams0)));
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            v1 = 0;
        }
        LinkedHashMap linkedHashMap0 = this.f;
        if(v1 > 0) {
            int v2 = z.getAbsoluteGravity(v1, G0.getLayoutDirection(this));
            if((v2 & 3) == 3) {
                linkedHashMap0.put(DragEdge.Left, view0);
            }
            if((v2 & 5) == 5) {
                linkedHashMap0.put(DragEdge.Right, view0);
            }
            if((v2 & 0x30) == 0x30) {
                linkedHashMap0.put(DragEdge.Top, view0);
            }
            if((v2 & 80) == 80) {
                linkedHashMap0.put(DragEdge.Bottom, view0);
            }
        }
        else {
            for(Object object0: linkedHashMap0.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(map$Entry0.getValue() == null) {
                    linkedHashMap0.put(map$Entry0.getKey(), view0);
                    break;
                }
                if(false) {
                    break;
                }
            }
        }
        if(view0 != null && view0.getParent() != this) {
            super.addView(view0, v, viewGroup$LayoutParams0);
        }
    }

    public final Rect b(ShowMode swipeLayout$ShowMode0, Rect rect0) {
        View view0 = this.getCurrentBottomView();
        int v = rect0.left;
        int v1 = rect0.top;
        int v2 = rect0.right;
        int v3 = rect0.bottom;
        if(swipeLayout$ShowMode0 == ShowMode.PullOut) {
            DragEdge swipeLayout$DragEdge0 = this.c;
            DragEdge swipeLayout$DragEdge1 = DragEdge.Left;
            if(swipeLayout$DragEdge0 == swipeLayout$DragEdge1) {
                v -= this.e;
            }
            else if(swipeLayout$DragEdge0 == DragEdge.Right) {
                v = v2;
            }
            else {
                v1 = swipeLayout$DragEdge0 == DragEdge.Top ? v1 - this.e : v3;
            }
            int v4 = 0;
            if(swipeLayout$DragEdge0 != swipeLayout$DragEdge1 && swipeLayout$DragEdge0 != DragEdge.Right) {
                if(view0 != null) {
                    v4 = view0.getMeasuredHeight();
                }
                return new Rect(v, v1, rect0.right, v1 + v4);
            }
            if(view0 != null) {
                v4 = view0.getMeasuredWidth();
            }
            return new Rect(v, v1, v4 + v, v3);
        }
        if(swipeLayout$ShowMode0 == ShowMode.LayDown) {
            DragEdge swipeLayout$DragEdge2 = this.c;
            if(swipeLayout$DragEdge2 == DragEdge.Left) {
                return new Rect(v, v1, v + this.e, v3);
            }
            if(swipeLayout$DragEdge2 == DragEdge.Right) {
                return new Rect(v2 - this.e, v1, v2, v3);
            }
            if(swipeLayout$DragEdge2 == DragEdge.Top) {
                return new Rect(v, v1, v2, v1 + this.e);
            }
            v1 = v3 - this.e;
        }
        return new Rect(v, v1, v2, v3);
    }

    public final Rect c(boolean z) {
        int v = this.getPaddingLeft();
        int v1 = this.getPaddingTop();
        if(z) {
            DragEdge swipeLayout$DragEdge0 = this.c;
            if(swipeLayout$DragEdge0 == DragEdge.Left) {
                int v2 = this.getPaddingLeft();
                v = this.e + v2;
                return new Rect(v, v1, this.getMeasuredWidth() + v, this.getMeasuredHeight() + v1);
            }
            if(swipeLayout$DragEdge0 == DragEdge.Right) {
                v = this.getPaddingLeft() - this.e;
                return new Rect(v, v1, this.getMeasuredWidth() + v, this.getMeasuredHeight() + v1);
            }
            if(swipeLayout$DragEdge0 == DragEdge.Top) {
                int v3 = this.getPaddingTop();
                v1 = this.e + v3;
                return new Rect(v, v1, this.getMeasuredWidth() + v, this.getMeasuredHeight() + v1);
            }
            v1 = this.getPaddingTop() - this.e;
        }
        return new Rect(v, v1, this.getMeasuredWidth() + v, this.getMeasuredHeight() + v1);
    }

    public void close() {
        this.close(true, true);
    }

    public void close(boolean z) {
        this.close(z, true);
    }

    public void close(boolean z, boolean z1) {
        View view0 = this.getSurfaceView();
        if(view0 == null) {
            return;
        }
        if(z) {
            View view1 = this.getSurfaceView();
            int v = this.getPaddingLeft();
            int v1 = this.getPaddingTop();
            this.d.smoothSlideViewTo(view1, v, v1);
        }
        else {
            Rect rect0 = this.c(false);
            int v2 = rect0.left;
            int v3 = view0.getLeft();
            int v4 = rect0.top;
            int v5 = view0.getTop();
            view0.layout(rect0.left, rect0.top, rect0.right, rect0.bottom);
            if(z1) {
                this.d(rect0.left, rect0.top, rect0.right, rect0.bottom);
                this.e(v2 - v3, v4 - v5);
            }
            else {
                this.h();
            }
        }
        this.invalidate();
    }

    @Override  // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if(this.d.continueSettling(true)) {
            G0.postInvalidateOnAnimation(this);
        }
    }

    public final void d(int v, int v1, int v2, int v3) {
        float f1;
        int v12;
        float f;
        HashMap hashMap0 = this.k;
        if(hashMap0.isEmpty()) {
            return;
        }
        for(Object object0: hashMap0.entrySet()) {
            View view0 = (View)((Map.Entry)object0).getKey();
            Rect rect0 = new Rect(view0.getLeft(), view0.getTop(), 0, 0);
            View view1 = view0;
            while(view1.getParent() != null && view1 != this.getRootView()) {
                view1 = (View)view1.getParent();
                if(view1 == this) {
                    break;
                }
                int v4 = rect0.left;
                rect0.left = view1.getLeft() + v4;
                int v5 = rect0.top;
                rect0.top = view1.getTop() + v5;
            }
            int v6 = rect0.left;
            rect0.right = view0.getMeasuredWidth() + v6;
            int v7 = rect0.top;
            int v8 = view0.getMeasuredHeight() + v7;
            rect0.bottom = v8;
            DragEdge swipeLayout$DragEdge0 = this.c;
            int v9 = rect0.left;
            int v10 = rect0.right;
            int v11 = rect0.top;
            ShowMode swipeLayout$ShowMode0 = ShowMode.LayDown;
            HashMap hashMap1 = this.l;
            if(this.getShowMode() == swipeLayout$ShowMode0) {
                switch(b.a[swipeLayout$DragEdge0.ordinal()]) {
                    case 1: {
                        if(v1 >= v11 && v1 < v8) {
                            goto label_49;
                        }
                        break;
                    }
                    case 2: {
                        if(v3 > v11 && v3 <= v8) {
                            goto label_49;
                        }
                        break;
                    }
                    case 3: {
                        if(v < v10 && v >= v9) {
                            goto label_49;
                        }
                        break;
                    }
                    case 4: {
                        if(v2 > v9 && v2 <= v10) {
                            goto label_49;
                        }
                    }
                }
            }
            else if(this.getShowMode() == ShowMode.PullOut) {
                switch(b.a[swipeLayout$DragEdge0.ordinal()]) {
                    case 1: {
                        if(v11 < this.getPaddingTop() && v8 >= this.getPaddingTop()) {
                            goto label_49;
                        }
                        break;
                    }
                    case 2: {
                        if(v11 < this.getHeight() && v11 >= this.getPaddingTop()) {
                            goto label_49;
                        }
                        break;
                    }
                    case 3: {
                        if(v10 >= this.getPaddingLeft() && v9 < this.getPaddingLeft()) {
                            goto label_49;
                        }
                        break;
                    }
                    case 4: {
                        if(v9 <= this.getWidth() && v10 > this.getWidth()) {
                        label_49:
                            hashMap1.put(view0, Boolean.FALSE);
                            if(this.getShowMode() == swipeLayout$ShowMode0) {
                                switch(b.a[this.c.ordinal()]) {
                                    case 1: {
                                        f = (float)(rect0.top - v1);
                                        v12 = view0.getHeight();
                                        goto label_65;
                                    }
                                    case 2: {
                                        f = (float)(rect0.bottom - v3);
                                        v12 = view0.getHeight();
                                        goto label_65;
                                    }
                                    case 3: {
                                        f = (float)(rect0.left - v);
                                        v12 = view0.getWidth();
                                        goto label_65;
                                    }
                                    case 4: {
                                        f = (float)(rect0.right - v2);
                                        v12 = view0.getWidth();
                                    label_65:
                                        f1 = f / ((float)v12);
                                    }
                                }
                            }
                            else if(this.getShowMode() == ShowMode.PullOut) {
                                switch(b.a[this.c.ordinal()]) {
                                    case 1: {
                                        f1 = ((float)(rect0.bottom - this.getPaddingTop())) / ((float)view0.getHeight());
                                        break;
                                    }
                                    case 2: {
                                        f1 = ((float)(rect0.top - this.getHeight())) / ((float)view0.getHeight());
                                        break;
                                    }
                                    case 3: {
                                        f1 = ((float)(rect0.right - this.getPaddingLeft())) / ((float)view0.getWidth());
                                        break;
                                    }
                                    case 4: {
                                        f1 = ((float)(rect0.left - this.getWidth())) / ((float)view0.getWidth());
                                    }
                                }
                            }
                            Iterator iterator1 = ((ArrayList)((Map.Entry)object0).getValue()).iterator();
                            if(iterator1.hasNext()) {
                                Object object1 = iterator1.next();
                                if(object1 == null) {
                                    throw null;
                                }
                                throw new ClassCastException();
                            }
                        }
                    }
                }
            }
            DragEdge swipeLayout$DragEdge1 = this.c;
            if(!((Boolean)hashMap1.get(view0)).booleanValue()) {
                int v13 = rect0.left;
                int v14 = rect0.right;
                int v15 = rect0.top;
                int v16 = rect0.bottom;
                if(this.getShowMode() != swipeLayout$ShowMode0) {
                    if(this.getShowMode() == ShowMode.PullOut && (swipeLayout$DragEdge1 == DragEdge.Right && v14 <= this.getWidth() || swipeLayout$DragEdge1 == DragEdge.Left && v13 >= this.getPaddingLeft() || swipeLayout$DragEdge1 == DragEdge.Top && v15 >= this.getPaddingTop() || swipeLayout$DragEdge1 == DragEdge.Bottom && v16 <= this.getHeight())) {
                        goto label_93;
                    }
                    continue;
                }
                else if((swipeLayout$DragEdge1 != DragEdge.Right || v2 > v13) && (swipeLayout$DragEdge1 != DragEdge.Left || v < v14) && (swipeLayout$DragEdge1 != DragEdge.Top || v1 < v16) && (swipeLayout$DragEdge1 != DragEdge.Bottom || v3 > v15)) {
                    continue;
                }
            label_93:
                hashMap1.put(view0, Boolean.TRUE);
                Iterator iterator2 = ((ArrayList)((Map.Entry)object0).getValue()).iterator();
                if(iterator2.hasNext()) {
                    Object object2 = iterator2.next();
                    if(object2 != null) {
                        throw new ClassCastException();
                    }
                    if(this.c != DragEdge.Left && this.c != DragEdge.Right) {
                        view0.getHeight();
                        throw null;
                    }
                    view0.getWidth();
                    throw null;
                }
                if(false) {
                    break;
                }
            }
        }
        return;
    }

    public final void e(int v, int v1) {
        this.h();
        Status swipeLayout$Status0 = this.getOpenStatus();
        ArrayList arrayList0 = this.i;
        if(!arrayList0.isEmpty()) {
            ++this.p;
            Iterator iterator0 = arrayList0.iterator();
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                if(object0 != null) {
                    throw new ClassCastException();
                }
                if(this.p == 1) {
                    throw null;
                }
                this.getPaddingLeft();
                this.getPaddingTop();
                throw null;
            }
            if(swipeLayout$Status0 == Status.Close) {
                Iterator iterator1 = arrayList0.iterator();
                if(!iterator1.hasNext()) {
                    this.p = 0;
                    goto label_23;
                }
                Object object1 = iterator1.next();
                object1.getClass();
                throw new ClassCastException();
            }
        label_23:
            if(swipeLayout$Status0 == Status.Open) {
                View view0 = this.getCurrentBottomView();
                if(view0 != null) {
                    view0.setEnabled(true);
                }
                Iterator iterator2 = arrayList0.iterator();
                if(!iterator2.hasNext()) {
                    this.p = 0;
                    return;
                }
                Object object2 = iterator2.next();
                object2.getClass();
                throw new ClassCastException();
            }
        }
    }

    public final int f(float f) {
        return (int)(f * this.getContext().getResources().getDisplayMetrics().density + 0.5f);
    }

    public final boolean g(MotionEvent motionEvent0) {
        View view0 = this.getSurfaceView();
        if(view0 == null) {
            return false;
        }
        if(this.w == null) {
            this.w = new Rect();
        }
        view0.getHitRect(this.w);
        return this.w.contains(((int)motionEvent0.getX()), ((int)motionEvent0.getY()));
    }

    private AdapterView getAdapterView() {
        ViewParent viewParent0 = this.getParent();
        return viewParent0 instanceof AdapterView ? ((AdapterView)viewParent0) : null;
    }

    public List getBottomViews() {
        List list0 = new ArrayList();
        DragEdge[] arr_swipeLayout$DragEdge = DragEdge.values();
        for(int v = 0; v < arr_swipeLayout$DragEdge.length; ++v) {
            ((ArrayList)list0).add(this.f.get(arr_swipeLayout$DragEdge[v]));
        }
        return list0;
    }

    public View getCurrentBottomView() {
        List list0 = this.getBottomViews();
        return this.c.ordinal() >= list0.size() ? null : ((View)list0.get(this.c.ordinal()));
    }

    private float getCurrentOffset() {
        return this.c == null ? 0.0f : this.h[this.c.ordinal()];
    }

    public int getDragDistance() {
        return this.e;
    }

    public DragEdge getDragEdge() {
        return this.c;
    }

    public Map getDragEdgeMap() {
        return this.f;
    }

    @Deprecated
    public List getDragEdges() {
        return new ArrayList(this.f.keySet());
    }

    public Status getOpenStatus() {
        View view0 = this.getSurfaceView();
        if(view0 == null) {
            return Status.Close;
        }
        int v = view0.getLeft();
        int v1 = view0.getTop();
        if(v == this.getPaddingLeft() && v1 == this.getPaddingTop()) {
            return Status.Close;
        }
        return v == this.getPaddingLeft() - this.e || v == this.getPaddingLeft() + this.e || v1 == this.getPaddingTop() - this.e || v1 == this.getPaddingTop() + this.e ? Status.Open : Status.Middle;
    }

    public ShowMode getShowMode() {
        return this.g;
    }

    public View getSurfaceView() {
        return this.getChildCount() == 0 ? null : this.getChildAt(this.getChildCount() - 1);
    }

    public final void h() {
        Status swipeLayout$Status0 = this.getOpenStatus();
        List list0 = this.getBottomViews();
        if(swipeLayout$Status0 == Status.Close) {
            for(Object object0: list0) {
                View view0 = (View)object0;
                if(view0 != null && view0.getVisibility() != 4) {
                    view0.setVisibility(4);
                }
            }
            return;
        }
        View view1 = this.getCurrentBottomView();
        if(view1 != null && view1.getVisibility() != 0) {
            view1.setVisibility(0);
        }
    }

    public final void i() {
        View view0 = this.getCurrentBottomView();
        if(view0 != null) {
            this.e = this.c == DragEdge.Left || this.c == DragEdge.Right ? view0.getMeasuredWidth() - this.f(this.getCurrentOffset()) : view0.getMeasuredHeight() - this.f(this.getCurrentOffset());
        }
        ShowMode swipeLayout$ShowMode0 = this.g;
        ShowMode swipeLayout$ShowMode1 = ShowMode.PullOut;
        if(swipeLayout$ShowMode0 == swipeLayout$ShowMode1) {
            Rect rect0 = this.c(false);
            View view1 = this.getSurfaceView();
            if(view1 != null) {
                view1.layout(rect0.left, rect0.top, rect0.right, rect0.bottom);
                this.bringChildToFront(view1);
            }
            Rect rect1 = this.b(swipeLayout$ShowMode1, rect0);
            View view2 = this.getCurrentBottomView();
            if(view2 != null) {
                view2.layout(rect1.left, rect1.top, rect1.right, rect1.bottom);
            }
        }
        else {
            ShowMode swipeLayout$ShowMode2 = ShowMode.LayDown;
            if(swipeLayout$ShowMode0 == swipeLayout$ShowMode2) {
                Rect rect2 = this.c(false);
                View view3 = this.getSurfaceView();
                if(view3 != null) {
                    view3.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
                    this.bringChildToFront(view3);
                }
                Rect rect3 = this.b(swipeLayout$ShowMode2, rect2);
                View view4 = this.getCurrentBottomView();
                if(view4 != null) {
                    view4.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
                }
            }
        }
        this.h();
    }

    public boolean isBottomSwipeEnabled() {
        View view0 = (View)this.f.get(DragEdge.Bottom);
        return view0 != null && view0.getParent() == this && view0 != this.getSurfaceView() && this.n[DragEdge.Bottom.ordinal()];
    }

    public boolean isClickToClose() {
        return this.o;
    }

    public boolean isLeftSwipeEnabled() {
        View view0 = (View)this.f.get(DragEdge.Left);
        return view0 != null && view0.getParent() == this && view0 != this.getSurfaceView() && this.n[DragEdge.Left.ordinal()];
    }

    public boolean isRightSwipeEnabled() {
        View view0 = (View)this.f.get(DragEdge.Right);
        return view0 != null && view0.getParent() == this && view0 != this.getSurfaceView() && this.n[DragEdge.Right.ordinal()];
    }

    public boolean isSwipeEnabled() {
        return this.m;
    }

    public boolean isTopSwipeEnabled() {
        View view0 = (View)this.f.get(DragEdge.Top);
        return view0 != null && view0.getParent() == this && view0 != this.getSurfaceView() && this.n[DragEdge.Top.ordinal()];
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.getAdapterView() != null) {
            if(this.u == null) {
                this.setOnClickListener(new Y2.b(this));
            }
            if(this.v == null) {
                this.setOnLongClickListener(new Y2.c(this));
            }
        }
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        if(!this.isSwipeEnabled()) {
            return false;
        }
        if(this.o && this.getOpenStatus() == Status.Open && this.g(motionEvent0)) {
            return true;
        }
        for(Object object0: this.j) {
            if(object0 != null) {
                throw new ClassCastException();
            }
            if(false) {
                break;
            }
        }
        int v = motionEvent0.getAction();
        m m0 = this.d;
        switch(v) {
            case 0: {
                m0.processTouchEvent(motionEvent0);
                this.r = false;
                this.s = motionEvent0.getRawX();
                this.t = motionEvent0.getRawY();
                if(this.getOpenStatus() == Status.Middle) {
                    this.r = true;
                }
                return this.r;
            }
            case 2: {
                boolean z = this.r;
                this.a(motionEvent0);
                if(this.r) {
                    ViewParent viewParent0 = this.getParent();
                    if(viewParent0 != null) {
                        viewParent0.requestDisallowInterceptTouchEvent(true);
                    }
                }
                return z || !this.r ? this.r : false;
            }
            case 1: 
            case 3: {
                this.r = false;
                m0.processTouchEvent(motionEvent0);
                return this.r;
            }
            default: {
                m0.processTouchEvent(motionEvent0);
                return this.r;
            }
        }
    }

    @Override  // android.widget.FrameLayout
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        this.i();
        if(this.q != null && this.q.size() > 0) {
            this.q.get(0).getClass();
            throw new ClassCastException();
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(!this.isSwipeEnabled()) {
            return super.onTouchEvent(motionEvent0);
        }
        int v = motionEvent0.getActionMasked();
        this.x.onTouchEvent(motionEvent0);
        m m0 = this.d;
        switch(v) {
            case 0: {
                m0.processTouchEvent(motionEvent0);
                this.s = motionEvent0.getRawX();
                this.t = motionEvent0.getRawY();
                break;
            }
            case 2: {
                break;
            }
            case 1: 
            case 3: {
                this.r = false;
                m0.processTouchEvent(motionEvent0);
                return super.onTouchEvent(motionEvent0) || this.r || v == 0;
            }
            default: {
                m0.processTouchEvent(motionEvent0);
                return super.onTouchEvent(motionEvent0) || this.r || v == 0;
            }
        }
        this.a(motionEvent0);
        if(this.r) {
            this.getParent().requestDisallowInterceptTouchEvent(true);
            m0.processTouchEvent(motionEvent0);
        }
        return super.onTouchEvent(motionEvent0) || this.r || v == 0;
    }

    @Override  // android.view.ViewGroup
    public final void onViewRemoved(View view0) {
        LinkedHashMap linkedHashMap0 = this.f;
        for(Object object0: new HashMap(linkedHashMap0).entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(map$Entry0.getValue() == view0) {
                linkedHashMap0.remove(map$Entry0.getKey());
            }
        }
    }

    public void open() {
        this.open(true, true);
    }

    public void open(DragEdge swipeLayout$DragEdge0) {
        this.setCurrentDragEdge(swipeLayout$DragEdge0);
        this.open(true, true);
    }

    public void open(boolean z) {
        this.open(z, true);
    }

    public void open(boolean z, DragEdge swipeLayout$DragEdge0) {
        this.setCurrentDragEdge(swipeLayout$DragEdge0);
        this.open(z, true);
    }

    public void open(boolean z, boolean z1) {
        View view0 = this.getSurfaceView();
        View view1 = this.getCurrentBottomView();
        if(view0 == null) {
            return;
        }
        Rect rect0 = this.c(true);
        if(z) {
            this.d.smoothSlideViewTo(view0, rect0.left, rect0.top);
        }
        else {
            int v = rect0.left;
            int v1 = view0.getLeft();
            int v2 = rect0.top;
            int v3 = view0.getTop();
            view0.layout(rect0.left, rect0.top, rect0.right, rect0.bottom);
            ShowMode swipeLayout$ShowMode0 = ShowMode.PullOut;
            if(this.getShowMode() == swipeLayout$ShowMode0) {
                Rect rect1 = this.b(swipeLayout$ShowMode0, rect0);
                if(view1 != null) {
                    view1.layout(rect1.left, rect1.top, rect1.right, rect1.bottom);
                }
            }
            if(z1) {
                this.d(rect0.left, rect0.top, rect0.right, rect0.bottom);
                this.e(v - v1, v2 - v3);
            }
            else {
                this.h();
            }
        }
        this.invalidate();
    }

    public void open(boolean z, boolean z1, DragEdge swipeLayout$DragEdge0) {
        this.setCurrentDragEdge(swipeLayout$DragEdge0);
        this.open(z, z1);
    }

    public void removeAllRevealListeners(int v) {
        View view0 = this.findViewById(v);
        if(view0 != null) {
            this.k.remove(view0);
            this.l.remove(view0);
        }
    }

    public void removeAllSwipeDeniers() {
        this.j.clear();
    }

    public void removeOnLayoutListener(e e0) {
        ArrayList arrayList0 = this.q;
        if(arrayList0 != null) {
            arrayList0.remove(e0);
        }
    }

    public void removeRevealListener(int v, c c0) {
        View view0 = this.findViewById(v);
        if(view0 == null) {
            return;
        }
        this.l.remove(view0);
        HashMap hashMap0 = this.k;
        if(hashMap0.containsKey(view0)) {
            ((ArrayList)hashMap0.get(view0)).remove(c0);
        }
    }

    public void removeSwipeDenier(f f0) {
        this.j.remove(f0);
    }

    public void removeSwipeListener(h h0) {
        this.i.remove(h0);
    }

    public void setBottomSwipeEnabled(boolean z) {
        this.n[DragEdge.Bottom.ordinal()] = z;
    }

    @Deprecated
    public void setBottomViewIds(int v, int v1, int v2, int v3) {
        View view0 = this.findViewById(v);
        this.addDrag(DragEdge.Left, view0);
        View view1 = this.findViewById(v1);
        this.addDrag(DragEdge.Right, view1);
        View view2 = this.findViewById(v2);
        this.addDrag(DragEdge.Top, view2);
        View view3 = this.findViewById(v3);
        this.addDrag(DragEdge.Bottom, view3);
    }

    public void setClickToClose(boolean z) {
        this.o = z;
    }

    private void setCurrentDragEdge(DragEdge swipeLayout$DragEdge0) {
        if(this.c != swipeLayout$DragEdge0) {
            this.c = swipeLayout$DragEdge0;
            this.i();
        }
    }

    public void setDragDistance(int v) {
        if(v < 0) {
            v = 0;
        }
        this.e = this.f(((float)v));
        this.requestLayout();
    }

    @Deprecated
    public void setDragEdge(DragEdge swipeLayout$DragEdge0) {
        if(this.getChildCount() >= 2) {
            View view0 = this.getChildAt(this.getChildCount() - 2);
            this.f.put(swipeLayout$DragEdge0, view0);
        }
        this.setCurrentDragEdge(swipeLayout$DragEdge0);
    }

    @Deprecated
    public void setDragEdges(List list0) {
        int v = Math.min(list0.size(), this.getChildCount() - 1);
        for(int v1 = 0; v1 < v; ++v1) {
            DragEdge swipeLayout$DragEdge0 = (DragEdge)list0.get(v1);
            View view0 = this.getChildAt(v1);
            this.f.put(swipeLayout$DragEdge0, view0);
        }
        DragEdge swipeLayout$DragEdge1 = SwipeLayout.y;
        if(list0.size() != 0 && !list0.contains(swipeLayout$DragEdge1)) {
            this.setCurrentDragEdge(((DragEdge)list0.get(0)));
            return;
        }
        this.setCurrentDragEdge(swipeLayout$DragEdge1);
    }

    @Deprecated
    public void setDragEdges(DragEdge[] arr_swipeLayout$DragEdge) {
        this.setDragEdges(Arrays.asList(arr_swipeLayout$DragEdge));
    }

    public void setLeftSwipeEnabled(boolean z) {
        this.n[DragEdge.Left.ordinal()] = z;
    }

    @Override  // android.view.View
    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
        super.setOnClickListener(view$OnClickListener0);
        this.u = view$OnClickListener0;
    }

    public void setOnDoubleClickListener(d d0) {
    }

    @Override  // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
        super.setOnLongClickListener(view$OnLongClickListener0);
        this.v = view$OnLongClickListener0;
    }

    public void setRightSwipeEnabled(boolean z) {
        this.n[DragEdge.Right.ordinal()] = z;
    }

    public void setShowMode(ShowMode swipeLayout$ShowMode0) {
        this.g = swipeLayout$ShowMode0;
        this.requestLayout();
    }

    public void setSwipeEnabled(boolean z) {
        this.m = z;
    }

    public void setTopSwipeEnabled(boolean z) {
        this.n[DragEdge.Top.ordinal()] = z;
    }

    public void toggle() {
        this.toggle(true);
    }

    public void toggle(boolean z) {
        if(this.getOpenStatus() == Status.Open) {
            this.close(z);
            return;
        }
        if(this.getOpenStatus() == Status.Close) {
            this.open(z);
        }
    }
}

