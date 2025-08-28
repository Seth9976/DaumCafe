package net.daum.android.cafe.extension;

import java.time.LocalDateTime;
import java.time.ZoneId;
import net.daum.android.cafe.util.w0;

public abstract class m {
    public static final w0 a;

    static {
        m.a = new w0("MM.dd");
    }

    public static final n getCurrentDayHour() {
        LocalDateTime localDateTime0 = LocalDateTime.now(ZoneId.systemDefault());
        return new n(localDateTime0.getDayOfMonth(), localDateTime0.getHour());
    }

    public static final w getCurrentHourMin() {
        LocalDateTime localDateTime0 = LocalDateTime.now(ZoneId.systemDefault());
        return new w(localDateTime0.getHour(), localDateTime0.getMinute());
    }

    public static final w0 getSEARCH_HISTORY_DATE_FORMAT() {
        return m.a;
    }
}

