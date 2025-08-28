package td;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.popular.table.PopularTableActivity;

public final class e extends i {
    public static final int $stable = 8;

    public e(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        super(uri0, null);
    }

    @Override  // td.i
    public void launch(Context context0) {
        A.checkNotNullParameter(context0, "context");
        context0.startActivity(PopularTableActivity.Companion.newIntent(context0));
    }
}

