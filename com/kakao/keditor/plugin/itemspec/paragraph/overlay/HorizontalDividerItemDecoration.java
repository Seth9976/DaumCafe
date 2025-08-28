package com.kakao.keditor.plugin.itemspec.paragraph.overlay;

import W7.d;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.v1;
import com.kakao.keditor.R.drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001F\u0010\r\u001A\u00020\f2\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000EJ\'\u0010\u0012\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0011\u001A\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001A\u00020\f2\u0006\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0011\u001A\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001AR\u0018\u0010\u001C\u001A\u0004\u0018\u00010\u001B8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001C\u0010\u001DR\u0014\u0010\u001E\u001A\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001E\u0010\u001F¨\u0006 "}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/paragraph/overlay/HorizontalDividerItemDecoration;", "Landroidx/recyclerview/widget/a1;", "Landroid/content/Context;", "context", "", "spanCount", "<init>", "(Landroid/content/Context;I)V", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Lkotlin/L;", "drawLine", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "c", "Landroidx/recyclerview/widget/v1;", "state", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/v1;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/v1;)V", "I", "Landroid/graphics/drawable/Drawable;", "mDivider", "Landroid/graphics/drawable/Drawable;", "mBounds", "Landroid/graphics/Rect;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class HorizontalDividerItemDecoration extends a1 {
    private final Rect mBounds;
    private Drawable mDivider;
    private final int spanCount;

    public HorizontalDividerItemDecoration(Context context0, int v) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.spanCount = v;
        this.mDivider = context0.getDrawable(drawable.ke_shape_line_divider);
        this.mBounds = new Rect();
    }

    private final void drawLine(Canvas canvas0, RecyclerView recyclerView0) {
        int v = recyclerView0.getChildCount();
        int v1 = v % this.spanCount == 0 ? this.spanCount : v % this.spanCount;
        for(int v2 = 0; v2 < v - v1; ++v2) {
            View view0 = recyclerView0.getChildAt(v2);
            f1 f10 = recyclerView0.getLayoutManager();
            if(f10 != null) {
                f10.getDecoratedBoundsWithMargins(view0, this.mBounds);
            }
            int v3 = this.mBounds.bottom;
            int v4 = d.roundToInt(view0.getTranslationY()) + v3;
            int v5 = this.mDivider == null ? 0 : this.mDivider.getIntrinsicHeight();
            int v6 = this.mBounds.left;
            int v7 = this.mBounds.right;
            Drawable drawable0 = this.mDivider;
            if(drawable0 != null) {
                drawable0.setBounds(v6, v4 - v5, v7, v4);
            }
            Drawable drawable1 = this.mDivider;
            if(drawable1 != null) {
                drawable1.draw(canvas0);
            }
        }
    }

    @Override  // androidx.recyclerview.widget.a1
    public void getItemOffsets(Rect rect0, View view0, RecyclerView recyclerView0, v1 v10) {
        A.checkNotNullParameter(rect0, "outRect");
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(recyclerView0, "parent");
        A.checkNotNullParameter(v10, "state");
        rect0.set(0, 0, 0, (this.mDivider == null ? 0 : this.mDivider.getIntrinsicHeight()));
    }

    @Override  // androidx.recyclerview.widget.a1
    public void onDrawOver(Canvas canvas0, RecyclerView recyclerView0, v1 v10) {
        A.checkNotNullParameter(canvas0, "c");
        A.checkNotNullParameter(recyclerView0, "parent");
        A.checkNotNullParameter(v10, "state");
        this.drawLine(canvas0, recyclerView0);
    }
}

