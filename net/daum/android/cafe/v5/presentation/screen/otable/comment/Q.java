package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Fd.d;
import android.content.Context;
import androidx.activity.ComponentActivity;
import com.kakao.emoticon.model.EmoticonViewParam;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.k;
import net.daum.android.cafe.login.LoginFacade;

public final class q implements j {
    public final OtableCommentWriterView b;

    public q(OtableCommentWriterView otableCommentWriterView0) {
        super();
        this.b = otableCommentWriterView0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.j
    public void onEmoticonClick(EmoticonViewParam emoticonViewParam0) {
        OtableCommentWriterView otableCommentWriterView0 = this.b;
        d d0 = otableCommentWriterView0.d;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("attachLayout");
            d0 = null;
        }
        d0.setEmoticonViewParam(emoticonViewParam0);
        otableCommentWriterView0.h();
        otableCommentWriterView0.g();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.j
    public void onEmoticonDoubleClick(EmoticonViewParam emoticonViewParam0) {
        j.super.onEmoticonDoubleClick(emoticonViewParam0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.j
    public void onEmoticonTabHidden() {
        this.b.getBinding().commentWriterImageEmoticon.setImageResource(S0.ico_56_emoticon_off);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.j
    public void onEmoticonTabShown() {
        this.b.getBinding().commentWriterImageEmoticon.setImageResource(S0.ico_56_emoticon_on);
        m m0 = new m(this.b, 1);
        this.b.post(m0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.j
    public void onLoginClick() {
        Context context0 = this.b.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        ComponentActivity componentActivity0 = k.scanForActivity(context0);
        if(componentActivity0 != null) {
            LoginFacade.startLoginActivity$default(LoginFacade.INSTANCE, componentActivity0, null, null, 6, null);
        }
    }
}

