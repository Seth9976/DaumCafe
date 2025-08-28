package net.daum.android.cafe.activity.homemain;

import O7.d;
import U7.p;
import androidx.activity.ComponentActivity;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.domain.feature.g;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@d(c = "net.daum.android.cafe.activity.homemain.NotificationIntentHandler$openAppScheme$1$1", f = "NotificationIntentHandler.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NotificationIntentHandler.openAppScheme.1.1 extends SuspendLambda implements p {
    final ComponentActivity $activity;
    int label;

    public NotificationIntentHandler.openAppScheme.1.1(ComponentActivity componentActivity0, kotlin.coroutines.d d0) {
        this.$activity = componentActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new NotificationIntentHandler.openAppScheme.1.1(this.$activity, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((NotificationIntentHandler.openAppScheme.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                g g0 = g.Companion.resolve(this.$activity);
                this.label = 1;
                return g0.setBadgeOn(MainTab.OCAFE, false, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

