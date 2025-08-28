package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.p;
import androidx.compose.foundation.layout.s;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import java.time.OffsetDateTime;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.TableType;

public final class q implements p {
    public final w b;
    public final s c;
    public final String d;
    public final long e;
    public final String f;
    public final String g;
    public final OffsetDateTime h;
    public final TableType i;
    public final boolean j;
    public final int k;
    public final int l;

    public q(w w0, s s0, String s1, long v, String s2, String s3, OffsetDateTime offsetDateTime0, TableType tableType0, boolean z, int v1, int v2) {
        super();
        this.b = w0;
        this.c = s0;
        this.d = s1;
        this.e = v;
        this.f = s2;
        this.g = s3;
        this.h = offsetDateTime0;
        this.i = tableType0;
        this.j = z;
        this.k = v1;
        this.l = v2;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        t.OcafePostTitle-gF0flNs(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ((o)object0), (this.k | 1) & -920350135 | ((0x24924924 & (this.k | 1)) >> 1 | 306783378 & (this.k | 1)) | (306783378 & (this.k | 1)) << 1 & (0x24924924 & (this.k | 1)), this.l);
        return L.INSTANCE;
    }
}

