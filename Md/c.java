package Md;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.v1;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.S0;
import u0.h;

public final class c extends a1 {
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;
    public Drawable a;
    public final ArrayList b;
    public int c;
    public final Rect d;

    public c(Context context0) {
        this(context0, S0.line_divider);
    }

    public c(Context context0, int v) {
        super();
        this.b = new ArrayList();
        this.d = new Rect();
        this.setDrawable(h.getDrawable(context0, v));
        this.setOrientation(1);
    }

    public void addIgnorePosition(int v) {
        this.b.add(v);
    }

    public void clearIgnorePosition() {
        this.b.clear();
    }

    @Override  // androidx.recyclerview.widget.a1
    public void getItemOffsets(Rect rect0, View view0, RecyclerView recyclerView0, v1 v10) {
        Drawable drawable0 = this.a;
        if(drawable0 == null) {
            rect0.set(0, 0, 0, 0);
            return;
        }
        if(this.c == 1) {
            rect0.set(0, 0, 0, drawable0.getIntrinsicHeight());
            return;
        }
        rect0.set(0, 0, drawable0.getIntrinsicWidth(), 0);
    }

    @Override  // androidx.recyclerview.widget.a1
    public void onDraw(Canvas canvas0, RecyclerView recyclerView0, v1 v10) {
        int v8;
        int v7;
        int v2;
        int v1;
        if(recyclerView0.getLayoutManager() != null && this.a != null) {
            ArrayList arrayList0 = this.b;
            Rect rect0 = this.d;
            int v = 0;
            if(this.c == 1) {
                canvas0.save();
                if(recyclerView0.getClipToPadding()) {
                    v1 = recyclerView0.getPaddingLeft();
                    v2 = recyclerView0.getWidth() - recyclerView0.getPaddingRight();
                    canvas0.clipRect(v1, recyclerView0.getPaddingTop(), v2, recyclerView0.getHeight() - recyclerView0.getPaddingBottom());
                }
                else {
                    v2 = recyclerView0.getWidth();
                    v1 = 0;
                }
                int v3 = recyclerView0.getChildCount();
                while(v < v3) {
                    View view0 = recyclerView0.getChildAt(v);
                    if(!arrayList0.contains(recyclerView0.getChildAdapterPosition(view0))) {
                        recyclerView0.getDecoratedBoundsWithMargins(view0, rect0);
                        int v4 = rect0.bottom;
                        int v5 = Math.round(view0.getTranslationY());
                        int v6 = this.a.getIntrinsicHeight();
                        this.a.setBounds(v1, v5 + v4 - v6, v2, v5 + v4);
                        this.a.draw(canvas0);
                    }
                    ++v;
                }
                canvas0.restore();
                return;
            }
            canvas0.save();
            if(recyclerView0.getClipToPadding()) {
                v7 = recyclerView0.getPaddingTop();
                v8 = recyclerView0.getHeight() - recyclerView0.getPaddingBottom();
                canvas0.clipRect(recyclerView0.getPaddingLeft(), v7, recyclerView0.getWidth() - recyclerView0.getPaddingRight(), v8);
            }
            else {
                v8 = recyclerView0.getHeight();
                v7 = 0;
            }
            int v9 = recyclerView0.getChildCount();
            while(v < v9) {
                View view1 = recyclerView0.getChildAt(v);
                if(!arrayList0.contains(recyclerView0.getChildAdapterPosition(view1))) {
                    recyclerView0.getLayoutManager().getDecoratedBoundsWithMargins(view1, rect0);
                    int v10_1 = rect0.right;
                    int v11 = Math.round(view1.getTranslationX());
                    int v12 = this.a.getIntrinsicWidth();
                    this.a.setBounds(v11 + v10_1 - v12, v7, v11 + v10_1, v8);
                    this.a.draw(canvas0);
                }
                ++v;
            }
            canvas0.restore();
        }
    }

    public void setDrawable(Drawable drawable0) {
        if(drawable0 == null) {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
        this.a = drawable0;
    }

    public void setIgnorePosition(List list0) {
        this.b.clear();
        this.b.addAll(list0);
    }

    public void setOrientation(int v) {
        if(v != 0 && v != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
        this.c = v;
    }
}

