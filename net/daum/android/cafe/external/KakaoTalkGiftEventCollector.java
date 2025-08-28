package net.daum.android.cafe.external;

import Ca.c;
import U7.a;
import U7.p;
import android.content.Context;
import androidx.lifecycle.y;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.base.r;
import xd.m;

public final class KakaoTalkGiftEventCollector {
    public static final int $stable;
    public static final e Companion;

    static {
        KakaoTalkGiftEventCollector.Companion = new e(null);
    }

    public KakaoTalkGiftEventCollector() {
        super();
    }

    public static void a(Context context0, int v, Integer integer0, int v1, a a0) {
        m m0 = new m(context0, 0, 2, null).setTitle(v);
        if(integer0 != null) {
            m0.setMessage(((int)integer0));
        }
        m0.setPositiveButton(v1, new Rc.a(a0, 4)).setNegativeButton(Z0.cancel, new G(17)).show();
    }

    public static final void access$showCommonErrorAlert(KakaoTalkGiftEventCollector kakaoTalkGiftEventCollector0, Context context0) {
        kakaoTalkGiftEventCollector0.getClass();
        KakaoTalkGiftEventCollector.a(context0, Z0.ErrorLayout_description_common_exception_dao, null, Z0.ok, new c(28));
    }

    public static final void access$showGiftHelpAlert(KakaoTalkGiftEventCollector kakaoTalkGiftEventCollector0, Context context0) {
        kakaoTalkGiftEventCollector0.getClass();
        KakaoTalkGiftEventCollector.a(context0, Z0.talk_gift, Z0.ProfileViewUserInfo_alert_talk_gift_error, Z0.help, new d(context0, 0));
    }

    public static final void access$showGiftLaunchAlert(KakaoTalkGiftEventCollector kakaoTalkGiftEventCollector0, Context context0, o o0, String s, String s1) {
        kakaoTalkGiftEventCollector0.getClass();
        KakaoTalkGiftEventCollector.a(context0, Z0.talk_gift, Z0.ProfileViewUserInfo_alert_talk_gift_description, Z0.go_to_talk_gift, new net.daum.android.cafe.external.c(kakaoTalkGiftEventCollector0, context0, o0, s, s1));
    }

    public final void collect(Context context0, y y0, r r0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(r0, "uiEvent");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new p(context0, null) {
            final Context $context;
            Object L$0;
            int label;

            {
                KakaoTalkGiftEventCollector.this = kakaoTalkGiftEventCollector0;
                this.$context = context0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.external.KakaoTalkGiftEventCollector.collect.1(KakaoTalkGiftEventCollector.this, this.$context, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((k)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(k k0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.external.KakaoTalkGiftEventCollector.collect.1)this.create(k0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                k k0 = (k)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(k0 instanceof j) {
                    o o0 = ((j)k0).getGift();
                    String s = ((j)k0).getGrpCode();
                    String s1 = ((j)k0).getReceiverUserId();
                    KakaoTalkGiftEventCollector.access$showGiftLaunchAlert(KakaoTalkGiftEventCollector.this, this.$context, o0, s, s1);
                    return L.INSTANCE;
                }
                if(k0 instanceof h) {
                    KakaoTalkGiftEventCollector.access$showGiftHelpAlert(KakaoTalkGiftEventCollector.this, this.$context);
                    return L.INSTANCE;
                }
                if(!(k0 instanceof f)) {
                    throw new NoWhenBranchMatchedException();
                }
                KakaoTalkGiftEventCollector.access$showCommonErrorAlert(KakaoTalkGiftEventCollector.this, this.$context);
                return L.INSTANCE;
            }
        }, 2, null);
    }
}

