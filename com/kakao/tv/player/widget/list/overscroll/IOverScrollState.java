package com.kakao.tv.player.widget.list.overscroll;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/widget/list/overscroll/IOverScrollState;", "", "()V", "STATE_BOUNCE_BACK", "", "STATE_DRAG_END_SIDE", "STATE_DRAG_START_SIDE", "STATE_IDLE", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class IOverScrollState {
    public static final IOverScrollState INSTANCE = null;
    public static final int STATE_BOUNCE_BACK = 3;
    public static final int STATE_DRAG_END_SIDE = 2;
    public static final int STATE_DRAG_START_SIDE = 1;
    public static final int STATE_IDLE;

    static {
        IOverScrollState.INSTANCE = new IOverScrollState();
    }

    private IOverScrollState() {
        super();
    }
}

