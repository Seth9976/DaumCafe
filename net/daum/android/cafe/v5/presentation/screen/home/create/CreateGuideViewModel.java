package net.daum.android.cafe.v5.presentation.screen.home.create;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.domain.feature.CheckCreateTableFeature;
import net.daum.android.cafe.v5.domain.feature.c;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000F\u001A\u00020\u0010R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000B\u001A\u00020\f¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/home/create/CreateGuideViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "checkCreateTableFeature", "Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature;", "ocafeUserStatusRepository", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusRepository;", "<init>", "(Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature;Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusRepository;)V", "checkCreateTableFeatureFlow", "Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature$FlowConnector;", "getCheckCreateTableFeatureFlow", "()Lnet/daum/android/cafe/v5/domain/feature/CheckCreateTableFeature$FlowConnector;", "checkCreateTableAndRequestUserStatus", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CreateGuideViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final CheckCreateTableFeature r;
    public final T s;
    public final c t;

    public CreateGuideViewModel(CheckCreateTableFeature checkCreateTableFeature0, T t0) {
        A.checkNotNullParameter(checkCreateTableFeature0, "checkCreateTableFeature");
        A.checkNotNullParameter(t0, "ocafeUserStatusRepository");
        super(null, 1, null);
        this.r = checkCreateTableFeature0;
        this.s = t0;
        this.t = (c)checkCreateTableFeature0.connectFlow(this);
    }

    public final void checkCreateTableAndRequestUserStatus() {
        m m0 = new m(this);
        T.checkPublicProfile$default(this.s, null, m0, 1, null);

        @d(c = "net.daum.android.cafe.v5.presentation.screen.home.create.CreateGuideViewModel$checkCreateTableAndRequestUserStatus$1$1", f = "CreateGuideViewModel.kt", i = {}, l = {19}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.home.create.CreateGuideViewModel.checkCreateTableAndRequestUserStatus.1.1 extends SuspendLambda implements p {
            int label;

            public net.daum.android.cafe.v5.presentation.screen.home.create.CreateGuideViewModel.checkCreateTableAndRequestUserStatus.1.1(CreateGuideViewModel createGuideViewModel0, kotlin.coroutines.d d0) {
                CreateGuideViewModel.this = createGuideViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.home.create.CreateGuideViewModel.checkCreateTableAndRequestUserStatus.1.1(CreateGuideViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.create.CreateGuideViewModel.checkCreateTableAndRequestUserStatus.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return CreateGuideViewModel.this.r.checkLimitPolicy(this) == object1 ? object1 : L.INSTANCE;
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

    }

    public final c getCheckCreateTableFeatureFlow() {
        return this.t;
    }
}

