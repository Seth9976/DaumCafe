package net.daum.android.cafe.util.setting;

import U7.l;
import androidx.datastore.core.CorruptionException;
import kotlin.jvm.internal.A;

public final class f implements l {
    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((CorruptionException)object0), "it");
        return androidx.datastore.preferences.core.f.createEmpty();
    }
}

