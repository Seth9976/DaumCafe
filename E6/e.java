package E6;

import D6.k;
import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;

public final class e extends j0 {
    public static final b Companion;
    public int a;
    public final c b;
    public final d c;
    public final a d;

    static {
        e.Companion = new b(null);
    }

    public e(a a0) {
        A.checkNotNullParameter(a0, "mAdapter");
        super();
        this.d = a0;
        this.a = -1;
        this.b = c.INSTANCE;
        this.c = d.INSTANCE;
    }

    @Override  // androidx.recyclerview.widget.j0
    public void clearView(RecyclerView recyclerView0, z1 z10) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(z10, "viewHolder");
        super.clearView(recyclerView0, z10);
        A.checkNotNullExpressionValue(z10.itemView, "viewHolder.itemView");
        z10.itemView.setAlpha(1.0f);
        A.checkNotNullExpressionValue(z10.itemView, "viewHolder.itemView");
        z10.itemView.setScaleX(1.0f);
        A.checkNotNullExpressionValue(z10.itemView, "viewHolder.itemView");
        z10.itemView.setScaleY(1.0f);
        ((k)this.d).onItemClear();
    }

    @Override  // androidx.recyclerview.widget.j0
    public int getMovementFlags(RecyclerView recyclerView0, z1 z10) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(z10, "viewHolder");
        return j0.makeMovementFlags(3, 0);
    }

    @Override  // androidx.recyclerview.widget.j0
    public int interpolateOutOfBoundsScroll(RecyclerView recyclerView0, int v, int v1, int v2, long v3) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        if(this.a == -1) {
            this.a = recyclerView0.getResources().getDimensionPixelSize(y1.b.item_touch_helper_max_drag_scroll_per_frame);
        }
        int v4 = this.a;
        float f = 1.0f;
        int v5 = (int)(this.c.getInterpolation(Math.min(1.0f, ((float)Math.abs(v1)) * 1.0f / ((float)v))) * ((float)(((int)Math.signum(v1)) * v4)));
        if(v3 <= 500L) {
            f = ((float)v3) / 500.0f;
        }
        int v6 = (int)(this.b.getInterpolation(f) * ((float)v5));
        if(v6 == 0) {
            return v1 <= 0 ? -1 : 1;
        }
        return v6;
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean isLongPressDragEnabled() {
        return false;
    }

    @Override  // androidx.recyclerview.widget.j0
    public void onChildDraw(Canvas canvas0, RecyclerView recyclerView0, z1 z10, float f, float f1, int v, boolean z) {
        A.checkNotNullParameter(canvas0, "c");
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(z10, "viewHolder");
        if(v == 2) {
            super.onChildDraw(canvas0, recyclerView0, z10, f, f1, 2, z);
        }
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean onMove(RecyclerView recyclerView0, z1 z10, z1 z11) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        A.checkNotNullParameter(z10, "source");
        A.checkNotNullParameter(z11, "target");
        if(z10.getAdapterPosition() != 0 && z11.getAdapterPosition() != 0) {
            int v = z10.getAdapterPosition();
            int v1 = z11.getAdapterPosition();
            ((k)this.d).onItemMove(v, v1);
            return true;
        }
        return false;
    }

    @Override  // androidx.recyclerview.widget.j0
    public void onSelectedChanged(z1 z10, int v) {
        if(v != 0 && z10 != null) {
            A.checkNotNullExpressionValue(z10.itemView, "viewHolder.itemView");
            z10.itemView.setAlpha(0.9f);
            A.checkNotNullExpressionValue(z10.itemView, "viewHolder.itemView");
            z10.itemView.setScaleX(1.05f);
            A.checkNotNullExpressionValue(z10.itemView, "viewHolder.itemView");
            z10.itemView.setScaleY(1.05f);
        }
        super.onSelectedChanged(z10, v);
    }

    @Override  // androidx.recyclerview.widget.j0
    public void onSwiped(z1 z10, int v) {
        A.checkNotNullParameter(z10, "viewHolder");
    }
}

