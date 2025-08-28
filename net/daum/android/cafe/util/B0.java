package net.daum.android.cafe.util;

import androidx.core.os.p;
import java.util.Locale;
import kotlin.jvm.internal.A;
import l.C;
import net.daum.android.cafe.util.setting.DataStoreManager;

public final class b0 {
    public static final int $stable;
    public static final b0 INSTANCE;

    static {
        b0.INSTANCE = new b0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final String getApplicationLocales() {
        Locale locale0 = C.getApplicationLocales().get(0);
        if(locale0 != null) {
            String s = locale0.getLanguage();
            return s == null ? "" : s;
        }
        return "";
    }

    public final void migrate() {
        if(DataStoreManager.getBooleanSync("IS_MIGRATE_DISPLAY_LANGUAGE", false)) {
            return;
        }
        this.setApplicationLocales(DataStoreManager.getStringSync("appDisplayLanguage", ""));
        DataStoreManager.putSync("IS_MIGRATE_DISPLAY_LANGUAGE", true);
    }

    public final void setApplicationLocales(String s) {
        p p0;
        A.checkNotNullParameter(s, "language");
        if(A.areEqual(s, "en")) {
            p0 = p.forLanguageTags("en-US");
        }
        else {
            p0 = A.areEqual(s, "ko") ? p.forLanguageTags("ko-KR") : p.getEmptyLocaleList();
        }
        A.checkNotNull(p0);
        C.setApplicationLocales(p0);
    }
}

