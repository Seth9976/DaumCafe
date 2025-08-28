package com.kakao.tv.player.widget.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.v1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001A\u00020\u00122\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001A\u00020\u00122\u0006\u0010\u0004\u001A\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001A\u00020\u00122\u0006\u0010\u0005\u001A\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0003\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0016\u0010\u0004\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u0016\u0010\u0005\u001A\u00020\u00028\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001A¨\u0006\u001B"}, d2 = {"Lcom/kakao/tv/player/widget/decoration/KTVMarginItemDecoration;", "Landroidx/recyclerview/widget/a1;", "", "firstMargin", "lastMargin", "defaultMargin", "", "isVertical", "<init>", "(IIIZ)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/v1;", "state", "Lkotlin/L;", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/v1;)V", "setFirstMargin", "(I)V", "setLastMargin", "setDefaultMargin", "I", "Z", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVMarginItemDecoration extends a1 {
    private int defaultMargin;
    private int firstMargin;
    private final boolean isVertical;
    private int lastMargin;

    public KTVMarginItemDecoration(int v, int v1, int v2, boolean z) {
        super();
        this.firstMargin = v;
        this.lastMargin = v1;
        this.defaultMargin = v2;
        this.isVertical = z;
    }

    @Override  // androidx.recyclerview.widget.a1
    public void getItemOffsets(Rect rect0, View view0, RecyclerView recyclerView0, v1 v10) {
        A.checkNotNullParameter(rect0, "outRect");
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(recyclerView0, "parent");
        A.checkNotNullParameter(v10, "state");
        super.getItemOffsets(rect0, view0, recyclerView0, v10);
        int v = recyclerView0.getChildAdapterPosition(view0);
        if(v == -1) {
            return;
        }
        if(v != 0) {
            if(this.isVertical) {
                rect0.top = this.defaultMargin;
            }
            else {
                rect0.left = this.defaultMargin;
            }
        }
        else if(this.isVertical) {
            rect0.top = this.firstMargin;
        }
        else {
            rect0.left = this.firstMargin;
        }
        Q0 q00 = recyclerView0.getAdapter();
        if(v == (q00 == null ? 0 : q00.getItemCount()) - 1) {
            if(this.isVertical) {
                rect0.bottom = this.lastMargin;
                return;
            }
            rect0.right = this.lastMargin;
        }
    }

    public final void setDefaultMargin(int v) {
        this.defaultMargin = v;
    }

    public final void setFirstMargin(int v) {
        this.firstMargin = v;
    }

    public final void setLastMargin(int v) {
        this.lastMargin = v;
    }
}

