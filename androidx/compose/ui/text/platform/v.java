package androidx.compose.ui.text.platform;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import androidx.compose.ui.text.g;
import androidx.compose.ui.text.o0;
import androidx.compose.ui.text.q;
import androidx.compose.ui.text.r;
import java.util.WeakHashMap;

public final class v {
    public static final int $stable = 8;
    public final WeakHashMap a;
    public final WeakHashMap b;
    public final WeakHashMap c;

    public v() {
        super();
        this.a = new WeakHashMap();
        this.b = new WeakHashMap();
        this.c = new WeakHashMap();
    }

    public final ClickableSpan toClickableSpan(g g0) {
        WeakHashMap weakHashMap0 = this.c;
        Object object0 = weakHashMap0.get(g0);
        if(object0 == null) {
            object0 = new k(((r)g0.getItem()));
            weakHashMap0.put(g0, object0);
        }
        return (ClickableSpan)object0;
    }

    public final URLSpan toURLSpan(g g0) {
        WeakHashMap weakHashMap0 = this.b;
        Object object0 = weakHashMap0.get(g0);
        if(object0 == null) {
            object0 = new URLSpan(((q)g0.getItem()).getUrl());
            weakHashMap0.put(g0, object0);
        }
        return (URLSpan)object0;
    }

    public final URLSpan toURLSpan(o0 o00) {
        WeakHashMap weakHashMap0 = this.a;
        Object object0 = weakHashMap0.get(o00);
        if(object0 == null) {
            object0 = new URLSpan(o00.getUrl());
            weakHashMap0.put(o00, object0);
        }
        return (URLSpan)object0;
    }
}

