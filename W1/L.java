package W1;

import C1.d;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.e;
import androidx.work.impl.model.i;
import kotlin.jvm.internal.A;

public abstract class l {
    public static final int INITIAL_ID = 0;
    public static final String NEXT_ALARM_MANAGER_ID_KEY = "next_alarm_manager_id";
    public static final String NEXT_JOB_SCHEDULER_ID_KEY = "next_job_scheduler_id";
    public static final String PREFERENCE_FILE_KEY = "androidx.work.util.id";

    public static final int access$nextId(WorkDatabase workDatabase0, String s) {
        Long long0 = ((i)workDatabase0.preferenceDao()).getLongValue(s);
        int v = 0;
        int v1 = long0 == null ? 0 : ((int)(((long)long0)));
        if(v1 != 0x7FFFFFFF) {
            v = v1 + 1;
        }
        ((i)workDatabase0.preferenceDao()).insertPreference(new e(s, ((long)v)));
        return v1;
    }

    public static final void access$updatePreference(WorkDatabase workDatabase0, String s, int v) {
        ((i)workDatabase0.preferenceDao()).insertPreference(new e(s, ((long)v)));
    }

    public static final void migrateLegacyIdGenerator(Context context0, d d0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(d0, "sqLiteDatabase");
        SharedPreferences sharedPreferences0 = context0.getSharedPreferences("androidx.work.util.id", 0);
        if(sharedPreferences0.contains("next_job_scheduler_id") || sharedPreferences0.contains("next_job_scheduler_id")) {
            int v = sharedPreferences0.getInt("next_job_scheduler_id", 0);
            int v1 = sharedPreferences0.getInt("next_alarm_manager_id", 0);
            d0.beginTransaction();
            try {
                d0.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", v});
                d0.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", v1});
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
}

