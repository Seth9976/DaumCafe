package androidx.compose.material3.internal;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.chrono.Chronology;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.FormatStyle;
import java.time.format.TextStyle;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.t;

public final class p extends n {
    public static final int $stable;
    public static final o Companion;
    public final int c;
    public final ArrayList d;
    public static final ZoneId e;

    static {
        p.Companion = new o(null);
        p.$stable = 8;
        p.e = ZoneId.of("UTC");
    }

    public p(Locale locale0) {
        super(locale0);
        this.c = WeekFields.of(locale0).getFirstDayOfWeek().getValue();
        DayOfWeek[] arr_dayOfWeek = DayOfWeek.values();
        ArrayList arrayList0 = new ArrayList(arr_dayOfWeek.length);
        for(int v = 0; v < arr_dayOfWeek.length; ++v) {
            DayOfWeek dayOfWeek0 = arr_dayOfWeek[v];
            arrayList0.add(t.to(dayOfWeek0.getDisplayName(TextStyle.FULL, locale0), dayOfWeek0.getDisplayName(TextStyle.NARROW, locale0)));
        }
        this.d = arrayList0;
    }

    public final s a(LocalDate localDate0) {
        int v = localDate0.getDayOfWeek().getValue() - this.getFirstDayOfWeek();
        if(v < 0) {
            v += 7;
        }
        long v1 = localDate0.atTime(LocalTime.MIDNIGHT).atZone(p.e).toInstant().toEpochMilli();
        return new s(localDate0.getYear(), localDate0.getMonthValue(), localDate0.lengthOfMonth(), v, v1);
    }

    public static final ZoneId access$getUtcTimeZoneId$cp() {
        return p.e;
    }

    @Override  // androidx.compose.material3.internal.n
    public String formatWithPattern(long v, String s, Locale locale0) {
        return p.Companion.formatWithPattern(v, s, locale0, this.getFormatterCache$material3_release());
    }

    @Override  // androidx.compose.material3.internal.n
    public m getCanonicalDate(long v) {
        LocalDate localDate0 = Instant.ofEpochMilli(v).atZone(p.e).toLocalDate();
        return new m(localDate0.getYear(), localDate0.getMonthValue(), localDate0.getDayOfMonth(), localDate0.atStartOfDay().toEpochSecond(ZoneOffset.UTC) * 1000L);
    }

    @Override  // androidx.compose.material3.internal.n
    public androidx.compose.material3.internal.t getDateInputFormat(Locale locale0) {
        return q.datePatternAsInputFormat(DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.SHORT, null, Chronology.ofLocale(locale0), locale0));
    }

    @Override  // androidx.compose.material3.internal.n
    public int getDayOfWeek(m m0) {
        return LocalDate.of(m0.getYear(), m0.getMonth(), m0.getDayOfMonth()).getDayOfWeek().getValue();
    }

    @Override  // androidx.compose.material3.internal.n
    public int getFirstDayOfWeek() {
        return this.c;
    }

    @Override  // androidx.compose.material3.internal.n
    public s getMonth(int v, int v1) {
        return this.a(LocalDate.of(v, v1, 1));
    }

    @Override  // androidx.compose.material3.internal.n
    public s getMonth(long v) {
        return this.a(Instant.ofEpochMilli(v).atZone(p.e).withDayOfMonth(1).toLocalDate());
    }

    @Override  // androidx.compose.material3.internal.n
    public s getMonth(m m0) {
        return this.a(LocalDate.of(m0.getYear(), m0.getMonth(), 1));
    }

    @Override  // androidx.compose.material3.internal.n
    public m getToday() {
        LocalDate localDate0 = LocalDate.now();
        return new m(localDate0.getYear(), localDate0.getMonthValue(), localDate0.getDayOfMonth(), localDate0.atTime(LocalTime.MIDNIGHT).atZone(p.e).toInstant().toEpochMilli());
    }

    @Override  // androidx.compose.material3.internal.n
    public List getWeekdayNames() {
        return this.d;
    }

    @Override  // androidx.compose.material3.internal.n
    public s minusMonths(s s0, int v) {
        return v > 0 ? this.a(Instant.ofEpochMilli(s0.getStartUtcTimeMillis()).atZone(p.e).toLocalDate().minusMonths(((long)v))) : s0;
    }

    @Override  // androidx.compose.material3.internal.n
    public m parse(String s, String s1) {
        DateTimeFormatter dateTimeFormatter0 = DateTimeFormatter.ofPattern(s1);
        try {
            LocalDate localDate0 = LocalDate.parse(s, dateTimeFormatter0);
            return new m(localDate0.getYear(), localDate0.getMonth().getValue(), localDate0.getDayOfMonth(), localDate0.atTime(LocalTime.MIDNIGHT).atZone(p.e).toInstant().toEpochMilli());
        }
        catch(DateTimeParseException unused_ex) {
            return null;
        }
    }

    @Override  // androidx.compose.material3.internal.n
    public s plusMonths(s s0, int v) {
        return v > 0 ? this.a(Instant.ofEpochMilli(s0.getStartUtcTimeMillis()).atZone(p.e).toLocalDate().plusMonths(((long)v))) : s0;
    }

    @Override
    public String toString() {
        return "CalendarModel";
    }
}

