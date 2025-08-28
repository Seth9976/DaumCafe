package net.daum.android.cafe.startup;

import A5.i;
import F1.b;
import android.content.Context;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.h0;
import net.daum.android.cafe.util.setting.DataStoreManager;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0007H\u0016J\u0010\u0010\b\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0007H\u0002J\u0010\u0010\t\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0007H\u0002J\u001A\u0010\n\u001A\u0014\u0012\u0010\u0012\u000E\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\f0\u000BH\u0016¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/startup/CafeInitializer;", "Landroidx/startup/Initializer;", "", "<init>", "()V", "create", "context", "Landroid/content/Context;", "initApplicationContext", "initCafePreferences", "dependencies", "", "Ljava/lang/Class;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeInitializer implements b {
    public static final int $stable;

    public CafeInitializer() {
        super();
    }

    @Override  // F1.b
    public Object create(Context context0) {
        this.create(context0);
        return L.INSTANCE;
    }

    public void create(Context context0) {
        A.checkNotNullParameter(context0, "context");
        i.initializeApp(context0);
        net.daum.android.cafe.dao.base.b.INSTANCE.init(context0);
        DataStoreManager.INSTANCE.init(context0);
        h0.INSTANCE.setDefaultNightMode();
    }

    @Override  // F1.b
    public List dependencies() {
        return kotlin.collections.h0.emptyList();
    }
}

