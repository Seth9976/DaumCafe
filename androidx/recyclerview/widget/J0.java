package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.view.animation.Interpolator;
import androidx.core.view.G0;
import java.util.List;
import y1.b;

public abstract class j0 {
    private static final int ABS_HORIZONTAL_DIR_FLAGS = 0xC0C0C;
    public static final int DEFAULT_DRAG_ANIMATION_DURATION = 200;
    public static final int DEFAULT_SWIPE_ANIMATION_DURATION = 0xFA;
    private static final long DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS = 2000L;
    static final int RELATIVE_DIR_FLAGS = 0x303030;
    private int mCachedMaxScrollSpeed;
    private static final Interpolator sDragScrollInterpolator;
    private static final Interpolator sDragViewScrollCapInterpolator;

    static {
        j0.sDragScrollInterpolator = new h0();  // 初始化器: Ljava/lang/Object;-><init>()V
        j0.sDragViewScrollCapInterpolator = new i0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public j0() {
        super();
        this.mCachedMaxScrollSpeed = -1;
    }

    public boolean canDropOver(RecyclerView recyclerView0, z1 z10, z1 z11) {
        return true;
    }

    @SuppressLint({"UnknownNullness"})
    public z1 chooseDropTarget(z1 z10, List list0, int v, int v1) {
        int v2 = z10.itemView.getWidth();
        int v3 = z10.itemView.getHeight();
        int v4 = v - z10.itemView.getLeft();
        int v5 = v1 - z10.itemView.getTop();
        int v6 = list0.size();
        z1 z11 = null;
        int v7 = -1;
        for(int v8 = 0; v8 < v6; ++v8) {
            z1 z12 = (z1)list0.get(v8);
            if(v4 > 0) {
                int v9 = z12.itemView.getRight() - (v2 + v);
                if(v9 < 0 && z12.itemView.getRight() > z10.itemView.getRight()) {
                    int v10 = Math.abs(v9);
                    if(v10 > v7) {
                        z11 = z12;
                        v7 = v10;
                    }
                }
            }
            if(v4 < 0) {
                int v11 = z12.itemView.getLeft() - v;
                if(v11 > 0 && z12.itemView.getLeft() < z10.itemView.getLeft()) {
                    int v12 = Math.abs(v11);
                    if(v12 > v7) {
                        z11 = z12;
                        v7 = v12;
                    }
                }
            }
            if(v5 < 0) {
                int v13 = z12.itemView.getTop() - v1;
                if(v13 > 0 && z12.itemView.getTop() < z10.itemView.getTop()) {
                    int v14 = Math.abs(v13);
                    if(v14 > v7) {
                        z11 = z12;
                        v7 = v14;
                    }
                }
            }
            if(v5 > 0) {
                int v15 = z12.itemView.getBottom() - (v3 + v1);
                if(v15 < 0 && z12.itemView.getBottom() > z10.itemView.getBottom()) {
                    int v16 = Math.abs(v15);
                    if(v16 > v7) {
                        z11 = z12;
                        v7 = v16;
                    }
                }
            }
        }
        return z11;
    }

    public void clearView(RecyclerView recyclerView0, z1 z10) {
        q0.a.clearView(z10.itemView);
    }

    public int convertToAbsoluteDirection(int v, int v1) {
        if((v & 0x303030) == 0) {
            return v;
        }
        if(v1 == 0) {
            return 0xFFCFCFCF & v | (v & 0x303030) >> 2;
        }
        int v2 = (v & 0x303030) >> 1;
        return 0xFFCFCFCF & v | 0xFFCFCFCF & v2 | (v2 & 0x303030) >> 2;
    }

    public static int convertToRelativeDirection(int v, int v1) {
        if((v & 0xC0C0C) == 0) {
            return v;
        }
        if(v1 == 0) {
            return 0xFFF3F3F3 & v | (v & 0xC0C0C) << 2;
        }
        int v2 = (v & 0xC0C0C) << 1;
        return 0xFFF3F3F3 & v | 0xFFF3F3F3 & v2 | (v2 & 0xC0C0C) << 2;
    }

    public final int getAbsoluteMovementFlags(RecyclerView recyclerView0, z1 z10) {
        return this.convertToAbsoluteDirection(this.getMovementFlags(recyclerView0, z10), G0.getLayoutDirection(recyclerView0));
    }

    public long getAnimationDuration(RecyclerView recyclerView0, int v, float f, float f1) {
        Y0 y00 = recyclerView0.getItemAnimator();
        if(y00 == null) {
            return v == 8 ? 200L : 0xFAL;
        }
        return v == 8 ? y00.getMoveDuration() : y00.getRemoveDuration();
    }

    public int getBoundingBoxMargin() {
        return 0;
    }

    public static p0 getDefaultUIUtil() {
        return q0.a;
    }

    public float getMoveThreshold(z1 z10) {
        return 0.5f;
    }

    public abstract int getMovementFlags(RecyclerView arg1, z1 arg2);

    public float getSwipeEscapeVelocity(float f) [...] // Inlined contents

    public float getSwipeThreshold(z1 z10) {
        return 0.5f;
    }

    public float getSwipeVelocityThreshold(float f) [...] // Inlined contents

    public boolean hasDragFlag(RecyclerView recyclerView0, z1 z10) {
        return (this.getAbsoluteMovementFlags(recyclerView0, z10) & 0xFF0000) != 0;
    }

    public boolean hasSwipeFlag(RecyclerView recyclerView0, z1 z10) {
        return (this.getAbsoluteMovementFlags(recyclerView0, z10) & 0xFF00) != 0;
    }

    public int interpolateOutOfBoundsScroll(RecyclerView recyclerView0, int v, int v1, int v2, long v3) {
        if(this.mCachedMaxScrollSpeed == -1) {
            this.mCachedMaxScrollSpeed = recyclerView0.getResources().getDimensionPixelSize(b.item_touch_helper_max_drag_scroll_per_frame);
        }
        int v4 = this.mCachedMaxScrollSpeed;
        float f = 1.0f;
        int v5 = (int)(j0.sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, ((float)Math.abs(v1)) * 1.0f / ((float)v))) * ((float)(((int)Math.signum(v1)) * v4)));
        if(v3 <= 2000L) {
            f = ((float)v3) / 2000.0f;
        }
        int v6 = (int)(j0.sDragScrollInterpolator.getInterpolation(f) * ((float)v5));
        if(v6 == 0) {
            return v1 <= 0 ? -1 : 1;
        }
        return v6;
    }

    public boolean isItemViewSwipeEnabled() {
        return true;
    }

    public boolean isLongPressDragEnabled() {
        return true;
    }

    public static int makeFlag(int v, int v1) [...] // Inlined contents

    public static int makeMovementFlags(int v, int v1) {
        return v << 16 | (v1 << 8 | (v1 | v));
    }

    public void onChildDraw(Canvas canvas0, RecyclerView recyclerView0, z1 z10, float f, float f1, int v, boolean z) {
        q0.a.onDraw(canvas0, recyclerView0, z10.itemView, f, f1, v, z);
    }

    public void onChildDrawOver(Canvas canvas0, RecyclerView recyclerView0, @SuppressLint({"UnknownNullness"}) z1 z10, float f, float f1, int v, boolean z) {
        q0.a.onDrawOver(canvas0, recyclerView0, z10.itemView, f, f1, v, z);
    }

    public void onDraw(Canvas canvas0, RecyclerView recyclerView0, z1 z10, List list0, int v, float f, float f1) {
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            m0 m00 = (m0)list0.get(v2);
            m00.update();
            int v3 = canvas0.save();
            this.onChildDraw(canvas0, recyclerView0, m00.f, m00.j, m00.k, m00.g, false);
            canvas0.restoreToCount(v3);
        }
        if(z10 != null) {
            int v4 = canvas0.save();
            this.onChildDraw(canvas0, recyclerView0, z10, f, f1, v, true);
            canvas0.restoreToCount(v4);
        }
    }

    public void onDrawOver(Canvas canvas0, RecyclerView recyclerView0, z1 z10, List list0, int v, float f, float f1) {
        int v1 = list0.size();
        boolean z = false;
        for(int v2 = 0; v2 < v1; ++v2) {
            m0 m00 = (m0)list0.get(v2);
            int v3 = canvas0.save();
            this.onChildDrawOver(canvas0, recyclerView0, m00.f, m00.j, m00.k, m00.g, false);
            canvas0.restoreToCount(v3);
        }
        if(z10 != null) {
            int v4 = canvas0.save();
            this.onChildDrawOver(canvas0, recyclerView0, z10, f, f1, v, true);
            canvas0.restoreToCount(v4);
        }
        for(int v5 = v1 - 1; v5 >= 0; --v5) {
            m0 m01 = (m0)list0.get(v5);
            boolean z1 = m01.m;
            if(z1 && !m01.i) {
                list0.remove(v5);
            }
            else if(!z1) {
                z = true;
            }
        }
        if(z) {
            recyclerView0.invalidate();
        }
    }

    public abstract boolean onMove(RecyclerView arg1, z1 arg2, z1 arg3);

    public void onMoved(RecyclerView recyclerView0, z1 z10, int v, z1 z11, int v1, int v2, int v3) {
        f1 f10 = recyclerView0.getLayoutManager();
        if(f10 instanceof n0) {
            ((n0)f10).prepareForDrop(z10.itemView, z11.itemView, v2, v3);
            return;
        }
        if(f10.canScrollHorizontally()) {
            if(f10.getDecoratedLeft(z11.itemView) <= recyclerView0.getPaddingLeft()) {
                recyclerView0.scrollToPosition(v1);
            }
            if(f10.getDecoratedRight(z11.itemView) >= recyclerView0.getWidth() - recyclerView0.getPaddingRight()) {
                recyclerView0.scrollToPosition(v1);
            }
        }
        if(f10.canScrollVertically()) {
            if(f10.getDecoratedTop(z11.itemView) <= recyclerView0.getPaddingTop()) {
                recyclerView0.scrollToPosition(v1);
            }
            if(f10.getDecoratedBottom(z11.itemView) >= recyclerView0.getHeight() - recyclerView0.getPaddingBottom()) {
                recyclerView0.scrollToPosition(v1);
            }
        }
    }

    public void onSelectedChanged(z1 z10, int v) {
        if(z10 != null) {
            q0.a.onSelected(z10.itemView);
        }
    }

    public abstract void onSwiped(z1 arg1, int arg2);
}

