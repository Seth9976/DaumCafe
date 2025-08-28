package net.daum.android.cafe.activity.init;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.model.Event;
import net.daum.android.cafe.util.D0;

@d(c = "net.daum.android.cafe.activity.init.InitActivity$initViewModel$1", f = "InitActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/model/Event;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class InitActivity.initViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public InitActivity.initViewModel.1(InitActivity initActivity0, kotlin.coroutines.d d0) {
        InitActivity.this = initActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new InitActivity.initViewModel.1(InitActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Event)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Event event0, kotlin.coroutines.d d0) {
        return ((InitActivity.initViewModel.1)this.create(event0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Event event0 = (Event)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(event0 == null || !InitActivity.access$isEventOpenAllowed(InitActivity.this, event0)) {
            InitActivity.access$requestPermissionOrStart(InitActivity.this);
        }
        else {
            boolean z = D0.newInstance(InitActivity.this, event0).handle(RequestCode.EVENT_VIEW);
            InitActivity initActivity0 = InitActivity.this;
            if(!z) {
                InitActivity.access$requestPermissionOrStart(initActivity0);
                return L.INSTANCE;
            }
        }
        return L.INSTANCE;
    }
}

