package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;

public final class n implements c {
    public final OcafeLatestPostFragment b;

    public n(OcafeLatestPostFragment ocafeLatestPostFragment0) {
        super();
        this.b = ocafeLatestPostFragment0;
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        if(((ActivityResult)object0).getResultCode() == -1) {
            Intent intent0 = ((ActivityResult)object0).getData();
            if(intent0 != null) {
                long v = intent0.getLongExtra("TABLE_ID", 0L);
                Long long0 = v > 0L ? v : null;
                if(long0 != null) {
                    Context context0 = this.b.requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    Intent intent1 = OtableActivity.Companion.newIntentForHome(context0, long0.longValue());
                    this.b.startActivity(intent1);
                }
            }
        }
    }
}

