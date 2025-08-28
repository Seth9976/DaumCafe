package net.daum.android.cafe.v5.presentation.screen.ocafe;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;

public final class b implements c {
    public final int b;
    public final Object c;

    public b(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        Long long0 = null;
        Object object1 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((ActivityResult)object0), "it");
            u u0 = ((y)object1).c;
            boolean z = true;
            if(u0 == null) {
                T.requestPublicProfile$default(((y)object1).b, null, 1, null);
                return;
            }
            if(((ActivityResult)object0).getResultCode() != -1) {
                z = false;
            }
            u0.onCreatedPublicProfile(z);
            return;
        }
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        if(((ActivityResult)object0).getResultCode() == -1) {
            Intent intent0 = ((ActivityResult)object0).getData();
            if(intent0 != null) {
                long v = intent0.getLongExtra("TABLE_ID", 0L);
                Long long1 = v;
                if(v > 0L) {
                    long0 = long1;
                }
                if(long0 != null) {
                    Context context0 = ((OcafeMainFragment)object1).requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    ((OcafeMainFragment)object1).startActivity(OtableActivity.Companion.newIntentForHome(context0, long0.longValue()));
                }
            }
        }
    }
}

