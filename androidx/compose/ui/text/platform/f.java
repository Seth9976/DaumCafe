package androidx.compose.ui.text.platform;

import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.w;
import androidx.compose.ui.text.z;
import g0.d;
import g0.e;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class f {
    @kotlin.f
    public static final w ActualParagraph(String s, k0 k00, List list0, List list1, int v, boolean z, float f, e e0, p p0) {
        return new AndroidParagraph(new AndroidParagraphIntrinsics(s, k00, list0, list1, m.createFontFamilyResolver(p0), e0), v, z, d.Constraints$default(0, B.ceilToInt(f), 0, 0, 13, null), null);
    }

    public static final w ActualParagraph--hBUhpc(z z0, int v, boolean z1, long v1) {
        A.checkNotNull(z0, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidParagraphIntrinsics");
        return new AndroidParagraph(((AndroidParagraphIntrinsics)z0), v, z1, v1, null);
    }

    public static final w ActualParagraph-O3s9Psw(String s, k0 k00, List list0, List list1, int v, boolean z, long v1, e e0, s s1) {
        return new AndroidParagraph(new AndroidParagraphIntrinsics(s, k00, list0, list1, s1, e0), v, z, v1, null);
    }
}

