package net.daum.android.cafe.v5.presentation.screen.ocafe;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.presentation.screen.view.s;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel$fetchProfile$1", f = "OcafeViewModel.kt", i = {}, l = {0x71}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeViewModel.fetchProfile.1 extends SuspendLambda implements p {
    int label;

    public OcafeViewModel.fetchProfile.1(OcafeViewModel ocafeViewModel0, kotlin.coroutines.d d0) {
        OcafeViewModel.this = ocafeViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeViewModel.fetchProfile.1(OcafeViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OcafeViewModel.fetchProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                e0 e00 = OcafeViewModel.access$getOcafeUserStatusController$p(OcafeViewModel.this).getRepresentProfileFlow();
                net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchProfile.1.1 ocafeViewModel$fetchProfile$1$10 = new p(null) {
                    Object L$0;
                    int label;

                    {
                        OcafeViewModel.this = ocafeViewModel0;
                        super(2, d0);
                    }

                    public static t a(net.daum.android.cafe.v5.presentation.screen.view.t t0, t t1) {
                        return net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchProfile.1.1.invokeSuspend$lambda$0(t0, t1);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchProfile.1.1(OcafeViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((net.daum.android.cafe.v5.presentation.screen.view.t)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(net.daum.android.cafe.v5.presentation.screen.view.t t0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.fetchProfile.1.1)this.create(t0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        net.daum.android.cafe.v5.presentation.screen.view.t t0 = (net.daum.android.cafe.v5.presentation.screen.view.t)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        if(t0 instanceof s) {
                            o o0 = new o(((s)t0).getProfile().getProfileId());
                            OcafeViewModel.this.setEvent(o0);
                        }
                        G g0 = new G(t0, 0);
                        OcafeViewModel.this.setState(g0);
                        return L.INSTANCE;
                    }

                    private static final t invokeSuspend$lambda$0(net.daum.android.cafe.v5.presentation.screen.view.t t0, t t1) {
                        return t.copy$default(t1, null, null, false, null, null, false, t0, false, null, 0, null, 0x7BF, null);
                    }
                };
                this.label = 1;
                return j.collectLatest(e00, ocafeViewModel$fetchProfile$1$10, this) == object1 ? object1 : L.INSTANCE;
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

