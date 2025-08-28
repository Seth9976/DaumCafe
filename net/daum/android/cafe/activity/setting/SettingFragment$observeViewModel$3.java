package net.daum.android.cafe.activity.setting;

import O7.d;
import U7.p;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.O;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.AndroidVersionInfo;
import xd.m;

@d(c = "net.daum.android.cafe.activity.setting.SettingFragment$observeViewModel$3", f = "SettingFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/setting/SettingUiEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SettingFragment.observeViewModel.3 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public SettingFragment.observeViewModel.3(SettingFragment settingFragment0, kotlin.coroutines.d d0) {
        SettingFragment.this = settingFragment0;
        super(2, d0);
    }

    public static void a(SettingFragment settingFragment0, DialogInterface dialogInterface0, int v) {
        SettingFragment.observeViewModel.3.invokeSuspend$lambda$0(settingFragment0, dialogInterface0, v);
    }

    public static void b(DialogInterface dialogInterface0, int v) {
        SettingFragment.observeViewModel.3.invokeSuspend$lambda$1(dialogInterface0, v);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SettingFragment.observeViewModel.3(SettingFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((O0)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(O0 o00, kotlin.coroutines.d d0) {
        return ((SettingFragment.observeViewModel.3)this.create(o00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        O0 o00 = (O0)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(o00 instanceof M0) {
            Context context0 = SettingFragment.this.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            new m(context0, 0, 2, null).setTitle(Z0.AlertDialog_login_title).setMessage(Z0.AlertDialog_login_message).setPositiveButton(Z0.ok, new G0(SettingFragment.this, 0)).setNegativeButton(Z0.cancel, new H0(0)).show();
            return L.INSTANCE;
        }
        if(o00 instanceof N0) {
            O o0 = SettingFragment.this.requireActivity();
            A.checkNotNullExpressionValue(o0, "requireActivity(...)");
            LoginFacade.startLoginActivity$default(LoginFacade.INSTANCE, o0, null, null, 6, null);
            return L.INSTANCE;
        }
        if(o00 instanceof L0) {
            AndroidVersionInfo androidVersionInfo0 = ((L0)o00).getVersion();
            SettingFragment.access$openPlayStore(SettingFragment.this, androidVersionInfo0);
            return L.INSTANCE;
        }
        if(!(o00 instanceof K0)) {
            throw new NoWhenBranchMatchedException();
        }
        SettingFragment.access$finish(SettingFragment.this);
        return L.INSTANCE;
    }

    private static final void invokeSuspend$lambda$0(SettingFragment settingFragment0, DialogInterface dialogInterface0, int v) {
        SettingFragment.access$getViewModel(settingFragment0).startLogin();
        dialogInterface0.dismiss();
    }

    private static final void invokeSuspend$lambda$1(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
    }
}

