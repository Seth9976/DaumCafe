package td;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.p;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewType;

public final class f extends i {
    public static final int $stable = 8;
    public final long b;
    public final String c;
    public final OtablePostViewType d;

    public f(Uri uri0, long v, String s, OtablePostViewType otablePostViewType0) {
        A.checkNotNullParameter(uri0, "uri");
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(otablePostViewType0, "viewType");
        super(uri0, null);
        this.b = v;
        this.c = s;
        this.d = otablePostViewType0;
    }

    public final String getPostId() {
        return this.c;
    }

    public final long getTableId() {
        return this.b;
    }

    public final OtablePostViewType getViewType() {
        return this.d;
    }

    @Override  // td.i
    public void launch(Context context0) {
        A.checkNotNullParameter(context0, "context");
        context0.startActivity(p.newIntentForPost$default(OtableActivity.Companion, context0, this.b, this.c, this.d, null, 16, null));
    }
}

