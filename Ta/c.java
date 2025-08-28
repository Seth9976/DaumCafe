package ta;

import Ib.p3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FeedItemType;
import net.daum.android.cafe.extension.ViewKt;

public final class c {
    public c(s s0) {
        super();
    }

    public final e create(View view0, FeedItemType feedItemType0) {
        String s;
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(feedItemType0, "type");
        p3 p30 = p3.inflate(LayoutInflater.from(view0.getContext()));
        A.checkNotNullExpressionValue(p30, "inflate(...)");
        TextView textView0 = p30.unsubscribeText;
        Context context0 = p30.getRoot().getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        boolean z = true;
        switch(b.$EnumSwitchMapping$0[feedItemType0.ordinal()]) {
            case 1: {
                s = context0.getString(Z0.more_popup_window_unsubscribe_hotple);
                A.checkNotNullExpressionValue(s, "getString(...)");
                break;
            }
            case 2: {
                s = context0.getString(Z0.more_popup_window_unsubscribe_board);
                A.checkNotNullExpressionValue(s, "getString(...)");
                break;
            }
            case 3: {
                s = context0.getString(Z0.more_popup_window_unsubscribe_friend);
                A.checkNotNullExpressionValue(s, "getString(...)");
                break;
            }
            default: {
                s = "";
            }
        }
        textView0.setText(s);
        RelativeLayout relativeLayout0 = p30.unsubscribeButton;
        if(feedItemType0 != FeedItemType.HOTPLE && feedItemType0 != FeedItemType.BOARD && feedItemType0 != FeedItemType.FRIEND) {
            z = false;
        }
        ViewKt.setVisibleOrGone(relativeLayout0, z);
        return new e(p30, view0, null);
    }
}

