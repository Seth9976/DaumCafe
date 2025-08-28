package net.daum.android.cafe.v5.presentation.screen.otable.write.opengraph;

import O7.a;
import Ob.c;
import Ob.e;
import Ob.f;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.model.LinkInfo;
import net.daum.android.cafe.model.LinkInfoKt;
import net.daum.android.cafe.v5.domain.model.AttachLinkInfoModel;
import net.daum.android.cafe.v5.domain.usecase.i;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\t\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\f2\u001C\u0010\r\u001A\u0018\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\n0\u000Ej\b\u0012\u0004\u0012\u00020\u000F`\u0010R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/opengraph/OtableOpenGraphLoadViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "loadOpenGraphUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/LoadOpenGraphUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/LoadOpenGraphUseCase;)V", "loadOpenGraph", "", "sourceUrl", "", "callback", "Lkotlin/Function1;", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorOpenGraphLoadResult;", "Lnet/daum/android/cafe/extension/CafeConsumer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableOpenGraphLoadViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final i r;

    public OtableOpenGraphLoadViewModel(i i0) {
        A.checkNotNullParameter(i0, "loadOpenGraphUseCase");
        super(null, 1, null);
        this.r = i0;
    }

    public final void loadOpenGraph(String s, l l0) {
        A.checkNotNullParameter(s, "sourceUrl");
        A.checkNotNullParameter(l0, "callback");
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.r.invoke(s), new p(l0, null) {
            final l $callback;
            final String $sourceUrl;
            Object L$0;
            int label;

            {
                this.$sourceUrl = s;
                this.$callback = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.write.opengraph.OtableOpenGraphLoadViewModel.loadOpenGraph.1(this.$sourceUrl, this.$callback, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((AttachLinkInfoModel)object0), ((d)object1));
            }

            public final Object invoke(AttachLinkInfoModel attachLinkInfoModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.write.opengraph.OtableOpenGraphLoadViewModel.loadOpenGraph.1)this.create(attachLinkInfoModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                AttachLinkInfoModel attachLinkInfoModel0 = (AttachLinkInfoModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                LinkInfo linkInfo0 = LinkInfo.Companion.from(attachLinkInfoModel0);
                e e0 = LinkInfoKt.isOpenGraphType(linkInfo0) ? new e(this.$sourceUrl, linkInfo0) : new f(linkInfo0);
                this.$callback.invoke(e0);
                return L.INSTANCE;
            }
        }), new p(null) {
            final l $callback;
            int label;

            {
                this.$callback = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.write.opengraph.OtableOpenGraphLoadViewModel.loadOpenGraph.2(this.$callback, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.write.opengraph.OtableOpenGraphLoadViewModel.loadOpenGraph.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                this.$callback.invoke(c.INSTANCE);
                return a.boxBoolean(true);
            }
        }), null, 1, null);
    }
}

