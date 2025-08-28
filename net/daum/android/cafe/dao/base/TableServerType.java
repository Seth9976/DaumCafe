package net.daum.android.cafe.dao.base;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.text.T;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0014\n\u0002\u0010\u000B\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001!B!\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0017\u001A\u00020\u0018J\u0006\u0010\u0019\u001A\u00020\u0018J\u0006\u0010\u001A\u001A\u00020\u0003J\u0006\u0010\u001B\u001A\u00020\u0003J\u0006\u0010\u001C\u001A\u00020\u0003J\u0006\u0010\u001D\u001A\u00020\u0003J\b\u0010\u001E\u001A\u00020\u0003H\u0002J\u0010\u0010\u001F\u001A\u00020\u00182\b\u0010 \u001A\u0004\u0018\u00010\u0003R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0004\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/dao/base/TableServerType;", "", "apiUrlPrefix", "", "mwUrlPrefix", "urlPrefix", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "PRODUCTION", "CBT", "CBT1", "CBT2", "CBT3", "DEV", "DEV1", "DEV2", "DEV3", "DEV4", "DEV5", "DEV6", "DEV7", "DEV8", "SANDBOX", "isDev", "", "isDevOrCbt", "getApiUrl", "getMobileWebUrl", "apiHost", "mwHost", "webHost", "equalsHost", "host", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableServerType extends Enum {
    private static final a $ENTRIES;
    private static final TableServerType[] $VALUES;
    public static final enum TableServerType CBT;
    public static final enum TableServerType CBT1;
    public static final enum TableServerType CBT2;
    public static final enum TableServerType CBT3;
    public static final f Companion;
    public static final enum TableServerType DEV;
    public static final enum TableServerType DEV1;
    public static final enum TableServerType DEV2;
    public static final enum TableServerType DEV3;
    public static final enum TableServerType DEV4;
    public static final enum TableServerType DEV5;
    public static final enum TableServerType DEV6;
    public static final enum TableServerType DEV7;
    public static final enum TableServerType DEV8;
    public static final enum TableServerType PRODUCTION;
    public static final enum TableServerType SANDBOX;
    private final String apiUrlPrefix;
    private final String mwUrlPrefix;
    private final String urlPrefix;

    private static final TableServerType[] $values() [...] // Inlined contents

    static {
        TableServerType.PRODUCTION = new TableServerType("PRODUCTION", 0, "table-api.cafe", "table-m.cafe", "table.cafe");
        TableServerType.CBT = new TableServerType("CBT", 1, "cbt-table-api.dev", "cbt-table-mw.dev", "cbt-table.dev");
        TableServerType.CBT1 = new TableServerType("CBT1", 2, "cbt1-table-api.dev", "cbt1-table-mw.dev", "cbt1-table.dev");
        TableServerType.CBT2 = new TableServerType("CBT2", 3, "cbt2-table-api.dev", "cbt2-table-mw.dev", "cbt2-table.dev");
        TableServerType.CBT3 = new TableServerType("CBT3", 4, "cbt3-table-api.dev", "cbt3-table-mw.dev", "cbt3-table.dev");
        TableServerType.DEV = new TableServerType("DEV", 5, "dev-table-api.dev", "dev-table-mw.dev", "dev-table.dev");
        TableServerType.DEV1 = new TableServerType("DEV1", 6, "dev1-table-api.dev", "dev1-table-mw.dev", "dev1-table.dev");
        TableServerType.DEV2 = new TableServerType("DEV2", 7, "dev2-table-api.dev", "dev2-table-mw.dev", "dev2-table.dev");
        TableServerType.DEV3 = new TableServerType("DEV3", 8, "dev3-table-api.dev", "dev3-table-mw.dev", "dev3-table.dev");
        TableServerType.DEV4 = new TableServerType("DEV4", 9, "dev4-table-api.dev", "dev4-table-mw.dev", "dev4-table.dev");
        TableServerType.DEV5 = new TableServerType("DEV5", 10, "dev5-table-api.dev", "dev5-table-mw.dev", "dev5-table.dev");
        TableServerType.DEV6 = new TableServerType("DEV6", 11, "dev6-table-api.dev", "dev6-table-mw.dev", "dev6-table.dev");
        TableServerType.DEV7 = new TableServerType("DEV7", 12, "dev7-table-api.dev", "dev7-table-mw.dev", "dev7-table.dev");
        TableServerType.DEV8 = new TableServerType("DEV8", 13, "dev8-table-api.dev", "dev8-table-mw.dev", "dev8-table.dev");
        TableServerType.SANDBOX = new TableServerType("SANDBOX", 14, "sandbox-table-api.dev", "sandbox-table-pc.dev", "sandbox-table.dev");
        TableServerType[] arr_tableServerType = {TableServerType.PRODUCTION, TableServerType.CBT, TableServerType.CBT1, TableServerType.CBT2, TableServerType.CBT3, TableServerType.DEV, TableServerType.DEV1, TableServerType.DEV2, TableServerType.DEV3, TableServerType.DEV4, TableServerType.DEV5, TableServerType.DEV6, TableServerType.DEV7, TableServerType.DEV8, TableServerType.SANDBOX};
        TableServerType.$VALUES = arr_tableServerType;
        A.checkNotNullParameter(arr_tableServerType, "entries");
        TableServerType.$ENTRIES = new EnumEntriesList(arr_tableServerType);
        TableServerType.Companion = new f(null);
    }

    private TableServerType(String s, int v, String s1, String s2, String s3) {
        super(s, v);
        this.apiUrlPrefix = s1;
        this.mwUrlPrefix = s2;
        this.urlPrefix = s3;
    }

    public final String apiHost() {
        return this.apiUrlPrefix + ".daum.net";
    }

    // 去混淆评级： 低(20)
    public final boolean equalsHost(String s) {
        return A.areEqual(this.mwHost(), s) || A.areEqual(this.webHost(), s);
    }

    public final String getApiUrl() {
        return "https://" + this.apiHost() + "/";
    }

    public static a getEntries() {
        return TableServerType.$ENTRIES;
    }

    public final String getMobileWebUrl() {
        return "https://" + this.mwHost() + "/";
    }

    public final boolean isDev() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: TableServerType.getEntries()) {
            if(T.contains$default(((TableServerType)object0).name(), "DEV", false, 2, null)) {
                arrayList0.add(object0);
            }
        }
        return arrayList0.contains(this);
    }

    public final boolean isDevOrCbt() {
        if(!this.isDev()) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: TableServerType.getEntries()) {
                if(T.contains$default(((TableServerType)object0).name(), "CBT", false, 2, null)) {
                    arrayList0.add(object0);
                }
            }
            return arrayList0.contains(this);
        }
        return true;
    }

    public final String mwHost() {
        return this.mwUrlPrefix + ".daum.net";
    }

    public static TableServerType valueOf(String s) {
        return (TableServerType)Enum.valueOf(TableServerType.class, s);
    }

    public static TableServerType[] values() {
        return (TableServerType[])TableServerType.$VALUES.clone();
    }

    private final String webHost() {
        return this.urlPrefix + ".daum.net";
    }
}

