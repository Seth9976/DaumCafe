package net.daum.android.cafe.v5.domain.usecase.user;

import Dc.h;
import O7.a;
import Z7.B;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.UserSideMenuModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.UserStatus;

public final class GetUserSideMenuUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;
    public final OcafeUserStatusController b;

    public GetUserSideMenuUseCase(h h0, OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(h0, "repository");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        super();
        this.a = h0;
        this.b = ocafeUserStatusController0;
    }

    public final String a() {
        OcafeProfile ocafeProfile0 = ((UserStatus)((i)this.b.getUserStatusFlow()).getValue()).getPublicProfile();
        return ocafeProfile0 == null ? null : ocafeProfile0.getProfileId();
    }

    public final void decreaseFavoriteCount() {
        String s = this.a();
        if(s != null) {
            int v = ((Number)p.access$getFavoriteTableCountMapByProfileId$p().getOrDefault(s, 0)).intValue();
            if(v > 0) {
                p.access$getFavoriteTableCountMapByProfileId$p().put(s, B.coerceAtLeast(v - 1, 0));
            }
        }
    }

    public final h getRepository() {
        return this.a;
    }

    public final void increaseFavoriteCount() {
        String s = this.a();
        if(s != null) {
            p.access$getFavoriteTableCountMapByProfileId$p().put(s, B.coerceAtMost(((Number)p.access$getFavoriteTableCountMapByProfileId$p().getOrDefault(s, 0)).intValue() + 1, p.access$getFavoriteTableMaxCnt$p().get()));
        }
    }

    public final kotlinx.coroutines.flow.h invoke(String s) {
        A.checkNotNullParameter(s, "profileId");
        return BaseUseCase.toAsyncState$default(this, j.onEach(((OcafeRepositoryImpl)this.a).getUserSideMenu(s), new U7.p(null) {
            Object L$0;
            int label;

            {
                GetUserSideMenuUseCase.this = getUserSideMenuUseCase0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.user.GetUserSideMenuUseCase.invoke.1(GetUserSideMenuUseCase.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((UserSideMenuModel)object0), ((d)object1));
            }

            public final Object invoke(UserSideMenuModel userSideMenuModel0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.user.GetUserSideMenuUseCase.invoke.1)this.create(userSideMenuModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                UserSideMenuModel userSideMenuModel0 = (UserSideMenuModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                p.access$getFavoriteTableMaxCnt$p().set(userSideMenuModel0.getFavoriteTableMaxCnt());
                String s = GetUserSideMenuUseCase.this.a();
                if(s != null) {
                    p.access$getFavoriteTableCountMapByProfileId$p().put(s, a.boxInt(userSideMenuModel0.getFavoriteTables().size()));
                }
                return L.INSTANCE;
            }
        }), false, 1, null);
    }

    public final boolean isLimitFavoriteTable() {
        String s = this.a();
        return s != null && ((Number)p.access$getFavoriteTableCountMapByProfileId$p().getOrDefault(s, 0)).intValue() >= p.access$getFavoriteTableMaxCnt$p().get();
    }

    public final void setMaxFavoriteCount() {
        String s = this.a();
        if(s != null) {
            p.access$getFavoriteTableCountMapByProfileId$p().put(s, p.access$getFavoriteTableMaxCnt$p().get());
        }
    }
}

