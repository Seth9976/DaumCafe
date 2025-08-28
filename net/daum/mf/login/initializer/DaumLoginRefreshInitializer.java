package net.daum.mf.login.initializer;

import F1.b;
import Xd.a;
import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.h0;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000B\u001A\u0014\u0012\u0010\u0012\u000E\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lnet/daum/mf/login/initializer/DaumLoginRefreshInitializer;", "LF1/b;", "Lkotlin/L;", "<init>", "()V", "Landroid/content/Context;", "context", "create", "(Landroid/content/Context;)V", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginRefreshInitializer implements b {
    public DaumLoginRefreshInitializer() {
        super();
    }

    @Override  // F1.b
    public Object create(Context context0) {
        this.create(context0);
        return L.INSTANCE;
    }

    public void create(Context context0) {
        A.checkNotNullParameter(context0, "context");
        h0.Companion.get().getLifecycle().addObserver(new a());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // F1.b
    public List dependencies() {
        return kotlin.collections.h0.mutableListOf(new Class[]{ProcessLifecycleInitializer.class});
    }
}

