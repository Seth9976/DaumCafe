package androidx.datastore.preferences;

import U7.a;
import android.content.Context;
import androidx.datastore.migrations.SharedPreferencesMigration;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.A;

public abstract class o {
    public static final LinkedHashSet a;

    static {
        o.a = new LinkedHashSet();
    }

    public static final SharedPreferencesMigration SharedPreferencesMigration(a a0) {
        A.checkNotNullParameter(a0, "produceSharedPreferences");
        return o.SharedPreferencesMigration$default(a0, null, 2, null);
    }

    public static final SharedPreferencesMigration SharedPreferencesMigration(a a0, Set set0) {
        A.checkNotNullParameter(a0, "produceSharedPreferences");
        A.checkNotNullParameter(set0, "keysToMigrate");
        return set0 == o.a ? new SharedPreferencesMigration(a0, null, new SharedPreferencesMigrationKt.getShouldRunMigration.1(set0, null), new SharedPreferencesMigrationKt.getMigrationFunction.1(null), 2, null) : new SharedPreferencesMigration(a0, set0, new SharedPreferencesMigrationKt.getShouldRunMigration.1(set0, null), new SharedPreferencesMigrationKt.getMigrationFunction.1(null));
    }

    public static final SharedPreferencesMigration SharedPreferencesMigration(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "sharedPreferencesName");
        return o.SharedPreferencesMigration$default(context0, s, null, 4, null);
    }

    public static final SharedPreferencesMigration SharedPreferencesMigration(Context context0, String s, Set set0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "sharedPreferencesName");
        A.checkNotNullParameter(set0, "keysToMigrate");
        return set0 == o.a ? new SharedPreferencesMigration(context0, s, null, new SharedPreferencesMigrationKt.getShouldRunMigration.1(set0, null), new SharedPreferencesMigrationKt.getMigrationFunction.1(null), 4, null) : new SharedPreferencesMigration(context0, s, set0, new SharedPreferencesMigrationKt.getShouldRunMigration.1(set0, null), new SharedPreferencesMigrationKt.getMigrationFunction.1(null));
    }

    public static SharedPreferencesMigration SharedPreferencesMigration$default(a a0, Set set0, int v, Object object0) {
        if((v & 2) != 0) {
            set0 = o.a;
        }
        return o.SharedPreferencesMigration(a0, set0);
    }

    public static SharedPreferencesMigration SharedPreferencesMigration$default(Context context0, String s, Set set0, int v, Object object0) {
        if((v & 4) != 0) {
            set0 = o.a;
        }
        return o.SharedPreferencesMigration(context0, s, set0);
    }

    public static final Set getMIGRATE_ALL_KEYS() {
        return o.a;
    }
}

