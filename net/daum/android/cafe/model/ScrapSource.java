package net.daum.android.cafe.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/model/ScrapSource;", "Ljava/io/Serializable;", "scrapSourceName", "", "scrapSourceUrl", "scrapSourceNickName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScrapSourceName", "()Ljava/lang/String;", "getScrapSourceUrl", "getScrapSourceNickName", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ScrapSource implements Serializable {
    public static final int $stable;
    private final String scrapSourceName;
    private final String scrapSourceNickName;
    private final String scrapSourceUrl;

    public ScrapSource(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "scrapSourceName");
        A.checkNotNullParameter(s1, "scrapSourceUrl");
        A.checkNotNullParameter(s2, "scrapSourceNickName");
        super();
        this.scrapSourceName = s;
        this.scrapSourceUrl = s1;
        this.scrapSourceNickName = s2;
    }

    public final String getScrapSourceName() {
        return this.scrapSourceName;
    }

    public final String getScrapSourceNickName() {
        return this.scrapSourceNickName;
    }

    public final String getScrapSourceUrl() {
        return this.scrapSourceUrl;
    }
}

