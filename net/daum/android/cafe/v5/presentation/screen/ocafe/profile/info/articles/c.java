package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.screen.otable.post.H0;

public final class c {
    public static final int $stable;
    public static final b Companion;
    public final e a;
    public final OcafeImage b;
    public final H0 c;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c(e e0, OcafeImage ocafeImage0, H0 h00) {
        A.checkNotNullParameter(e0, "post");
        A.checkNotNullParameter(ocafeImage0, "representationImage");
        A.checkNotNullParameter(h00, "table");
        super();
        this.a = e0;
        this.b = ocafeImage0;
        this.c = h00;
    }

    public final e component1() {
        return this.a;
    }

    public final OcafeImage component2() {
        return this.b;
    }

    public final H0 component3() {
        return this.c;
    }

    public final c copy(e e0, OcafeImage ocafeImage0, H0 h00) {
        A.checkNotNullParameter(e0, "post");
        A.checkNotNullParameter(ocafeImage0, "representationImage");
        A.checkNotNullParameter(h00, "table");
        return new c(e0, ocafeImage0, h00);
    }

    public static c copy$default(c c0, e e0, OcafeImage ocafeImage0, H0 h00, int v, Object object0) {
        if((v & 1) != 0) {
            e0 = c0.a;
        }
        if((v & 2) != 0) {
            ocafeImage0 = c0.b;
        }
        if((v & 4) != 0) {
            h00 = c0.c;
        }
        return c0.copy(e0, ocafeImage0, h00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        if(!A.areEqual(this.a, ((c)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((c)object0).b) ? A.areEqual(this.c, ((c)object0).c) : false;
    }

    public final e getPost() {
        return this.a;
    }

    public final OcafeImage getRepresentationImage() {
        return this.b;
    }

    public final H0 getTable() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + z.d(this.b, this.a.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        return "OcafeProfilePost(post=" + this.a + ", representationImage=" + this.b + ", table=" + this.c + ")";
    }
}

