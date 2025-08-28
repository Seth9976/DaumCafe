package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.core.view.G0;
import androidx.core.view.y;
import java.util.ArrayList;
import y1.b;

public final class o0 extends a1 implements h1 {
    public Rect A;
    public static final int ACTION_STATE_DRAG = 2;
    public static final int ACTION_STATE_IDLE = 0;
    public static final int ACTION_STATE_SWIPE = 1;
    public static final int ANIMATION_TYPE_DRAG = 8;
    public static final int ANIMATION_TYPE_SWIPE_CANCEL = 4;
    public static final int ANIMATION_TYPE_SWIPE_SUCCESS = 2;
    public long B;
    public static final int DOWN = 2;
    public static final int END = 0x20;
    public static final int LEFT = 4;
    public static final int RIGHT = 8;
    public static final int START = 16;
    public static final int UP = 1;
    public final ArrayList a;
    public final float[] b;
    public z1 c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public final j0 m;
    public int n;
    public int o;
    public final ArrayList p;
    public int q;
    public RecyclerView r;
    public final d0 s;
    public VelocityTracker t;
    public ArrayList u;
    public ArrayList v;
    public View w;
    public y x;
    public k0 y;
    public final e0 z;

    public o0(j0 j00) {
        super();
        this.a = new ArrayList();
        this.b = new float[2];
        this.c = null;
        this.l = -1;
        this.n = 0;
        this.p = new ArrayList();
        this.s = new d0(this);
        this.w = null;
        this.z = new e0(this);
        this.m = j00;
    }

    public final int a(z1 z10, int v) {
        int v1 = 4;
        if((v & 12) != 0) {
            int v2 = Float.compare(this.h, 0.0f) <= 0 ? 4 : 8;
            VelocityTracker velocityTracker0 = this.t;
            j0 j00 = this.m;
            if(velocityTracker0 != null && this.l > -1) {
                velocityTracker0.computeCurrentVelocity(1000, this.g);
                float f = this.t.getXVelocity(this.l);
                float f1 = this.t.getYVelocity(this.l);
                if(f > 0.0f) {
                    v1 = 8;
                }
                float f2 = Math.abs(f);
                if((v1 & v) != 0 && v2 == v1 && f2 >= this.f && f2 > Math.abs(f1)) {
                    return v1;
                }
            }
            float f3 = (float)this.r.getWidth();
            return (v & v2) == 0 || Math.abs(this.h) <= j00.getSwipeThreshold(z10) * f3 ? 0 : v2;
        }
        return 0;
    }

    public void attachToRecyclerView(RecyclerView recyclerView0) {
        RecyclerView recyclerView1 = this.r;
        if(recyclerView1 == recyclerView0) {
            return;
        }
        e0 e00 = this.z;
        if(recyclerView1 != null) {
            recyclerView1.removeItemDecoration(this);
            this.r.removeOnItemTouchListener(e00);
            this.r.removeOnChildAttachStateChangeListener(this);
            ArrayList arrayList0 = this.p;
            for(int v = arrayList0.size() - 1; v >= 0; --v) {
                m0 m00 = (m0)arrayList0.get(0);
                m00.cancel();
                this.m.clearView(this.r, m00.f);
            }
            arrayList0.clear();
            this.w = null;
            VelocityTracker velocityTracker0 = this.t;
            if(velocityTracker0 != null) {
                velocityTracker0.recycle();
                this.t = null;
            }
            k0 k00 = this.y;
            if(k00 != null) {
                k00.b = false;
                this.y = null;
            }
            if(this.x != null) {
                this.x = null;
            }
        }
        this.r = recyclerView0;
        if(recyclerView0 != null) {
            Resources resources0 = recyclerView0.getResources();
            this.f = resources0.getDimension(b.item_touch_helper_swipe_escape_velocity);
            this.g = resources0.getDimension(b.item_touch_helper_swipe_escape_max_velocity);
            this.q = ViewConfiguration.get(this.r.getContext()).getScaledTouchSlop();
            this.r.addItemDecoration(this);
            this.r.addOnItemTouchListener(e00);
            this.r.addOnChildAttachStateChangeListener(this);
            this.y = new k0(this);
            this.x = new y(this.r.getContext(), this.y);
        }
    }

    public final void b(MotionEvent motionEvent0, int v, int v1) {
        if(this.c == null && v == 2 && this.n != 2) {
            j0 j00 = this.m;
            if(!j00.isItemViewSwipeEnabled() || this.r.getScrollState() == 1) {
                return;
            }
            f1 f10 = this.r.getLayoutManager();
            int v2 = this.l;
            z1 z10 = null;
            if(v2 != -1) {
                int v3 = motionEvent0.findPointerIndex(v2);
                float f = Math.abs(motionEvent0.getX(v3) - this.d);
                float f1 = Math.abs(motionEvent0.getY(v3) - this.e);
                float f2 = (float)this.q;
                if((f >= f2 || f1 >= f2) && (f <= f1 || !f10.canScrollHorizontally()) && (f1 <= f || !f10.canScrollVertically())) {
                    View view0 = this.e(motionEvent0);
                    if(view0 != null) {
                        z10 = this.r.getChildViewHolder(view0);
                    }
                }
            }
            if(z10 == null) {
                return;
            }
            int v4 = (j00.getAbsoluteMovementFlags(this.r, z10) & 0xFF00) >> 8;
            if(v4 == 0) {
                return;
            }
            float f3 = motionEvent0.getX(v1);
            float f4 = motionEvent0.getY(v1);
            float f5 = f3 - this.d;
            float f6 = f4 - this.e;
            float f7 = Math.abs(f5);
            float f8 = Math.abs(f6);
            float f9 = (float)this.q;
            if(f7 < f9 && f8 < f9) {
                return;
            }
            if(Float.compare(f7, f8) > 0) {
                if(f5 < 0.0f && (v4 & 4) == 0) {
                    return;
                }
                if(f5 > 0.0f && (v4 & 8) == 0) {
                    return;
                }
            }
            else {
                if(f6 < 0.0f && (v4 & 1) == 0) {
                    return;
                }
                if(f6 > 0.0f && (v4 & 2) == 0) {
                    return;
                }
            }
            this.i = 0.0f;
            this.h = 0.0f;
            this.l = motionEvent0.getPointerId(0);
            this.j(z10, 1);
        }
    }

    public final int c(z1 z10, int v) {
        int v1 = 1;
        if((v & 3) != 0) {
            int v2 = Float.compare(this.i, 0.0f) <= 0 ? 1 : 2;
            VelocityTracker velocityTracker0 = this.t;
            j0 j00 = this.m;
            if(velocityTracker0 != null && this.l > -1) {
                velocityTracker0.computeCurrentVelocity(1000, this.g);
                float f = this.t.getXVelocity(this.l);
                float f1 = this.t.getYVelocity(this.l);
                if(f1 > 0.0f) {
                    v1 = 2;
                }
                float f2 = Math.abs(f1);
                if((v1 & v) != 0 && v1 == v2 && f2 >= this.f && f2 > Math.abs(f)) {
                    return v1;
                }
            }
            float f3 = (float)this.r.getHeight();
            return (v & v2) == 0 || Math.abs(this.i) <= j00.getSwipeThreshold(z10) * f3 ? 0 : v2;
        }
        return 0;
    }

    public final void d(z1 z10, boolean z) {
        ArrayList arrayList0 = this.p;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            m0 m00 = (m0)arrayList0.get(v);
            if(m00.f == z10) {
                m00.l |= z;
                if(!m00.m) {
                    m00.cancel();
                }
                arrayList0.remove(v);
                return;
            }
        }
    }

    public final View e(MotionEvent motionEvent0) {
        float f = motionEvent0.getX();
        float f1 = motionEvent0.getY();
        z1 z10 = this.c;
        if(z10 != null) {
            View view0 = z10.itemView;
            if(o0.g(view0, f, f1, this.j + this.h, this.k + this.i)) {
                return view0;
            }
        }
        ArrayList arrayList0 = this.p;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            m0 m00 = (m0)arrayList0.get(v);
            View view1 = m00.f.itemView;
            if(o0.g(view1, f, f1, m00.j, m00.k)) {
                return view1;
            }
        }
        return this.r.findChildViewUnder(f, f1);
    }

    public final void f(float[] arr_f) {
        arr_f[0] = (this.o & 12) == 0 ? this.c.itemView.getTranslationX() : this.j + this.h - ((float)this.c.itemView.getLeft());
        if((this.o & 3) != 0) {
            arr_f[1] = this.k + this.i - ((float)this.c.itemView.getTop());
            return;
        }
        arr_f[1] = this.c.itemView.getTranslationY();
    }

    public static boolean g(View view0, float f, float f1, float f2, float f3) {
        return f >= f2 && f <= f2 + ((float)view0.getWidth()) && f1 >= f3 && f1 <= f3 + ((float)view0.getHeight());
    }

    @Override  // androidx.recyclerview.widget.a1
    @SuppressLint({"UnknownNullness"})
    public void getItemOffsets(Rect rect0, View view0, RecyclerView recyclerView0, v1 v10) {
        rect0.setEmpty();
    }

    public final void h(z1 z10) {
        int v19;
        int v12;
        int v11;
        if(this.r.isLayoutRequested()) {
            return;
        }
        if(this.n != 2) {
            return;
        }
        j0 j00 = this.m;
        float f = j00.getMoveThreshold(z10);
        int v = (int)(this.j + this.h);
        int v1 = (int)(this.k + this.i);
        if(((float)Math.abs(v1 - z10.itemView.getTop())) < ((float)z10.itemView.getHeight()) * f && ((float)Math.abs(v - z10.itemView.getLeft())) < ((float)z10.itemView.getWidth()) * f) {
            return;
        }
        ArrayList arrayList0 = this.u;
        if(arrayList0 == null) {
            this.u = new ArrayList();
            this.v = new ArrayList();
        }
        else {
            arrayList0.clear();
            this.v.clear();
        }
        int v2 = j00.getBoundingBoxMargin();
        int v3 = Math.round(this.j + this.h) - v2;
        int v4 = Math.round(this.k + this.i) - v2;
        int v5 = z10.itemView.getWidth() + v3 + v2 * 2;
        int v6 = z10.itemView.getHeight() + v4 + v2 * 2;
        int v7 = (v3 + v5) / 2;
        int v8 = (v4 + v6) / 2;
        f1 f10 = this.r.getLayoutManager();
        int v9 = f10.getChildCount();
        int v10 = 0;
        while(v10 < v9) {
            View view0 = f10.getChildAt(v10);
            if(view0 == z10.itemView || (view0.getBottom() < v4 || view0.getTop() > v6 || view0.getRight() < v3 || view0.getLeft() > v5)) {
                v19 = v7;
                v11 = v3;
                v12 = v4;
            }
            else {
                z1 z11 = this.r.getChildViewHolder(view0);
                v11 = v3;
                v12 = v4;
                if(j00.canDropOver(this.r, this.c, z11)) {
                    int v13 = view0.getLeft();
                    int v14 = Math.abs(v7 - (view0.getRight() + v13) / 2);
                    int v15 = view0.getTop();
                    int v16 = Math.abs(v8 - (view0.getBottom() + v15) / 2);
                    int v17 = v16 * v16 + v14 * v14;
                    int v18 = this.u.size();
                    v19 = v7;
                    int v20 = 0;
                    for(int v21 = 0; v21 < v18 && v17 > ((int)(((Integer)this.v.get(v21)))); ++v21) {
                        ++v20;
                    }
                    this.u.add(v20, z11);
                    this.v.add(v20, v17);
                }
                else {
                    v19 = v7;
                }
            }
            ++v10;
            v3 = v11;
            v4 = v12;
            v7 = v19;
        }
        ArrayList arrayList1 = this.u;
        if(arrayList1.size() == 0) {
            return;
        }
        z1 z12 = j00.chooseDropTarget(z10, arrayList1, v, v1);
        if(z12 == null) {
            this.u.clear();
            this.v.clear();
            return;
        }
        int v22 = z12.getAbsoluteAdapterPosition();
        int v23 = z10.getAbsoluteAdapterPosition();
        if(j00.onMove(this.r, z10, z12)) {
            this.m.onMoved(this.r, z10, v23, z12, v22, v, v1);
        }
    }

    public final void i(View view0) {
        if(view0 == this.w) {
            this.w = null;
        }
    }

    public final void j(z1 z10, int v) {
        boolean z;
        j0 j01;
        int v7;
        float f1;
        float f;
        int v6;
        int v2;
        if(z10 == this.c && v == this.n) {
            return;
        }
        this.B = 0x8000000000000000L;
        int v1 = this.n;
        this.d(z10, true);
        this.n = v;
        if(v == 2) {
            if(z10 == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.w = z10.itemView;
        }
        z1 z11 = this.c;
        j0 j00 = this.m;
        if(z11 == null) {
            j01 = j00;
            z = false;
        }
        else {
            if(z11.itemView.getParent() == null) {
                j01 = j00;
                this.i(z11.itemView);
                j01.clearView(this.r, z11);
                z = false;
            }
            else {
                if(v1 == 2) {
                    v2 = 0;
                }
                else {
                    if(this.n == 2) {
                        v6 = 0;
                    }
                    else {
                        int v3 = j00.getMovementFlags(this.r, z11);
                        int v4 = (j00.convertToAbsoluteDirection(v3, G0.getLayoutDirection(this.r)) & 0xFF00) >> 8;
                        if(v4 == 0) {
                            v6 = 0;
                        }
                        else {
                            int v5 = (v3 & 0xFF00) >> 8;
                            if(Math.abs(this.h) > Math.abs(this.i)) {
                                v6 = this.a(z11, v4);
                                if(v6 <= 0) {
                                    v6 = this.c(z11, v4);
                                    if(v6 <= 0) {
                                        v6 = 0;
                                    }
                                }
                                else if((v5 & v6) == 0) {
                                    v6 = j0.convertToRelativeDirection(v6, G0.getLayoutDirection(this.r));
                                }
                            }
                            else {
                                v6 = this.c(z11, v4);
                                if(v6 <= 0) {
                                    v6 = this.a(z11, v4);
                                    if(v6 <= 0) {
                                        v6 = 0;
                                    }
                                    else if((v5 & v6) == 0) {
                                        v6 = j0.convertToRelativeDirection(v6, G0.getLayoutDirection(this.r));
                                    }
                                }
                            }
                        }
                    }
                    v2 = v6;
                }
                VelocityTracker velocityTracker0 = this.t;
                if(velocityTracker0 != null) {
                    velocityTracker0.recycle();
                    this.t = null;
                }
                switch(v2) {
                    case 1: 
                    case 2: {
                        f = 0.0f;
                        f1 = Math.signum(this.i) * ((float)this.r.getHeight());
                        break;
                    }
                    case 4: 
                    case 8: {
                        f1 = 0.0f;
                        f = Math.signum(this.h) * ((float)this.r.getWidth());
                        break;
                    }
                    default: {
                        if(v2 == 16 || v2 == 0x20) {
                            f1 = 0.0f;
                            f = Math.signum(this.h) * ((float)this.r.getWidth());
                        }
                        else {
                            f = 0.0f;
                            f1 = 0.0f;
                        }
                    }
                }
                if(v1 == 2) {
                    v7 = 8;
                }
                else {
                    v7 = v2 <= 0 ? 4 : 2;
                }
                this.f(this.b);
                float f2 = this.b[0];
                float f3 = this.b[1];
                j01 = j00;
                f0 f00 = new f0(this, z11, v7, v1, f2, f3, f, f1, v2, z11);
                f00.setDuration(j01.getAnimationDuration(this.r, v7, f - f2, f1 - f3));
                this.p.add(f00);
                f00.start();
                z = true;
            }
            this.c = null;
        }
        if(z10 != null) {
            this.o = (j01.getAbsoluteMovementFlags(this.r, z10) & (1 << v * 8 + 8) - 1) >> this.n * 8;
            this.j = (float)z10.itemView.getLeft();
            this.k = (float)z10.itemView.getTop();
            this.c = z10;
            if(v == 2) {
                z10.itemView.performHapticFeedback(0);
            }
        }
        ViewParent viewParent0 = this.r.getParent();
        if(viewParent0 != null) {
            viewParent0.requestDisallowInterceptTouchEvent(this.c != null);
        }
        if(!z) {
            this.r.getLayoutManager().requestSimpleAnimationsInNextLayout();
        }
        j01.onSelectedChanged(this.c, this.n);
        this.r.invalidate();
    }

    public final void k(MotionEvent motionEvent0, int v, int v1) {
        float f = motionEvent0.getX(v1);
        float f1 = motionEvent0.getY(v1);
        float f2 = f - this.d;
        this.h = f2;
        this.i = f1 - this.e;
        if((v & 4) == 0) {
            this.h = Math.max(0.0f, f2);
        }
        if((v & 8) == 0) {
            this.h = Math.min(0.0f, this.h);
        }
        if((v & 1) == 0) {
            this.i = Math.max(0.0f, this.i);
        }
        if((v & 2) == 0) {
            this.i = Math.min(0.0f, this.i);
        }
    }

    @Override  // androidx.recyclerview.widget.h1
    public void onChildViewAttachedToWindow(View view0) {
    }

    @Override  // androidx.recyclerview.widget.h1
    public void onChildViewDetachedFromWindow(View view0) {
        this.i(view0);
        z1 z10 = this.r.getChildViewHolder(view0);
        if(z10 == null) {
            return;
        }
        if(this.c != null && z10 == this.c) {
            this.j(null, 0);
            return;
        }
        this.d(z10, false);
        if(this.a.remove(z10.itemView)) {
            this.m.clearView(this.r, z10);
        }
    }

    @Override  // androidx.recyclerview.widget.a1
    @SuppressLint({"UnknownNullness"})
    public void onDraw(Canvas canvas0, RecyclerView recyclerView0, v1 v10) {
        float f2;
        float f1;
        if(this.c == null) {
            f2 = 0.0f;
            f1 = 0.0f;
        }
        else {
            this.f(this.b);
            float f = this.b[0];
            f1 = this.b[1];
            f2 = f;
        }
        this.m.onDraw(canvas0, recyclerView0, this.c, this.p, this.n, f2, f1);
    }

    @Override  // androidx.recyclerview.widget.a1
    public void onDrawOver(Canvas canvas0, RecyclerView recyclerView0, v1 v10) {
        float f2;
        float f1;
        if(this.c == null) {
            f2 = 0.0f;
            f1 = 0.0f;
        }
        else {
            this.f(this.b);
            float f = this.b[0];
            f1 = this.b[1];
            f2 = f;
        }
        this.m.onDrawOver(canvas0, recyclerView0, this.c, this.p, this.n, f2, f1);
    }

    public void startDrag(z1 z10) {
        if(!this.m.hasDragFlag(this.r, z10)) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
            return;
        }
        if(z10.itemView.getParent() != this.r) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
            return;
        }
        VelocityTracker velocityTracker0 = this.t;
        if(velocityTracker0 != null) {
            velocityTracker0.recycle();
        }
        this.t = VelocityTracker.obtain();
        this.i = 0.0f;
        this.h = 0.0f;
        this.j(z10, 2);
    }

    public void startSwipe(z1 z10) {
        if(!this.m.hasSwipeFlag(this.r, z10)) {
            Log.e("ItemTouchHelper", "Start swipe has been called but swiping is not enabled");
            return;
        }
        if(z10.itemView.getParent() != this.r) {
            Log.e("ItemTouchHelper", "Start swipe has been called with a view holder which is not a child of the RecyclerView controlled by this ItemTouchHelper.");
            return;
        }
        VelocityTracker velocityTracker0 = this.t;
        if(velocityTracker0 != null) {
            velocityTracker0.recycle();
        }
        this.t = VelocityTracker.obtain();
        this.i = 0.0f;
        this.h = 0.0f;
        this.j(z10, 1);
    }
}

