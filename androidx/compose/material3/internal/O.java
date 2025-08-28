package androidx.compose.material3.internal;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DecimalStyle;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class o {
    public o(s s0) {
        super();
    }

    public final String formatWithPattern(long v, String s, Locale locale0, Map map0) {
        String s1 = "P:" + s + locale0.toLanguageTag();
        Object object0 = map0.get(s1);
        if(object0 == null) {
            object0 = DateTimeFormatter.ofPattern(s, locale0).withDecimalStyle(DecimalStyle.of(locale0));
            map0.put(s1, object0);
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type java.time.format.DateTimeFormatter");
        return Instant.ofEpochMilli(v).atZone(this.getUtcTimeZoneId$material3_release()).toLocalDate().format(((DateTimeFormatter)object0));
    }

    public final ZoneId getUtcTimeZoneId$material3_release() {
        return p.access$getUtcTimeZoneId$cp();
    }
}

