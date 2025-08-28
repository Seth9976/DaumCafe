package net.daum.android.cafe.v5.presentation.screen.otable;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.reflect.z;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import net.daum.android.cafe.v5.presentation.base.M;
import xd.m;

public final class OcafeFavoriteEventHandler implements M {
    public static final int $stable;
    public final CafeNewBaseAppCompatActivity b;
    public final OcafeFavoriteEventHandler.special..inlined.cafeViewModels.default.1 c;
    public static final z[] d;

    static {
        OcafeFavoriteEventHandler.d = new z[]{com.google.common.base.z.t(OcafeFavoriteEventHandler.class, "ocafeFavoriteViewModel", "getOcafeFavoriteViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", 0)};
        OcafeFavoriteEventHandler.$stable = 8;
    }

    public OcafeFavoriteEventHandler(CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0) {
        A.checkNotNullParameter(cafeNewBaseAppCompatActivity0, "activity");
        super();
        this.b = cafeNewBaseAppCompatActivity0;
        this.c = new OcafeFavoriteEventHandler.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, null, cafeNewBaseAppCompatActivity0, null);
        FlowKt.launchWithLifecycle$default(this.a().getShowSuggestNewPostNoticeDialogEvent(), cafeNewBaseAppCompatActivity0, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeFavoriteEventHandler.this = ocafeFavoriteEventHandler0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler.1(OcafeFavoriteEventHandler.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((TableFavoriteStateInfo)object0), ((d)object1));
            }

            public final Object invoke(TableFavoriteStateInfo tableFavoriteStateInfo0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler.1)this.create(tableFavoriteStateInfo0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                TableFavoriteStateInfo tableFavoriteStateInfo0 = (TableFavoriteStateInfo)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                OcafeFavoriteEventHandler.access$showSuggestNewPostNoticeDialog(OcafeFavoriteEventHandler.this, tableFavoriteStateInfo0.getTableId(), tableFavoriteStateInfo0.getFavoriteState());
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.a().getShowSuggestTurnOnNotificationEvent(), cafeNewBaseAppCompatActivity0, null, new p(null) {
            int label;

            {
                OcafeFavoriteEventHandler.this = ocafeFavoriteEventHandler0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler.2(OcafeFavoriteEventHandler.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((L)object0), ((d)object1));
            }

            public final Object invoke(L l0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler.2)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                OcafeFavoriteEventHandler.access$showSuggestTurnOnNotificationDialog(OcafeFavoriteEventHandler.this);
                return L.INSTANCE;
            }
        }, 2, null);
    }

    public final OcafeFavoriteViewModel a() {
        return (OcafeFavoriteViewModel)this.c.getValue(this, OcafeFavoriteEventHandler.d[0]);
    }

    public static final void access$showSuggestNewPostNoticeDialog(OcafeFavoriteEventHandler ocafeFavoriteEventHandler0, long v, FavoriteState favoriteState0) {
        new m(ocafeFavoriteEventHandler0.b, 0, 2, null).setTitle(Z0.FavoriteActionTemplateForOtable_suggest_not_follow_to_follow).setPositiveButton(Z0.AlertDialog_select_button_otable_notice_new_post_on, new e(ocafeFavoriteEventHandler0, v, favoriteState0, 0)).setNegativeButton(Z0.close, new e(ocafeFavoriteEventHandler0, v, favoriteState0, 1)).show();
    }

    public static final void access$showSuggestTurnOnNotificationDialog(OcafeFavoriteEventHandler ocafeFavoriteEventHandler0) {
        new m(ocafeFavoriteEventHandler0.b, 0, 2, null).setTitle(Z0.FavoriteActionTemplateForOtable_suggest_turn_on_notification_setting).setPositiveButton(Z0.AlertDialog_select_button_go_notification_setting_on, new net.daum.android.cafe.v5.presentation.screen.otable.d(ocafeFavoriteEventHandler0)).setNegativeButton(Z0.ok, new G(24)).show();
    }

    public final CafeNewBaseAppCompatActivity getActivity() {
        return this.b;
    }
}

