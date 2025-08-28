package net.daum.android.cafe.v5.presentation.screen.ocafe;

import O7.d;
import U7.p;
import android.content.DialogInterface;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.data.repository.I;
import xd.m;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeUserStatusEventCollector$connectUserStatusEvent$5", f = "OcafeUserStatusEventCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/data/repository/OcafeProfileAlertMessageParam;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeUserStatusEventCollector.connectUserStatusEvent.5 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeUserStatusEventCollector.connectUserStatusEvent.5(y y0, kotlin.coroutines.d d0) {
        y.this = y0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeUserStatusEventCollector.connectUserStatusEvent.5(y.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((I)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(I i0, kotlin.coroutines.d d0) {
        return ((OcafeUserStatusEventCollector.connectUserStatusEvent.5)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        I i0 = (I)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        new m(y.access$getActivity$p(y.this), 0, 2, null).setTitle(y.access$getActivity$p(y.this).getString(i0.getResMsgId())).setCancelable(false).setPositiveButton(y.access$getActivity$p(y.this).getString(i0.getResOkText()), new x(i0, 0)).setNegativeButton(y.access$getActivity$p(y.this).getString(i0.getResCancelText()), new x(i0, 1)).show();
        return L.INSTANCE;
    }

    private static final void invokeSuspend$lambda$0(I i0, DialogInterface dialogInterface0, int v) {
        i0.getOnOk().invoke();
        dialogInterface0.dismiss();
    }

    private static final void invokeSuspend$lambda$1(I i0, DialogInterface dialogInterface0, int v) {
        i0.getOnCancel().invoke();
        dialogInterface0.dismiss();
    }
}

