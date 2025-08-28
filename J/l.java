package j;

import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l {
    public l(s s0) {
        super();
    }

    public final Intent createIntent$activity_release(String[] arr_s) {
        A.checkNotNullParameter(arr_s, "input");
        Intent intent0 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", arr_s);
        A.checkNotNullExpressionValue(intent0, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return intent0;
    }
}

