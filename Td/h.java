package td;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;

public final class h extends i {
    public static final int $stable = 8;
    public final long b;

    public h(Uri uri0, long v) {
        A.checkNotNullParameter(uri0, "uri");
        super(uri0, null);
        this.b = v;
    }

    public final long getTableId() {
        return this.b;
    }

    @Override  // td.i
    public void launch(Context context0) {
        A.checkNotNullParameter(context0, "context");
        context0.startActivity(OtableActivity.Companion.newIntentForHome(context0, this.b));
    }
}

