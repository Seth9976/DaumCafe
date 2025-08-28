package W1;

import C1.d;
import N5.a;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.S;
import androidx.lifecycle.Transformations;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.e;
import androidx.work.impl.model.i;

public final class t {
    public static final String CREATE_PREFERENCE = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))";
    public static final String INSERT_PREFERENCE = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";
    public static final String KEY_LAST_CANCEL_ALL_TIME_MS = "last_cancel_all_time_ms";
    public static final String KEY_RESCHEDULE_NEEDED = "reschedule_needed";
    public static final String PREFERENCES_FILE_NAME = "androidx.work.util.preferences";
    public final WorkDatabase a;

    public t(WorkDatabase workDatabase0) {
        super();
        this.a = workDatabase0;
    }

    public long getLastCancelAllTimeMillis() {
        Long long0 = ((i)this.a.preferenceDao()).getLongValue("last_cancel_all_time_ms");
        return long0 == null ? 0L : ((long)long0);
    }

    public S getLastCancelAllTimeMillisLiveData() {
        return Transformations.map(((i)this.a.preferenceDao()).getObservableLongValue("last_cancel_all_time_ms"), new a(2));
    }

    public long getLastForceStopEventMillis() {
        Long long0 = ((i)this.a.preferenceDao()).getLongValue("last_force_stop_ms");
        return long0 == null ? 0L : ((long)long0);
    }

    public boolean getNeedsReschedule() {
        Long long0 = ((i)this.a.preferenceDao()).getLongValue("reschedule_needed");
        return long0 != null && ((long)long0) == 1L;
    }

    public static void migrateLegacyPreferences(Context context0, d d0) {
        SharedPreferences sharedPreferences0 = context0.getSharedPreferences("androidx.work.util.preferences", 0);
        if(sharedPreferences0.contains("reschedule_needed") || sharedPreferences0.contains("last_cancel_all_time_ms")) {
            long v = 0L;
            long v1 = sharedPreferences0.getLong("last_cancel_all_time_ms", 0L);
            if(sharedPreferences0.getBoolean("reschedule_needed", false)) {
                v = 1L;
            }
            d0.beginTransaction();
            try {
                d0.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", v1});
                d0.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", v});
                sharedPreferences0.edit().clear().apply();
                d0.setTransactionSuccessful();
            }
            catch(Throwable throwable0) {
                d0.endTransaction();
                throw throwable0;
            }
            d0.endTransaction();
        }
    }

    public void setLastCancelAllTimeMillis(long v) {
        e e0 = new e("last_cancel_all_time_ms", v);
        ((i)this.a.preferenceDao()).insertPreference(e0);
    }

    public void setLastForceStopEventMillis(long v) {
        e e0 = new e("last_force_stop_ms", v);
        ((i)this.a.preferenceDao()).insertPreference(e0);
    }

    public void setNeedsReschedule(boolean z) {
        e e0 = new e("reschedule_needed", z);
        ((i)this.a.preferenceDao()).insertPreference(e0);
    }
}

