package yc;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.comment.b;
import net.daum.android.cafe.util.i0;

public final class g extends f {
    public static final int $stable = 8;

    public g(Uri uri0) {
        super(uri0);
    }

    @Override  // yc.f
    public void startActivityByScheme(Context context0) {
        A.checkNotNullParameter(context0, "context");
        if(context0 instanceof Activity) {
            String s = this.a.getQueryParameter("grpcode");
            A.checkNotNull(s);
            String s1 = this.a.getQueryParameter("fldid");
            A.checkNotNull(s1);
            String s2 = this.a.getQueryParameter("dataid");
            A.checkNotNull(s2);
            int v = i0.parseInt(this.a.getQueryParameter("cmtdataid"));
            ((Activity)context0).startActivityForResult(b.newIntent$default(CommentsActivity.Companion, context0, s, s1, s2, null, null, v, 0x20, null), RequestCode.COMMENT_ACTIVITY.getCode());
        }
    }
}

