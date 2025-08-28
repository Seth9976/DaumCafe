package net.daum.mf.login.data.account;

import U7.a;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import net.daum.mf.login.c;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
final class DaumLoginAccountPreferencesDataSource.preferences.2 extends Lambda implements a {
    public static final DaumLoginAccountPreferencesDataSource.preferences.2 INSTANCE;

    static {
        DaumLoginAccountPreferencesDataSource.preferences.2.INSTANCE = new DaumLoginAccountPreferencesDataSource.preferences.2();
    }

    public DaumLoginAccountPreferencesDataSource.preferences.2() {
        super(0);
    }

    public final SharedPreferences invoke() {
        return c.getDaumLoginSdkConfig().getApplication().getSharedPreferences("DaumLoginSdk", 0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

