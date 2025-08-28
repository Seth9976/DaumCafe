package V6;

import B6.c;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j0;
import androidx.recyclerview.widget.z1;
import java.util.Objects;
import y1.b;

public final class s extends j0 {
    public final q a;
    public final t b;
    public final RecyclerView c;
    public final RectF d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public int j;
    public static final r k;

    static {
        s.k = new r();
    }

    public s(RecyclerView recyclerView0, q q0, t t0) {
        super();
        this.d = new RectF();
        this.e = -1;
        this.f = -1;
        this.g = -1;
        this.j = -1;
        this.a = q0;
        this.c = recyclerView0;
        this.b = t0;
    }

    // 去混淆评级： 低(20)
    public static boolean a(f f0) {
        return f0 instanceof a || f0 instanceof h;
    }

    @Override  // androidx.recyclerview.widget.j0
    public void clearView(RecyclerView recyclerView0, z1 z10) {
        super.clearView(recyclerView0, z10);
        RecyclerView recyclerView1 = this.c;
        Q0 q00 = recyclerView1.getAdapter();
        Objects.requireNonNull(q00);
        f f0 = ((e)q00).getItem(z10.getAdapterPosition());
        if(((e)recyclerView1.getAdapter()).getSelectedItem() != null && f0 != null && !f0.getItemId().equals(((e)recyclerView1.getAdapter()).getSelectedItem().getItemId())) {
            ((e)recyclerView1.getAdapter()).getItem(z10.getAdapterPosition()).setIconImage(((d)z10).b);
        }
        z10.itemView.setAlpha(1.0f);
        z10.itemView.setScaleX(1.0f);
        z10.itemView.setScaleY(1.0f);
        z10.itemView.setBackgroundResource(B6.d.emoticon_bottom);
        ((p)this.b).onItemClear();
        if(this.f > -1 && f0 instanceof a) {
            z10.itemView.setAlpha(0.0f);
            ((e)this.a).onItemDismiss(this.f);
            return;
        }
        z10.itemView.setAlpha(1.0f);
    }

    @Override  // androidx.recyclerview.widget.j0
    public int getBoundingBoxMargin() {
        return this.c == null || !this.i ? super.getBoundingBoxMargin() : this.c.getHeight();
    }

    @Override  // androidx.recyclerview.widget.j0
    public int getMovementFlags(RecyclerView recyclerView0, z1 z10) {
        return j0.makeMovementFlags(15, 0);
    }

    @Override  // androidx.recyclerview.widget.j0
    public int interpolateOutOfBoundsScroll(RecyclerView recyclerView0, int v, int v1, int v2, long v3) {
        if(this.j == -1) {
            this.j = recyclerView0.getResources().getDimensionPixelSize(b.item_touch_helper_max_drag_scroll_per_frame);
        }
        float f = 1.0f;
        int v4 = (int)(s.k.getInterpolation(Math.min(1.0f, ((float)Math.abs(v1)) * 1.0f / ((float)v))) * ((float)(((int)Math.signum(v1)) * this.j)));
        if(v3 <= 500L) {
            f = ((float)v3) / 500.0f;
        }
        int v5 = (int)(f * ((float)v4));
        if(v5 == 0) {
            return v1 <= 0 ? -1 : 1;
        }
        return v5;
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean isLongPressDragEnabled() {
        return true;
    }

    @Override  // androidx.recyclerview.widget.j0
    public void onChildDraw(Canvas canvas0, RecyclerView recyclerView0, z1 z10, float f, float f1, int v, boolean z) {
        if(this.h && v == 2 && this.f == -1) {
            Q0 q00 = this.c.getAdapter();
            Objects.requireNonNull(q00);
            if(!s.a(((e)q00).getItem(z10.getAdapterPosition()))) {
                return;
            }
            float f2 = z10.itemView.getX();
            float f3 = z10.itemView.getY();
            float f4 = z10.itemView.getX() + ((float)z10.itemView.getWidth());
            float f5 = z10.itemView.getY() + ((float)z10.itemView.getHeight());
            boolean z1 = this.d.intersects(f2, f3, f4, f5);
            boolean z2 = false;
            t t0 = this.b;
            if(z1) {
                ((p)t0).onTrashHover(true);
                z10.itemView.setAlpha(0.9f);
                this.e = z10.getAdapterPosition();
                this.g = -1;
            }
            else {
                ((p)t0).onTrashHover(false);
                this.e = -1;
                z10.itemView.setAlpha(1.0f);
            }
            if(z10.itemView.getX() + ((float)z10.itemView.getWidth()) > ((float)recyclerView0.getRight()) || z10.itemView.getX() < ((float)recyclerView0.getLeft())) {
                z2 = true;
            }
            this.i = z2;
            super.onChildDraw(canvas0, recyclerView0, z10, f, f1, 2, z);
        }
    }

    @Override  // androidx.recyclerview.widget.j0
    public boolean onMove(RecyclerView recyclerView0, z1 z10, z1 z11) {
        if(z10.getItemViewType() != z11.getItemViewType()) {
            return false;
        }
        Q0 q00 = this.c.getAdapter();
        Objects.requireNonNull(q00);
        f f0 = ((e)q00).getItem(z10.getAdapterPosition());
        int v = z11.getAdapterPosition();
        if(s.a(f0) && s.a(((e)this.c.getAdapter()).getItem(v))) {
            this.g = z11.getAdapterPosition();
            int v1 = z10.getAdapterPosition();
            int v2 = z11.getAdapterPosition();
            ((e)this.a).onItemMove(v1, v2);
            return true;
        }
        return false;
    }

    @Override  // androidx.recyclerview.widget.j0
    public void onSelectedChanged(z1 z10, int v) {
        super.onSelectedChanged(z10, v);
        q q0 = this.a;
        if(v == 0) {
            int v1 = this.e;
            if(v1 > -1) {
                this.f = v1;
                this.e = -1;
                return;
            }
            int v2 = this.g;
            if(v2 > -1) {
                ((e)q0).onItemIdle(v2);
                this.g = -1;
            }
        }
        else if(z10 instanceof d) {
            RecyclerView recyclerView0 = this.c;
            if(s.a(((e)recyclerView0.getAdapter()).getItem(z10.getAdapterPosition()))) {
                this.i = false;
                this.f = -1;
                this.e = -1;
                ((e)recyclerView0.getAdapter()).getItem(z10.getAdapterPosition()).setIconOnImage(((d)z10).b);
                z10.itemView.setAlpha(1.0f);
                z10.itemView.setScaleX(1.3f);
                z10.itemView.setScaleY(1.3f);
                z10.itemView.setBackgroundResource(B6.d.tab_menu_select);
                if(((p)this.b).onItemSelected()) {
                    this.h = true;
                    Resources resources0 = recyclerView0.getContext().getResources();
                    float f = ((float)recyclerView0.getWidth()) / 2.0f;
                    float f1 = resources0.getDimension(c.emoticon_tab_height);
                    float f2 = ((float)recyclerView0.getWidth()) / 2.0f;
                    float f3 = resources0.getDimension(c.emoticon_tab_height);
                    float f4 = (float)recyclerView0.getTop();
                    float f5 = (((float)recyclerView0.getHeight()) - resources0.getDimension(c.emoticon_tab_trash_btn_height)) / 2.0f + f4;
                    float f6 = resources0.getDimension(c.emoticon_tab_trash_btn_height);
                    this.d.set(f - f1, f5, f3 + f2, f6 + f5);
                }
                else {
                    this.clearView(recyclerView0, z10);
                    this.h = false;
                }
                ((e)q0).onItemSelected(z10.getAdapterPosition());
            }
        }
    }

    @Override  // androidx.recyclerview.widget.j0
    public void onSwiped(z1 z10, int v) {
    }
}

