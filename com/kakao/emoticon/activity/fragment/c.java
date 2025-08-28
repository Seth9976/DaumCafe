package com.kakao.emoticon.activity.fragment;

import B6.h;
import android.widget.Toast;
import com.kakao.emoticon.controller.EmoticonManager;
import com.kakao.emoticon.controller.b;
import kotlin.jvm.internal.A;

public final class c implements b {
    public final com.kakao.emoticon.activity.fragment.EmoticonDownloadFragment.onRefresh.1 a;

    public c(com.kakao.emoticon.activity.fragment.EmoticonDownloadFragment.onRefresh.1 emoticonDownloadFragment$onRefresh$10) {
        super();
        this.a = emoticonDownloadFragment$onRefresh$10;
    }

    @Override  // com.kakao.emoticon.controller.b
    public void onFailure(com.kakao.emoticon.net.b b0) {
        A.checkNotNullParameter(b0, "errorResult");
        EmoticonDownloadFragment.access$stopRefreshing(EmoticonDownloadFragment.this);
        Toast.makeText(EmoticonDownloadFragment.this.getContext(), h.label_load_failed_msg, 0).show();
        EmoticonDownloadFragment.access$reloadEmoticonList(EmoticonDownloadFragment.this);
    }

    @Override  // com.kakao.emoticon.controller.b
    public void onSuccess() {
        EmoticonManager.INSTANCE.setNeedRefreshKeyboard(true);
        com.kakao.emoticon.activity.fragment.EmoticonDownloadFragment.onRefresh.1 emoticonDownloadFragment$onRefresh$10 = this.a;
        if(EmoticonDownloadFragment.this.e) {
            return;
        }
        EmoticonDownloadFragment.access$stopRefreshing(EmoticonDownloadFragment.this);
        EmoticonDownloadFragment.access$reloadEmoticonList(EmoticonDownloadFragment.this);
    }
}

