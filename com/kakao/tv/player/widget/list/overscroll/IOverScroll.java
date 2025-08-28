package com.kakao.tv.player.widget.list.overscroll;

import android.view.View;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001A\u00020\u00072\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000B\u001A\u00020\u00072\b\u0010\u0006\u001A\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH&¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u0011R\u001C\u0010\u0017\u001A\u00020\u00128&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001C\u0010\u001A\u001A\u00020\u00128&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006\u001B"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/IOverScroll;", "", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollStateListener;", "listener", "Lkotlin/L;", "setOverScrollStateListener", "(Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollStateListener;)V", "Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollUpdateListener;", "setOverScrollUpdateListener", "(Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollUpdateListener;)V", "", "getCurrentState", "()I", "detach", "()V", "", "getDisableDragFwd", "()Z", "setDisableDragFwd", "(Z)V", "disableDragFwd", "getDisableDragBck", "setDisableDragBck", "disableDragBck", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface IOverScroll {
    void detach();

    int getCurrentState();

    boolean getDisableDragBck();

    boolean getDisableDragFwd();

    View getView();

    void setDisableDragBck(boolean arg1);

    void setDisableDragFwd(boolean arg1);

    void setOverScrollStateListener(IOverScrollStateListener arg1);

    void setOverScrollUpdateListener(IOverScrollUpdateListener arg1);
}

