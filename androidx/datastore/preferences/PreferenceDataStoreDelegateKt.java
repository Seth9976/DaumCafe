package androidx.datastore.preferences;

import S0.b;
import U7.l;
import X7.f;
import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;

public abstract class PreferenceDataStoreDelegateKt {
    public static final f preferencesDataStore(String s, b b0, l l0, V v0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(l0, "produceMigrations");
        A.checkNotNullParameter(v0, "scope");
        return new PreferenceDataStoreSingletonDelegate(s, b0, l0, v0);
    }

    public static f preferencesDataStore$default(String s, b b0, l l0, V v0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            b0 = null;
        }
        if((v1 & 4) != 0) {
            l0 = androidx.datastore.preferences.PreferenceDataStoreDelegateKt.preferencesDataStore.1.INSTANCE;
        }
        if((v1 & 8) != 0) {
            v0 = W.CoroutineScope(j0.getIO().plus(o1.SupervisorJob$default(null, 1, null)));
        }
        return PreferenceDataStoreDelegateKt.preferencesDataStore(s, b0, l0, v0);

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/content/Context;", "it", "", "Landroidx/datastore/core/g;", "Landroidx/datastore/preferences/core/e;", "invoke", "(Landroid/content/Context;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.datastore.preferences.PreferenceDataStoreDelegateKt.preferencesDataStore.1 extends Lambda implements l {
            public static final androidx.datastore.preferences.PreferenceDataStoreDelegateKt.preferencesDataStore.1 INSTANCE;

            static {
                androidx.datastore.preferences.PreferenceDataStoreDelegateKt.preferencesDataStore.1.INSTANCE = new androidx.datastore.preferences.PreferenceDataStoreDelegateKt.preferencesDataStore.1();
            }

            public androidx.datastore.preferences.PreferenceDataStoreDelegateKt.preferencesDataStore.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Context)object0));
            }

            public final List invoke(Context context0) {
                A.checkNotNullParameter(context0, "it");
                return h0.emptyList();
            }
        }

    }
}

