package com.kakao.emoticon.activity.fragment;

import D6.g;
import O7.d;
import U7.p;
import androidx.fragment.app.O;
import com.kakao.emoticon.activity.EmoticonSettingActivity;
import com.kakao.emoticon.controller.EmoticonManager;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "com.kakao.emoticon.activity.fragment.EmoticonDownloadFragment$reloadEmoticonList$1", f = "EmoticonDownloadFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonDownloadFragment.reloadEmoticonList.1 extends SuspendLambda implements p {
    int label;
    private V p$;

    public EmoticonDownloadFragment.reloadEmoticonList.1(EmoticonDownloadFragment emoticonDownloadFragment0, kotlin.coroutines.d d0) {
        EmoticonDownloadFragment.this = emoticonDownloadFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonDownloadFragment.reloadEmoticonList.1(EmoticonDownloadFragment.this, d0);
        d1.p$ = (V)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonDownloadFragment.reloadEmoticonList.1)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        g g0 = EmoticonDownloadFragment.access$getMAdapter$p(EmoticonDownloadFragment.this);
        if(g0 != null) {
            g0.setEmoticonList(EmoticonDownloadFragment.access$getEmoticonList$p(EmoticonDownloadFragment.this), EmoticonManager.INSTANCE.getSettingBannerImageUrl());
        }
        O o0 = EmoticonDownloadFragment.this.getActivity();
        if(o0 != null && !o0.isFinishing()) {
            EmoticonSettingActivity emoticonSettingActivity0 = (EmoticonSettingActivity)EmoticonDownloadFragment.this.getActivity();
            if((emoticonSettingActivity0 == null ? null : emoticonSettingActivity0.getEmoticonEditFragment()) != null) {
                EmoticonSettingActivity emoticonSettingActivity1 = (EmoticonSettingActivity)EmoticonDownloadFragment.this.getActivity();
                if(emoticonSettingActivity1 != null) {
                    EmoticonEditFragment emoticonEditFragment0 = emoticonSettingActivity1.getEmoticonEditFragment();
                    if(emoticonEditFragment0 != null) {
                        emoticonEditFragment0.reloadEditList();
                    }
                }
            }
        }
        return L.INSTANCE;
    }
}

