package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.G0;
import java.util.Arrays;

public final class y1 implements Runnable {
    public int b;
    public int c;
    public OverScroller d;
    public Interpolator e;
    public boolean f;
    public boolean g;
    public final RecyclerView h;

    public y1(RecyclerView recyclerView0) {
        super();
        this.h = recyclerView0;
        this.e = RecyclerView.sQuinticInterpolator;
        this.f = false;
        this.g = false;
        this.d = new OverScroller(recyclerView0.getContext(), RecyclerView.sQuinticInterpolator);
    }

    public final void a() {
        if(this.f) {
            this.g = true;
            return;
        }
        this.h.removeCallbacks(this);
        G0.postOnAnimation(this.h, this);
    }

    public void fling(int v, int v1) {
        RecyclerView recyclerView0 = this.h;
        recyclerView0.setScrollState(2);
        this.c = 0;
        this.b = 0;
        Interpolator interpolator0 = RecyclerView.sQuinticInterpolator;
        if(this.e != interpolator0) {
            this.e = interpolator0;
            this.d = new OverScroller(recyclerView0.getContext(), interpolator0);
        }
        this.d.fling(0, 0, v, v1, 0x80000000, 0x7FFFFFFF, 0x80000000, 0x7FFFFFFF);
        this.a();
    }

    @Override
    public void run() {
        int v16;
        int v12;
        int v11;
        int v10;
        int v9;
        RecyclerView recyclerView0 = this.h;
        if(recyclerView0.mLayout == null) {
            this.stop();
            return;
        }
        this.g = false;
        this.f = true;
        recyclerView0.consumePendingUpdateOperations();
        OverScroller overScroller0 = this.d;
        if(overScroller0.computeScrollOffset()) {
            int v = overScroller0.getCurrX();
            int v1 = overScroller0.getCurrY();
            int v2 = v - this.b;
            int v3 = v1 - this.c;
            this.b = v;
            this.c = v1;
            int v4 = recyclerView0.consumeFlingInHorizontalStretch(v2);
            int v5 = recyclerView0.consumeFlingInVerticalStretch(v3);
            recyclerView0.mReusableIntPair[0] = 0;
            recyclerView0.mReusableIntPair[1] = 0;
            if(recyclerView0.dispatchNestedPreScroll(v4, v5, recyclerView0.mReusableIntPair, null, 1)) {
                v4 -= recyclerView0.mReusableIntPair[0];
                v5 -= recyclerView0.mReusableIntPair[1];
            }
            if(recyclerView0.getOverScrollMode() != 2) {
                recyclerView0.considerReleasingGlowsOnScroll(v4, v5);
            }
            if(recyclerView0.mAdapter == null) {
                v11 = v4;
                v12 = v5;
                v9 = 0;
                v10 = 0;
            }
            else {
                recyclerView0.mReusableIntPair[0] = 0;
                recyclerView0.mReusableIntPair[1] = 0;
                recyclerView0.scrollStep(v4, v5, recyclerView0.mReusableIntPair);
                int v6 = recyclerView0.mReusableIntPair[0];
                int v7 = recyclerView0.mReusableIntPair[1];
                u1 u10 = recyclerView0.mLayout.mSmoothScroller;
                if(u10 != null && !u10.isPendingInitialRun() && u10.isRunning()) {
                    int v8 = recyclerView0.mState.getItemCount();
                    if(v8 == 0) {
                        u10.e();
                    }
                    else {
                        if(u10.getTargetPosition() >= v8) {
                            u10.setTargetPosition(v8 - 1);
                        }
                        u10.a(v6, v7);
                    }
                }
                v9 = v7;
                v10 = v6;
                v11 = v4 - v6;
                v12 = v5 - v7;
            }
            if(!recyclerView0.mItemDecorations.isEmpty()) {
                recyclerView0.invalidate();
            }
            recyclerView0.mReusableIntPair[0] = 0;
            recyclerView0.mReusableIntPair[1] = 0;
            recyclerView0.dispatchNestedScroll(v10, v9, v11, v12, null, 1, recyclerView0.mReusableIntPair);
            int v13 = v11 - recyclerView0.mReusableIntPair[0];
            int v14 = v12 - recyclerView0.mReusableIntPair[1];
            if(v10 != 0 || v9 != 0) {
                recyclerView0.dispatchOnScrolled(v10, v9);
            }
            if(!recyclerView0.awakenScrollBars()) {
                recyclerView0.invalidate();
            }
            boolean z = overScroller0.getCurrX() == overScroller0.getFinalX();
            boolean z1 = overScroller0.getCurrY() == overScroller0.getFinalY();
            boolean z2 = overScroller0.isFinished() || (z || v13 != 0) && (z1 || v14 != 0);
            u1 u11 = recyclerView0.mLayout.mSmoothScroller;
            if(u11 != null && u11.isPendingInitialRun() || !z2) {
                this.a();
                Z z3 = recyclerView0.mGapWorker;
                if(z3 != null) {
                    z3.a(recyclerView0, v10, v9);
                }
            }
            else {
                if(recyclerView0.getOverScrollMode() != 2) {
                    int v15 = (int)overScroller0.getCurrVelocity();
                    if(v13 < 0) {
                        v16 = -v15;
                    }
                    else {
                        v16 = v13 <= 0 ? 0 : v15;
                    }
                    if(v14 < 0) {
                        v15 = -v15;
                    }
                    else if(v14 <= 0) {
                        v15 = 0;
                    }
                    recyclerView0.absorbGlows(v16, v15);
                }
                if(RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    X x0 = recyclerView0.mPrefetchRegistry;
                    int[] arr_v = x0.c;
                    if(arr_v != null) {
                        Arrays.fill(arr_v, -1);
                    }
                    x0.d = 0;
                }
            }
        }
        u1 u12 = recyclerView0.mLayout.mSmoothScroller;
        if(u12 != null && u12.isPendingInitialRun()) {
            u12.a(0, 0);
        }
        this.f = false;
        if(this.g) {
            recyclerView0.removeCallbacks(this);
            G0.postOnAnimation(recyclerView0, this);
            return;
        }
        recyclerView0.setScrollState(0);
        recyclerView0.stopNestedScroll(1);
    }

    public void smoothScrollBy(int v, int v1, int v2, Interpolator interpolator0) {
        RecyclerView recyclerView0 = this.h;
        if(v2 == 0x80000000) {
            int v3 = Math.abs(v);
            int v4 = Math.abs(v1);
            boolean z = v3 > v4;
            int v5 = z ? recyclerView0.getWidth() : recyclerView0.getHeight();
            if(!z) {
                v3 = v4;
            }
            v2 = Math.min(((int)((((float)v3) / ((float)v5) + 1.0f) * 300.0f)), 2000);
        }
        if(interpolator0 == null) {
            interpolator0 = RecyclerView.sQuinticInterpolator;
        }
        if(this.e != interpolator0) {
            this.e = interpolator0;
            this.d = new OverScroller(recyclerView0.getContext(), interpolator0);
        }
        this.c = 0;
        this.b = 0;
        recyclerView0.setScrollState(2);
        this.d.startScroll(0, 0, v, v1, v2);
        this.a();
    }

    public void stop() {
        this.h.removeCallbacks(this);
        this.d.abortAnimation();
    }
}

