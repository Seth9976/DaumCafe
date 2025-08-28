package td;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotActivity;

public final class g extends i {
    public static final int $stable = 8;
    public final String b;
    public final String c;

    public g(Uri uri0, String s, String s1) {
        A.checkNotNullParameter(uri0, "uri");
        A.checkNotNullParameter(s, "shot");
        super(uri0, null);
        this.b = s;
        this.c = s1;
    }

    public final String getShot() {
        return this.b;
    }

    public final String getSort() {
        return this.c;
    }

    @Override  // td.i
    public void launch(Context context0) {
        A.checkNotNullParameter(context0, "context");
        context0.startActivity(OcafeSearchShotActivity.Companion.newIntent(context0, this.b, this.c));
    }
}

