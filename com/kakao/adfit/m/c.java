package com.kakao.adfit.m;

import com.kakao.adfit.n.d0;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        private final long a(DateFormat dateFormat0, long v) {
            Calendar calendar0 = dateFormat0.getCalendar();
            calendar0.setTimeInMillis(v);
            calendar0.set(11, 0);
            calendar0.set(12, 0);
            calendar0.set(13, 0);
            calendar0.set(14, 0);
            return calendar0.getTimeInMillis();
        }

        private final SimpleDateFormat a() {
            TimeZone timeZone0 = TimeZone.getTimeZone("GMT+9");
            SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
            simpleDateFormat0.setTimeZone(timeZone0);
            return simpleDateFormat0;
        }

        public final c a(String s) {
            A.checkNotNullParameter(s, "source");
            SimpleDateFormat simpleDateFormat0 = this.a();
            return this.b(simpleDateFormat0, simpleDateFormat0.parse(s).getTime());
        }

        private final c b(DateFormat dateFormat0, long v) {
            long v1 = this.a(dateFormat0, v);
            String s = dateFormat0.format(v);
            A.checkNotNullExpressionValue(s, "formattedString");
            return new c(v1, s, null);
        }

        public final c b() {
            return this.b(this.a(), d0.a.a().a());
        }

        public final c b(String s) {
            A.checkNotNullParameter(s, "<this>");
            try {
                return this.a(s);
            }
            catch(ParseException unused_ex) {
                return null;
            }
        }
    }

    private final long a;
    private final String b;
    public static final a c;

    static {
        c.c = new a(null);
    }

    private c(long v, String s) {
        super();
        this.a = v;
        this.b = s;
    }

    public c(long v, String s, s s1) {
        this(v, s);
    }

    public final boolean a() {
        return d0.a.a().a() >= this.a + 691200000L;
    }

    public final boolean b() {
        long v = d0.a.a().a();
        return this.a <= v && v < this.a + 86400000L;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof c) {
            return A.areEqual(((c)object0).b, this.b);
        }
        return object0 instanceof CharSequence ? A.areEqual(object0, this.b) : false;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        return this.b;
    }
}

