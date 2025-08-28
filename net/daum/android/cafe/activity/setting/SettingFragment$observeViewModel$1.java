package net.daum.android.cafe.activity.setting;

import O7.d;
import U7.p;
import Yb.f;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.setting.SettingFragment$observeViewModel$1", f = "SettingFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/feature/login/domain/model/CafeLoginState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SettingFragment.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public SettingFragment.observeViewModel.1(SettingFragment settingFragment0, kotlin.coroutines.d d0) {
        SettingFragment.this = settingFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SettingFragment.observeViewModel.1(SettingFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(f f0, kotlin.coroutines.d d0) {
        return ((SettingFragment.observeViewModel.1)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((f)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        f f0 = (f)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        SettingFragment.access$setLoginUserIdtoUserIdText(SettingFragment.this, f0);
        SettingFragment.access$setVisibilitySettingItems(SettingFragment.this, f0.isLogin());
        return L.INSTANCE;
    }
}

