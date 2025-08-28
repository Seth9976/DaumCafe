package com.kakao.tv.player.widget.list.overscroll.adapter;

import android.view.View;
import android.widget.AbsListView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001A\u00020\u0006H\u0002J\b\u0010\u0007\u001A\u00020\u0006H\u0002J\b\u0010\b\u001A\u00020\tH\u0016J\b\u0010\n\u001A\u00020\u0006H\u0016J\b\u0010\u000B\u001A\u00020\u0006H\u0016R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/adapter/AbsListViewOverScrollAdapter;", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;", "view", "Landroid/widget/AbsListView;", "(Landroid/widget/AbsListView;)V", "canScrollListDown", "", "casScrollListUp", "getView", "Landroid/view/View;", "isInAbsoluteEnd", "isInAbsoluteStart", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class AbsListViewOverScrollAdapter implements IOverScrollAdapter {
    private final AbsListView view;

    public AbsListViewOverScrollAdapter(AbsListView absListView0) {
        A.checkNotNullParameter(absListView0, "view");
        super();
        this.view = absListView0;
    }

    private final boolean canScrollListDown() {
        int v = this.view.getChildCount();
        int v1 = this.view.getCount();
        int v2 = this.view.getFirstVisiblePosition();
        View view0 = this.view.getChildAt(v - 1);
        A.checkNotNullExpressionValue(view0, "view.getChildAt(childCount - 1)");
        return v2 + v < v1 || view0.getBottom() > this.view.getHeight() - this.view.getListPaddingBottom();
    }

    private final boolean casScrollListUp() {
        View view0 = this.view.getChildAt(0);
        A.checkNotNullExpressionValue(view0, "view.getChildAt(0)");
        int v = view0.getTop();
        return this.view.getFirstVisiblePosition() > 0 || v < this.view.getListPaddingTop();
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public View getView() {
        return this.view;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public boolean isInAbsoluteEnd() {
        return this.view.getChildCount() > 0 && !this.canScrollListDown();
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public boolean isInAbsoluteStart() {
        return this.view.getChildCount() > 0 && !this.casScrollListUp();
    }
}

