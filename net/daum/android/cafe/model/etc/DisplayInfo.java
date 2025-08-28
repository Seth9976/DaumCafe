package net.daum.android.cafe.model.etc;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/model/etc/DisplayInfo;", "", "system_mode", "", "display_mode", "display_theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSystem_mode", "()Ljava/lang/String;", "getDisplay_mode", "getDisplay_theme", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DisplayInfo {
    public static final int $stable;
    private final String display_mode;
    private final String display_theme;
    private final String system_mode;

    public DisplayInfo(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "system_mode");
        A.checkNotNullParameter(s1, "display_mode");
        A.checkNotNullParameter(s2, "display_theme");
        super();
        this.system_mode = s;
        this.display_mode = s1;
        this.display_theme = s2;
    }

    public final String getDisplay_mode() {
        return this.display_mode;
    }

    public final String getDisplay_theme() {
        return this.display_theme;
    }

    public final String getSystem_mode() {
        return this.system_mode;
    }
}

