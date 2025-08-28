package net.daum.android.cafe.dao.base;

import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.setting.DataStoreManager;

public final class b {
    public static final int $stable = 8;
    public static final b INSTANCE = null;
    public static String a = "PRODUCTION";
    public static String b = "PRODUCTION";

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final CafeServerType getCafeServer() {
        String s = DataStoreManager.getStringSync("CafeServer", b.a);
        return CafeServerType.Companion.valueOfOrDefault(s, CafeServerType.PRODUCTION);
    }

    public final String getCustomCafeServerPrefix() {
        return DataStoreManager.getStringSync("CafeServerCustom", "api.m.cafe");
    }

    public final TableServerType getTableServer() {
        String s = DataStoreManager.getStringSync("TableServer", b.b);
        return TableServerType.Companion.valueOfOrDefault(s, TableServerType.CBT);
    }

    public final void init(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = context0.getString(Z0.cafe_server_default);
        A.checkNotNullExpressionValue(s, "getString(...)");
        b.a = s;
        String s1 = context0.getString(Z0.table_server_default);
        A.checkNotNullExpressionValue(s1, "getString(...)");
        b.b = s1;
    }

    public final void setCafeServer(CafeServerType cafeServerType0) {
        A.checkNotNullParameter(cafeServerType0, "value");
        DataStoreManager.putSync("CafeServer", cafeServerType0.toString());
    }

    public final void setCustomCafeServerPrefix(String s) {
        A.checkNotNullParameter(s, "value");
        DataStoreManager.putSync("CafeServerCustom", s);
    }

    public final void setTableServer(TableServerType tableServerType0) {
        A.checkNotNullParameter(tableServerType0, "value");
        DataStoreManager.putSync("TableServer", tableServerType0.toString());
    }
}

