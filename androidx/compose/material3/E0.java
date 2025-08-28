package androidx.compose.material3;

import androidx.compose.animation.j0;
import androidx.compose.material3.internal.r;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.jvm.internal.A;

public final class e0 implements d0 {
    public final String a;
    public final String b;
    public final String c;
    public final LinkedHashMap d;

    public e0(String s, String s1, String s2) {
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = new LinkedHashMap();
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof e0)) {
            return false;
        }
        if(!A.areEqual(this.a, ((e0)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((e0)object0).b) ? A.areEqual(this.c, ((e0)object0).c) : false;
    }

    @Override  // androidx.compose.material3.d0
    public String formatDate(Long long0, Locale locale0, boolean z) {
        if(long0 == null) {
            return null;
        }
        long v = (long)long0;
        return z ? r.formatWithSkeleton(v, this.c, locale0, this.d) : r.formatWithSkeleton(v, this.b, locale0, this.d);
    }

    @Override  // androidx.compose.material3.d0
    public String formatMonthYear(Long long0, Locale locale0) {
        return long0 == null ? null : r.formatWithSkeleton(((long)long0), this.a, locale0, this.d);
    }

    public final String getSelectedDateDescriptionSkeleton() {
        return this.c;
    }

    public final String getSelectedDateSkeleton() {
        return this.b;
    }

    public final String getYearSelectionSkeleton() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b);
    }
}

