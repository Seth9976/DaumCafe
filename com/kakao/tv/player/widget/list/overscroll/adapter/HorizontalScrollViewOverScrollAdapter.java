package com.kakao.tv.player.widget.list.overscroll.adapter;

import android.view.View;
import android.widget.HorizontalScrollView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001A\u00020\u0006H\u0016J\b\u0010\u0007\u001A\u00020\bH\u0016J\b\u0010\t\u001A\u00020\bH\u0016R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/adapter/HorizontalScrollViewOverScrollAdapter;", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;", "view", "Landroid/widget/HorizontalScrollView;", "(Landroid/widget/HorizontalScrollView;)V", "getView", "Landroid/view/View;", "isInAbsoluteEnd", "", "isInAbsoluteStart", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class HorizontalScrollViewOverScrollAdapter implements IOverScrollAdapter {
    private final HorizontalScrollView view;

    public HorizontalScrollViewOverScrollAdapter(HorizontalScrollView horizontalScrollView0) {
        A.checkNotNullParameter(horizontalScrollView0, "view");
        super();
        this.view = horizontalScrollView0;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public View getView() {
        return this.view;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public boolean isInAbsoluteEnd() {
        return !this.view.canScrollHorizontally(1);
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public boolean isInAbsoluteStart() {
        return !this.view.canScrollHorizontally(-1);
    }
}

