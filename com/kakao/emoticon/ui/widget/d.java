package com.kakao.emoticon.ui.widget;

import android.os.Bundle;
import androidx.fragment.app.v;
import com.kakao.emoticon.model.EmoticonViewParam;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final v getInstance(EmoticonViewParam emoticonViewParam0) {
        if(emoticonViewParam0 != null) {
            v v0 = new j();
            Bundle bundle0 = new Bundle();
            bundle0.putParcelable("emoticon_item", emoticonViewParam0);
            v0.setArguments(bundle0);
            return v0;
        }
        return null;
    }
}

