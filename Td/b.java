package td;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;

public final class b extends i {
    public static final int $stable = 8;
    public final long b;
    public final String c;
    public final String d;

    public b(Uri uri0, long v, String s, String s1) {
        A.checkNotNullParameter(uri0, "uri");
        A.checkNotNullParameter(s, "postId");
        super(uri0, null);
        this.b = v;
        this.c = s;
        this.d = s1;
    }

    public final String getCommentId() {
        return this.d;
    }

    public final String getPostId() {
        return this.c;
    }

    public final long getTableId() {
        return this.b;
    }

    @Override  // td.i
    public void launch(Context context0) {
        A.checkNotNullParameter(context0, "context");
        context0.startActivity(OtableActivity.Companion.newIntentForComments(context0, this.b, this.c, this.d));
    }
}

