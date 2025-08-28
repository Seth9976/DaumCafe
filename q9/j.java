package Q9;

import Fd.c;
import Ib.q1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j {
    public j(s s0) {
        super();
    }

    public final k create(ViewGroup viewGroup0, a a0, Integer integer0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(a0, "clickListener");
        q1 q10 = q1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(q10, "inflate(...)");
        q10.evAttachEmoticon.setChildOfRecyclerView(true);
        if(integer0 != null) {
            q10.tvContent.setTextSize(2, ((float)(((int)integer0))));
        }
        Context context0 = q10.getRoot().getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        net.daum.android.cafe.util.linkable.a a1 = net.daum.android.cafe.util.linkable.a.Companion.getInstance(context0);
        q10.tvContent.setMovementMethod(a1);
        A.checkNotNullExpressionValue(q10.ivAttachImage, "ivAttachImage");
        c c0 = new c(1);
        q10.ivAttachImage.setOnTouchListener(c0);
        A.checkNotNullExpressionValue(q10.ivAttachMovie, "ivAttachMovie");
        c c1 = new c(1);
        q10.ivAttachMovie.setOnTouchListener(c1);
        return new k(q10, a0, integer0);
    }

    public static k create$default(j j0, ViewGroup viewGroup0, a a0, Integer integer0, int v, Object object0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        return j0.create(viewGroup0, a0, integer0);
    }
}

