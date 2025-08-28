package net.daum.android.cafe.extension;

import Fa.v;
import U7.l;
import android.content.Context;
import androidx.compose.ui.n;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final w cafeSemantics(w w0, Context context0, List list0, l l0) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(list0, "properties");
        A.checkNotNullParameter(l0, "onAction");
        return n.composed$default(w0, null, new v(list0, 3, context0, l0), 1, null);
    }
}

