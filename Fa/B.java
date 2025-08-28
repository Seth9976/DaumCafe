package fa;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.join.JoinActivity;

public final class b {
    public b(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = new Intent(context0, JoinActivity.class);
        intent0.putExtra("GRPCODE", s);
        return intent0;
    }
}

