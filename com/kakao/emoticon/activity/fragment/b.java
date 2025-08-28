package com.kakao.emoticon.activity.fragment;

import D6.d;
import com.kakao.emoticon.activity.EmoticonSettingActivity;
import com.kakao.emoticon.net.response.Emoticon;
import kotlin.jvm.internal.A;

public final class b implements d {
    public final EmoticonDownloadFragment a;

    public b(EmoticonDownloadFragment emoticonDownloadFragment0) {
        super();
        this.a = emoticonDownloadFragment0;
    }

    @Override  // D6.d
    public final void onAddItem(Emoticon emoticon0) {
        A.checkNotNullParameter(emoticon0, "emoticon");
        EmoticonSettingActivity emoticonSettingActivity0 = (EmoticonSettingActivity)this.a.getActivity();
        if(emoticonSettingActivity0 != null) {
            EmoticonEditFragment emoticonEditFragment0 = emoticonSettingActivity0.getEmoticonEditFragment();
            if(emoticonEditFragment0 != null) {
                emoticonEditFragment0.addDownloadedItem(emoticon0);
            }
        }
    }
}

