package a2;

import B.e;
import O.l;
import U7.a;
import a.a2;
import a.b2;
import a.c2;
import a.d2;
import a.e2;
import a.f2;
import a.y1;
import a.z1;
import androidx.compose.animation.j0;
import b.a0;
import b.s;
import b.t;
import b.u;
import b.v;
import b.w;
import b.x;
import b.y;
import b.z;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.preview.PreviewUiState;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class b extends PreviewUiState {
    public final s a;
    public final List b;
    public final l c;
    public final U7.l d;
    public final boolean e;
    public final List f;
    public final int g;
    public final U7.l h;
    public final U7.l i;
    public final U7.l j;
    public final U7.l k;
    public final a l;
    public final a m;
    public final a n;
    public final KDPhoto o;
    public final int p;

    public b() {
        this(s.d, h0.emptyList(), l.Companion.getZero(), t.a, false, h0.emptyList(), 0, u.a, v.a, w.a, x.a, y.a, z.a, a0.a);
    }

    public b(s s0, List list0, l l0, U7.l l1, boolean z, List list1, int v, U7.l l2, U7.l l3, U7.l l4, U7.l l5, a a0, a a1, a a2) {
        A.checkNotNullParameter(s0, "screen");
        A.checkNotNullParameter(list0, "menu");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "onChangedContentBounds");
        A.checkNotNullParameter(list1, "photoList");
        A.checkNotNullParameter(l2, "onSelectPhoto");
        A.checkNotNullParameter(l3, "updatePhoto");
        A.checkNotNullParameter(l4, "updateMultiplePhoto");
        A.checkNotNullParameter(l5, "onChangeScreen");
        A.checkNotNullParameter(a0, "onClickReset");
        A.checkNotNullParameter(a1, "onClickConfirm");
        A.checkNotNullParameter(a2, "onBackPressed");
        super();
        this.a = s0;
        this.b = list0;
        this.c = l0;
        this.d = l1;
        this.e = z;
        this.f = list1;
        this.g = v;
        this.h = l2;
        this.i = l3;
        this.j = l4;
        this.k = l5;
        this.l = a0;
        this.m = a1;
        this.n = a2;
        KDPhoto kDPhoto0 = (KDPhoto)s0.getOrNull(list1, v);
        if(kDPhoto0 == null) {
            kDPhoto0 = KDPhoto.Companion.getEmpty();
        }
        this.o = kDPhoto0;
        this.p = list1.size();
    }

    public static b a(b b0, s s0, List list0, l l0, y1 y10, boolean z, List list1, int v, z1 z10, a2 a20, b2 b20, c2 c20, d2 d20, e2 e20, f2 f20, int v1) {
        s s1 = (v1 & 1) == 0 ? s0 : b0.a;
        List list2 = (v1 & 2) == 0 ? list0 : b0.b;
        l l1 = (v1 & 4) == 0 ? l0 : b0.c;
        U7.l l2 = (v1 & 8) == 0 ? y10 : b0.d;
        boolean z1 = (v1 & 16) == 0 ? z : b0.e;
        List list3 = (v1 & 0x20) == 0 ? list1 : b0.f;
        int v2 = (v1 & 0x40) == 0 ? v : b0.g;
        U7.l l3 = (v1 & 0x80) == 0 ? z10 : b0.h;
        U7.l l4 = (v1 & 0x100) == 0 ? a20 : b0.i;
        U7.l l5 = (v1 & 0x200) == 0 ? b20 : b0.j;
        U7.l l6 = (v1 & 0x400) == 0 ? c20 : b0.k;
        a a0 = (v1 & 0x800) == 0 ? d20 : b0.l;
        a a1 = (v1 & 0x1000) == 0 ? e20 : b0.m;
        a a2 = (v1 & 0x2000) == 0 ? f20 : b0.n;
        b0.getClass();
        A.checkNotNullParameter(s1, "screen");
        A.checkNotNullParameter(list2, "menu");
        A.checkNotNullParameter(l1, "contentBounds");
        A.checkNotNullParameter(l2, "onChangedContentBounds");
        A.checkNotNullParameter(list3, "photoList");
        A.checkNotNullParameter(l3, "onSelectPhoto");
        A.checkNotNullParameter(l4, "updatePhoto");
        A.checkNotNullParameter(l5, "updateMultiplePhoto");
        A.checkNotNullParameter(l6, "onChangeScreen");
        A.checkNotNullParameter(a0, "onClickReset");
        A.checkNotNullParameter(a1, "onClickConfirm");
        A.checkNotNullParameter(a2, "onBackPressed");
        return new b(s1, list2, l1, l2, z1, list3, v2, l3, l4, l5, l6, a0, a1, a2);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        if(this.a != ((b)object0).a) {
            return false;
        }
        if(!A.areEqual(this.b, ((b)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((b)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((b)object0).d)) {
            return false;
        }
        if(this.e != ((b)object0).e) {
            return false;
        }
        if(!A.areEqual(this.f, ((b)object0).f)) {
            return false;
        }
        if(this.g != ((b)object0).g) {
            return false;
        }
        if(!A.areEqual(this.h, ((b)object0).h)) {
            return false;
        }
        if(!A.areEqual(this.i, ((b)object0).i)) {
            return false;
        }
        if(!A.areEqual(this.j, ((b)object0).j)) {
            return false;
        }
        if(!A.areEqual(this.k, ((b)object0).k)) {
            return false;
        }
        if(!A.areEqual(this.l, ((b)object0).l)) {
            return false;
        }
        return A.areEqual(this.m, ((b)object0).m) ? A.areEqual(this.n, ((b)object0).n) : false;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public final l getContentBounds() {
        return this.c;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public final KDPhoto getPhoto() {
        return this.o;
    }

    @Override
    public final int hashCode() {
        return this.n.hashCode() + e.c(this.m, e.c(this.l, e.b(e.b(e.b(e.b(j0.c(this.g, j0.i(this.f, j0.f(e.b((this.c.hashCode() + j0.i(this.b, this.a.hashCode() * 0x1F, 0x1F)) * 0x1F, 0x1F, this.d), 0x1F, this.e), 0x1F), 0x1F), 0x1F, this.h), 0x1F, this.i), 0x1F, this.j), 0x1F, this.k), 0x1F), 0x1F);
    }

    @Override
    public final String toString() {
        return "KandinskyUiState(screen=" + this.a + ", menu=" + this.b + ", contentBounds=" + this.c + ", onChangedContentBounds=" + this.d + ", isLoading=" + this.e + ", photoList=" + this.f + ", selectedIndex=" + this.g + ", onSelectPhoto=" + this.h + ", updatePhoto=" + this.i + ", updateMultiplePhoto=" + this.j + ", onChangeScreen=" + this.k + ", onClickReset=" + this.l + ", onClickConfirm=" + this.m + ", onBackPressed=" + this.n + ")";
    }
}

