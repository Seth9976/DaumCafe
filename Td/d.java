package td;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreActivity;

public final class d extends i {
    public static final int $stable = 8;
    public final Integer b;

    public d(Uri uri0, Integer integer0) {
        A.checkNotNullParameter(uri0, "uri");
        super(uri0, null);
        this.b = integer0;
    }

    public final Integer getCategoryId() {
        return this.b;
    }

    @Override  // td.i
    public void launch(Context context0) {
        A.checkNotNullParameter(context0, "context");
        context0.startActivity(OcafeTableExploreActivity.Companion.newIntent(context0, this.b));
    }
}

