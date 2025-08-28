package net.daum.android.cafe.extension;

import U7.l;
import android.content.Context;
import androidx.compose.ui.semantics.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.select.fragment.adapter.type.a;

public abstract class h {
    public static final int $stable;
    public final Integer a;

    public h(Integer integer0, int v, s s0) {
        if((v & 1) != 0) {
            integer0 = null;
        }
        this(integer0, null);
    }

    public h(Integer integer0, s s0) {
        super();
        this.a = integer0;
    }

    public String actionLabel(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Integer integer0 = this.getActionLabel();
        return integer0 == null ? null : context0.getString(integer0.intValue());
    }

    public final e customAction(Context context0, l l0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "onAction");
        String s = this.actionLabel(context0);
        return s == null ? null : new e(s, new a(2, l0, this));
    }

    public String description(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return null;
    }

    public Integer getActionLabel() {
        return this.a;
    }
}

