package com.kakao.tv.player.widget.list.overscroll.adapter;

import android.view.View;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H&J\b\u0010\u0004\u001A\u00020\u0005H&J\b\u0010\u0006\u001A\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/adapter/IOverScrollAdapter;", "", "getView", "Landroid/view/View;", "isInAbsoluteEnd", "", "isInAbsoluteStart", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface IOverScrollAdapter {
    View getView();

    boolean isInAbsoluteEnd();

    boolean isInAbsoluteStart();
}

