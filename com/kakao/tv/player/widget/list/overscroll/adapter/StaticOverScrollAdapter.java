package com.kakao.tv.player.widget.list.overscroll.adapter;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001A\u00020\u0003H\u0016J\b\u0010\u0006\u001A\u00020\u0007H\u0016J\b\u0010\b\u001A\u00020\u0007H\u0016R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/adapter/StaticOverScrollAdapter;", "Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "getView", "isInAbsoluteEnd", "", "isInAbsoluteStart", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class StaticOverScrollAdapter implements IOverScrollAdapter {
    private final View view;

    public StaticOverScrollAdapter(View view0) {
        A.checkNotNullParameter(view0, "view");
        super();
        this.view = view0;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public View getView() {
        return this.view;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public boolean isInAbsoluteEnd() {
        return true;
    }

    @Override  // com.kakao.tv.player.widget.list.overscroll.adapter.IOverScrollAdapter
    public boolean isInAbsoluteStart() {
        return true;
    }
}

