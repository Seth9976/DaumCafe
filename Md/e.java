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
import net.daum.android.cafe.S0;
import u0.h;

public final class e extends a1 {
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;
    public final Context a;
    public Drawable b;
    public Drawable c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public int g;
    public final Rect h;
    public static final int[] i;

    static {
        e.i = new int[]{0x1010214};
    }

    public e(Context context0) {
        super();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = -1;
        this.h = new Rect();
        this.a = context0;
        context0.obtainStyledAttributes(e.i);
        this.setDrawable(h.getDrawable(context0, S0.line_divider));
        this.setOrientation(1);
    }

    public void addIgnorePosition(int v) {
        this.d.add(v);
    }

    public void addSecondaryDividerPosition(int v) {
        this.e.add(v);
    }

    public void clearIgnorePosition() {
        this.d = new ArrayList();
    }

    @Override  // androidx.recyclerview.widget.a1
    public void getItemOffsets(Rect rect0, View view0, RecyclerView recyclerView0, v1 v10) {
        Drawable drawable0;
        if(this.b != null && !this.d.contains(view0)) {
            int v = recyclerView0.getChildAdapterPosition(view0);
            if(this.f == -1 || this.f > v) {
                if(this.e.contains(recyclerView0.getChildAdapterPosition(view0))) {
                    drawable0 = this.c;
                    if(drawable0 == null) {
                        drawable0 = this.b;
                    }
                }
                else {
                    drawable0 = this.b;
                }
                if(this.g == 1) {
                    rect0.set(0, 0, 0, drawable0.getIntrinsicHeight());
                    return;
                }
                rect0.set(0, 0, drawable0.getIntrinsicWidth(), 0);
                return;
            }
        }
        rect0.set(0, 0, 0, 0);
    }

    @Override  // androidx.recyclerview.widget.a1
    public void onDraw(Canvas canvas0, RecyclerView recyclerView0, v1 v10) {
        int v10_1;
        int v9;
        int v2;
        int v1;
        if(recyclerView0.getLayoutManager() != null && this.b != null) {
            Rect rect0 = this.h;
            int v = 0;
            if(this.g == 1) {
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
                    int v4 = recyclerView0.getChildAdapterPosition(view0);
                    if(!this.d.contains(v4) && (this.f == -1 || this.f > v4)) {
                        recyclerView0.getDecoratedBoundsWithMargins(view0, rect0);
                        int v5 = rect0.bottom;
                        int v6 = Math.round(view0.getTranslationY()) + v5;
                        if(this.e.contains(v4)) {
                            Drawable drawable0 = this.c;
                            if(drawable0 != null) {
                                int v7 = drawable0.getIntrinsicHeight();
                                this.c.setBounds(v1, v6 - v7, v2, v6);
                                this.c.draw(canvas0);
                                goto label_30;
                            }
                        }
                        int v8 = this.b.getIntrinsicHeight();
                        this.b.setBounds(v1, v6 - v8, v2, v6);
                        this.b.draw(canvas0);
                    }
                label_30:
                    ++v;
                }
                canvas0.restore();
                return;
            }
            canvas0.save();
            if(recyclerView0.getClipToPadding()) {
                v9 = recyclerView0.getPaddingTop();
                v10_1 = recyclerView0.getHeight() - recyclerView0.getPaddingBottom();
                canvas0.clipRect(recyclerView0.getPaddingLeft(), v9, recyclerView0.getWidth() - recyclerView0.getPaddingRight(), v10_1);
            }
            else {
                v10_1 = recyclerView0.getHeight();
                v9 = 0;
            }
            int v11 = recyclerView0.getChildCount();
            while(v < v11) {
                View view1 = recyclerView0.getChildAt(v);
                int v12 = recyclerView0.getChildAdapterPosition(view1);
                if(!this.d.contains(v12)) {
                    recyclerView0.getLayoutManager().getDecoratedBoundsWithMargins(view1, rect0);
                    int v13 = rect0.right;
                    int v14 = Math.round(view1.getTranslationX()) + v13;
                    int v15 = v14 - this.b.getIntrinsicWidth();
                    if(this.e.contains(v12)) {
                        Drawable drawable1 = this.c;
                        if(drawable1 != null) {
                            drawable1.setBounds(v15, v9, v14, v10_1);
                            this.c.draw(canvas0);
                            goto label_59;
                        }
                    }
                    this.b.setBounds(v15, v9, v14, v10_1);
                    this.b.draw(canvas0);
                }
            label_59:
                ++v;
            }
            canvas0.restore();
        }
    }

    public void setDrawable(Drawable drawable0) {
        if(drawable0 == null) {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
        this.b = drawable0;
    }

    public void setIgnorePosition(ArrayList arrayList0) {
        this.d = arrayList0;
    }

    public void setIgnorePositionAfter(int v) {
        this.f = v;
    }

    public void setOrientation(int v) {
        if(v != 0 && v != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
        this.g = v;
    }

    public void setSecondaryDivider(int v) {
        this.c = h.getDrawable(this.a, v);
    }

    public void setSecondaryDividerPosition(ArrayList arrayList0) {
        this.e = arrayList0;
    }
}

