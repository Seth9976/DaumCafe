package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import S6.b;
import S6.d;
import S6.f;
import com.kakao.emoticon.model.EmoticonViewParam;

public interface j extends b, d, f {
    static void access$onEmoticonDoubleClick$jd(j j0, EmoticonViewParam emoticonViewParam0) {
        j0.super.onEmoticonDoubleClick(emoticonViewParam0);
    }

    @Override  // S6.b
    void onEmoticonClick(EmoticonViewParam arg1);

    @Override  // S6.b
    default void onEmoticonDoubleClick(EmoticonViewParam emoticonViewParam0) {
    }

    @Override  // S6.f
    void onEmoticonTabHidden();

    @Override  // S6.f
    void onEmoticonTabShown();

    @Override  // S6.d
    void onLoginClick();
}

