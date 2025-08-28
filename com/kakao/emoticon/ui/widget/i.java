package com.kakao.emoticon.ui.widget;

import O6.d;
import android.os.Handler.Callback;
import android.os.Message;
import com.kakao.emoticon.model.EmoticonViewParam;
import com.kakao.emoticon.net.response.EmoticonInfo;
import com.kakao.emoticon.net.response.ItemSubType;

public final class i implements Handler.Callback {
    public final j b;

    public i(j j0) {
        super();
        this.b = j0;
    }

    @Override  // android.os.Handler$Callback
    public final boolean handleMessage(Message message0) {
        j j0 = this.b;
        j.access$setCurrentPlayIdx$p(j0, j.access$getCurrentPlayIdx$p(j0) + 1);
        if(j.access$getCurrentPlayIdx$p(j0) == 3 && !j.access$isMoreBtnOn$p(j0)) {
            j.access$onMoreBtn(j0);
        }
        if(j.access$getCurrentPlayIdx$p(j0) == 5) {
            j.access$stopEmoticon(j0);
            return false;
        }
        d d0 = j.access$getBinding$p(j0);
        EmoticonViewParam emoticonViewParam0 = (EmoticonViewParam)j.access$getEmoticonPlayList$p(j0).get(j.access$getCurrentPlayIdx$p(j0));
        ItemSubType itemSubType0 = null;
        d0.emoticonView.loadEmoticon(emoticonViewParam0, null);
        EmoticonInfo emoticonInfo0 = j.access$getEmoticonInfoItem$p(j0);
        if(emoticonInfo0 != null) {
            itemSubType0 = emoticonInfo0.getItemSubType();
        }
        if(itemSubType0 == ItemSubType.STICKER) {
            j.access$removeAndPlayMessage(j0);
        }
        return false;
    }
}

