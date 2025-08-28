package androidx.compose.ui.text;

import B.e;
import O.l;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a0 {
    public static final int $stable = 8;
    public final Z a;
    public final MultiParagraph b;
    public final long c;
    public final float d;
    public final float e;
    public final List f;

    public a0(Z z0, MultiParagraph multiParagraph0, long v, s s0) {
        super();
        this.a = z0;
        this.b = multiParagraph0;
        this.c = v;
        this.d = multiParagraph0.getFirstBaseline();
        this.e = multiParagraph0.getLastBaseline();
        this.f = multiParagraph0.getPlaceholderRects();
    }

    public final a0 copy-O0kMr_c(Z z0, long v) {
        return new a0(z0, this.b, v, null);
    }

    public static a0 copy-O0kMr_c$default(a0 a00, Z z0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            z0 = a00.a;
        }
        if((v1 & 2) != 0) {
            v = a00.c;
        }
        return a00.copy-O0kMr_c(z0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a0)) {
            return false;
        }
        if(!A.areEqual(this.a, ((a0)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((a0)object0).b)) {
            return false;
        }
        return g0.A.equals-impl0(this.c, ((a0)object0).c) ? this.d == ((a0)object0).d && this.e == ((a0)object0).e && A.areEqual(this.f, ((a0)object0).f) : false;
    }

    public final ResolvedTextDirection getBidiRunDirection(int v) {
        return this.b.getBidiRunDirection(v);
    }

    public final l getBoundingBox(int v) {
        return this.b.getBoundingBox(v);
    }

    public final l getCursorRect(int v) {
        return this.b.getCursorRect(v);
    }

    public final boolean getDidOverflowHeight() {
        return this.b.getDidExceedMaxLines() || ((float)g0.A.getHeight-impl(this.c)) < this.b.getHeight();
    }

    public final boolean getDidOverflowWidth() {
        return ((float)g0.A.getWidth-impl(this.c)) < this.b.getWidth();
    }

    public final float getFirstBaseline() {
        return this.d;
    }

    // 去混淆评级： 低(20)
    public final boolean getHasVisualOverflow() {
        return this.getDidOverflowWidth() || this.getDidOverflowHeight();
    }

    public final float getHorizontalPosition(int v, boolean z) {
        return this.b.getHorizontalPosition(v, z);
    }

    public final float getLastBaseline() {
        return this.e;
    }

    public final Z getLayoutInput() {
        return this.a;
    }

    public final float getLineBaseline(int v) {
        return this.b.getLineBaseline(v);
    }

    public final float getLineBottom(int v) {
        return this.b.getLineBottom(v);
    }

    public final int getLineCount() {
        return this.b.getLineCount();
    }

    public final int getLineEnd(int v, boolean z) {
        return this.b.getLineEnd(v, z);
    }

    public static int getLineEnd$default(a0 a00, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        return a00.getLineEnd(v, z);
    }

    public final int getLineForOffset(int v) {
        return this.b.getLineForOffset(v);
    }

    public final int getLineForVerticalPosition(float f) {
        return this.b.getLineForVerticalPosition(f);
    }

    public final float getLineLeft(int v) {
        return this.b.getLineLeft(v);
    }

    public final float getLineRight(int v) {
        return this.b.getLineRight(v);
    }

    public final int getLineStart(int v) {
        return this.b.getLineStart(v);
    }

    public final float getLineTop(int v) {
        return this.b.getLineTop(v);
    }

    public final MultiParagraph getMultiParagraph() {
        return this.b;
    }

    public final int getOffsetForPosition-k-4lQ0M(long v) {
        return this.b.getOffsetForPosition-k-4lQ0M(v);
    }

    public final ResolvedTextDirection getParagraphDirection(int v) {
        return this.b.getParagraphDirection(v);
    }

    public final U0 getPathForRange(int v, int v1) {
        return this.b.getPathForRange(v, v1);
    }

    public final List getPlaceholderRects() {
        return this.f;
    }

    public final long getSize-YbymL2g() {
        return this.c;
    }

    public final long getWordBoundary--jx7JFs(int v) {
        return this.b.getWordBoundary--jx7JFs(v);
    }

    @Override
    public int hashCode() {
        return this.f.hashCode() + e.a(this.e, e.a(this.d, (g0.A.hashCode-impl(this.c) + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F) * 0x1F, 0x1F), 0x1F);
    }

    public final boolean isLineEllipsized(int v) {
        return this.b.isLineEllipsized(v);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TextLayoutResult(layoutInput=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", multiParagraph=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", size=");
        stringBuilder0.append(g0.A.toString-impl(this.c));
        stringBuilder0.append(", firstBaseline=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", lastBaseline=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", placeholderRects=");
        return a.u(stringBuilder0, this.f, ')');
    }
}

