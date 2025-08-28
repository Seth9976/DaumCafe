package net.daum.android.cafe.util.setting;

import U7.l;
import android.content.Context;
import androidx.compose.ui.contentcapture.a;
import androidx.datastore.preferences.o;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;

public final class g implements l {
    public final i b;

    public g(i i0) {
        super();
        this.b = i0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((Context)object0), "it");
        return f0.listOf(o.SharedPreferencesMigration(((Context)object0), a.p(((Context)object0).getPackageName(), "_preferences"), j.INSTANCE.getKeysToMigrateBy(this.b.a)));
    }
}

