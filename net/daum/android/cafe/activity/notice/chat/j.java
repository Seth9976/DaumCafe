package net.daum.android.cafe.activity.notice.chat;

import Ba.a;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import java.util.ArrayList;
import kotlin.jvm.internal.A;

public final class j implements DialogInterface.OnClickListener {
    public final NoticeChatSubTabFragment b;

    public j(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        super();
        this.b = noticeChatSubTabFragment0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        NoticeChatSubTabFragment noticeChatSubTabFragment0 = this.b;
        a a0 = noticeChatSubTabFragment0.w;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        ArrayList arrayList0 = a0.getSelectedList();
        noticeChatSubTabFragment0.n().deleteChatInfo(arrayList0);
    }
}

