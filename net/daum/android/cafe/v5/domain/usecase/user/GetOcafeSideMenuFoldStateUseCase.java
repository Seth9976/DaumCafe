package net.daum.android.cafe.v5.domain.usecase.user;

import Dc.h;
import U7.r;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.OcafeSideMenuSection;
import net.daum.android.cafe.v5.domain.model.OcafeSideMenuSectionKt;

public final class GetOcafeSideMenuFoldStateUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public GetOcafeSideMenuFoldStateUseCase(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke() {
        String s = OcafeSideMenuSection.RecentlyVisited.getKey();
        kotlinx.coroutines.flow.h h0 = ((OcafeRepositoryImpl)this.a).getSideMenuFoldState(s);
        String s1 = OcafeSideMenuSection.Favorite.getKey();
        kotlinx.coroutines.flow.h h1 = ((OcafeRepositoryImpl)this.a).getSideMenuFoldState(s1);
        String s2 = OcafeSideMenuSection.CreatedTables.getKey();
        return BaseUseCase.toAsyncState$default(this, j.combine(h0, h1, ((OcafeRepositoryImpl)this.a).getSideMenuFoldState(s2), new r() {
            boolean Z$0;
            boolean Z$1;
            boolean Z$2;
            int label;

            {
                super(4, d0);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((Boolean)object0).booleanValue(), ((Boolean)object1).booleanValue(), ((Boolean)object2).booleanValue(), ((d)object3));
            }

            public final Object invoke(boolean z, boolean z1, boolean z2, d d0) {
                net.daum.android.cafe.v5.domain.usecase.user.GetOcafeSideMenuFoldStateUseCase.invoke.1 getOcafeSideMenuFoldStateUseCase$invoke$10 = new net.daum.android.cafe.v5.domain.usecase.user.GetOcafeSideMenuFoldStateUseCase.invoke.1(d0);
                getOcafeSideMenuFoldStateUseCase$invoke$10.Z$0 = z;
                getOcafeSideMenuFoldStateUseCase$invoke$10.Z$1 = z1;
                getOcafeSideMenuFoldStateUseCase$invoke$10.Z$2 = z2;
                return getOcafeSideMenuFoldStateUseCase$invoke$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                boolean z = this.Z$0;
                boolean z1 = this.Z$1;
                boolean z2 = this.Z$2;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return OcafeSideMenuSectionKt.createSideMenuFoldedInfo(z, z1, z2);
            }
        }), false, 1, null);
    }
}

