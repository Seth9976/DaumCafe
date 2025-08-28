package net.daum.android.cafe.feature.login;

import F1.b;
import Vb.a;
import android.app.Application;
import android.content.Context;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.mf.login.DaumLoginSdk;
import net.daum.mf.login.model.DaumLoginPhase;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0007H\u0016J\u001A\u0010\b\u001A\u0014\u0012\u0010\u0012\u000E\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/feature/login/CafeLoginInitializer;", "Landroidx/startup/Initializer;", "", "<init>", "()V", "create", "context", "Landroid/content/Context;", "dependencies", "", "Ljava/lang/Class;", "login_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeLoginInitializer implements b {
    public CafeLoginInitializer() {
        super();
    }

    @Override  // F1.b
    public Object create(Context context0) {
        this.create(context0);
        return L.INSTANCE;
    }

    public void create(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = context0.getString(a.kakao_phase);
        A.checkNotNullExpressionValue(s, "getString(...)");
        DaumLoginPhase daumLoginPhase0 = DaumLoginPhase.Companion.fromName(s);
        String s1 = context0.getString(a.kakao_app_key);
        A.checkNotNullExpressionValue(s1, "getString(...)");
        String s2 = context0.getString(a.kakao_scheme);
        String s3 = context0.getString(a.kakao_extra_app_key);
        DaumLoginSdk.INSTANCE.init(((Application)context0), daumLoginPhase0, s1, s2, s3, false, true);
    }

    @Override  // F1.b
    public List dependencies() {
        return h0.emptyList();
    }
}

