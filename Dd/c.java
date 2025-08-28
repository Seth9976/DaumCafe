package dd;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import java.time.OffsetDateTime;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.TableRestrictionStatus;

public final class c implements p {
    public final w b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final OffsetDateTime g;
    public final TableRestrictionStatus h;
    public final boolean i;
    public final a j;
    public final int k;
    public final int l;

    public c(w w0, String s, String s1, String s2, int v, OffsetDateTime offsetDateTime0, TableRestrictionStatus tableRestrictionStatus0, boolean z, a a0, int v1, int v2) {
        super();
        this.b = w0;
        this.c = s;
        this.d = s1;
        this.e = s2;
        this.f = v;
        this.g = offsetDateTime0;
        this.h = tableRestrictionStatus0;
        this.i = z;
        this.j = a0;
        this.k = v1;
        this.l = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        d.OcafeProfileTableListItem(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ((o)object0), (this.k | 1) & -920350135 | ((0x24924924 & (this.k | 1)) >> 1 | 306783378 & (this.k | 1)) | (306783378 & (this.k | 1)) << 1 & (0x24924924 & (this.k | 1)), this.l);
        return L.INSTANCE;
    }
}

