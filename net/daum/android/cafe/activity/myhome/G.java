package net.daum.android.cafe.activity.myhome;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.bookmark.Bookmark;

public final class g {
    public static final int $stable = 8;
    public final Intent a;

    public g(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = new Intent(context0, EditMyTagActivity.class);
    }

    public final g bookmark(Bookmark bookmark0) {
        this.a.putExtra("TAG_BOOKMARK", bookmark0);
        return this;
    }

    public final g flags(int v) {
        this.a.setFlags(v);
        return this;
    }

    public final Intent get() {
        return this.a;
    }

    public final void resultLaunch(f f0) {
        A.checkNotNullParameter(f0, "resultLauncher");
        f0.launch(this.a);
    }

    public final g tags(List list0) {
        A.checkNotNullParameter(list0, "tags");
        this.a.putParcelableArrayListExtra("ADDED_TAGS", ((ArrayList)list0));
        return this;
    }
}

