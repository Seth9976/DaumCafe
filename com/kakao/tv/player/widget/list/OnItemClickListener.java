package com.kakao.tv.player.widget.list;

import com.kakao.tv.player.models.impression.LiveLink;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001A\u00020\u00042\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/widget/list/OnItemClickListener;", "", "Lcom/kakao/tv/player/models/impression/LiveLink;", "liveLink", "Lkotlin/L;", "onClicked", "(Lcom/kakao/tv/player/models/impression/LiveLink;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface OnItemClickListener {
    void onClicked(LiveLink arg1);
}

