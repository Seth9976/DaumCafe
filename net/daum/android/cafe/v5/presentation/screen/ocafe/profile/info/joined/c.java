package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.TableRestrictionStatus;

public final class c {
    public static final int $stable;
    public static final b Companion;
    public final long a;
    public final String b;
    public final OcafeImage c;
    public final OffsetDateTime d;
    public final OffsetDateTime e;
    public final boolean f;
    public final int g;
    public final TableRestrictionStatus h;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c(long v, String s, OcafeImage ocafeImage0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, int v1, TableRestrictionStatus tableRestrictionStatus0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        super();
        this.a = v;
        this.b = s;
        this.c = ocafeImage0;
        this.d = offsetDateTime0;
        this.e = offsetDateTime1;
        this.f = z;
        this.g = v1;
        this.h = tableRestrictionStatus0;
    }

    public final long component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final OcafeImage component3() {
        return this.c;
    }

    public final OffsetDateTime component4() {
        return this.d;
    }

    public final OffsetDateTime component5() {
        return this.e;
    }

    public final boolean component6() {
        return this.f;
    }

    public final int component7() {
        return this.g;
    }

    public final TableRestrictionStatus component8() {
        return this.h;
    }

    public final c copy(long v, String s, OcafeImage ocafeImage0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, int v1, TableRestrictionStatus tableRestrictionStatus0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        return new c(v, s, ocafeImage0, offsetDateTime0, offsetDateTime1, z, v1, tableRestrictionStatus0);
    }

    public static c copy$default(c c0, long v, String s, OcafeImage ocafeImage0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, int v1, TableRestrictionStatus tableRestrictionStatus0, int v2, Object object0) {
        long v3 = (v2 & 1) == 0 ? v : c0.a;
        String s1 = (v2 & 2) == 0 ? s : c0.b;
        OcafeImage ocafeImage1 = (v2 & 4) == 0 ? ocafeImage0 : c0.c;
        OffsetDateTime offsetDateTime2 = (v2 & 8) == 0 ? offsetDateTime0 : c0.d;
        OffsetDateTime offsetDateTime3 = (v2 & 16) == 0 ? offsetDateTime1 : c0.e;
        boolean z1 = (v2 & 0x20) == 0 ? z : c0.f;
        int v4 = (v2 & 0x40) == 0 ? v1 : c0.g;
        return (v2 & 0x80) == 0 ? c0.copy(v3, s1, ocafeImage1, offsetDateTime2, offsetDateTime3, z1, v4, tableRestrictionStatus0) : c0.copy(v3, s1, ocafeImage1, offsetDateTime2, offsetDateTime3, z1, v4, c0.h);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        if(this.a != ((c)object0).a) {
            return false;
        }
        if(!A.areEqual(this.b, ((c)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((c)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((c)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((c)object0).e)) {
            return false;
        }
        if(this.f != ((c)object0).f) {
            return false;
        }
        return this.g == ((c)object0).g ? A.areEqual(this.h, ((c)object0).h) : false;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.d;
    }

    public final boolean getExistNewPost() {
        return this.f;
    }

    public final int getFavoriteCount() {
        return this.g;
    }

    public final OcafeImage getImage() {
        return this.c;
    }

    public final String getName() {
        return this.b;
    }

    public final OffsetDateTime getNewPostAt() {
        return this.e;
    }

    public final TableRestrictionStatus getRestrictionStatus() {
        return this.h;
    }

    public final long getTableId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = z.c(this.d, z.d(this.c, j0.e(Long.hashCode(this.a) * 0x1F, 0x1F, this.b), 0x1F), 0x1F);
        return this.e == null ? this.h.hashCode() + j0.c(this.g, j0.f(v * 0x1F, 0x1F, this.f), 0x1F) : this.h.hashCode() + j0.c(this.g, j0.f((v + this.e.hashCode()) * 0x1F, 0x1F, this.f), 0x1F);
    }

    @Override
    public String toString() {
        return "OcafeProfileJoinedTable(tableId=" + this.a + ", name=" + this.b + ", image=" + this.c + ", createdAt=" + this.d + ", newPostAt=" + this.e + ", existNewPost=" + this.f + ", favoriteCount=" + this.g + ", restrictionStatus=" + this.h + ")";
    }
}

