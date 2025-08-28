package net.daum.android.cafe.activity.comment;

import U7.l;
import android.content.Context;
import android.content.Intent;
import androidx.activity.result.f;
import androidx.fragment.app.J;
import j.p;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, String s, String s1, String s2) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        return b.newIntent$default(this, context0, s, s1, s2, null, null, 0, 0x70, null);
    }

    public final Intent newIntent(Context context0, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        return b.newIntent$default(this, context0, s, s1, s2, s3, null, 0, 0x60, null);
    }

    public final Intent newIntent(Context context0, String s, String s1, String s2, String s3, LastReadCommentId lastReadCommentId0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        return b.newIntent$default(this, context0, s, s1, s2, s3, lastReadCommentId0, 0, 0x40, null);
    }

    public final Intent newIntent(Context context0, String s, String s1, String s2, String s3, LastReadCommentId lastReadCommentId0, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        Intent intent0 = new Intent(context0, CommentsActivity.class);
        intent0.putExtra("GRPCODE", s);
        intent0.putExtra("FLDID", s1);
        intent0.putExtra("DATAID", s2);
        intent0.putExtra("TRAGET_COMMENT_ID", v);
        intent0.putExtra("LAST_READ_COMMENT_ID", lastReadCommentId0);
        intent0.putExtra("MODE", s3);
        return intent0;
    }

    public static Intent newIntent$default(b b0, Context context0, String s, String s1, String s2, String s3, LastReadCommentId lastReadCommentId0, int v, int v1, Object object0) {
        String s4 = (v1 & 16) == 0 ? s3 : null;
        LastReadCommentId lastReadCommentId1 = (v1 & 0x20) == 0 ? lastReadCommentId0 : null;
        return (v1 & 0x40) == 0 ? b0.newIntent(context0, s, s1, s2, s4, lastReadCommentId1, v) : b0.newIntent(context0, s, s1, s2, s4, lastReadCommentId1, 0);
    }

    public final f newResultLauncher(J j0, l l0) {
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(l0, "onSuccess");
        f f0 = j0.registerForActivityResult(new p(), new a(l0, 0));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        return f0;
    }
}

