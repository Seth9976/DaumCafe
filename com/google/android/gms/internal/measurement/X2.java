package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import java.util.Map;
import jeb.synthetic.TWR;

public final class x2 implements y2 {
    public x2() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.y2
    public final String zza(ContentResolver contentResolver0, String s) {
        String s1;
        Cursor cursor0 = contentResolver0.query(q2.zza, null, null, new String[]{s}, null);
        try {
            if(cursor0 == null) {
                throw new zzgb("Failed to connect to GservicesProvider");
            }
            if(cursor0.moveToFirst()) {
                s1 = cursor0.getString(1);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
    label_9:
        cursor0.close();
        return s1;
    label_11:
        cursor0.close();
        return null;
    }

    @Override  // com.google.android.gms.internal.measurement.y2
    public final Map zza(ContentResolver contentResolver0, String[] arr_s, v2 v20) {
        Map map0;
        Cursor cursor0 = contentResolver0.query(q2.zzb, null, null, arr_s, null);
        try {
            if(cursor0 == null) {
                throw new zzgb("Failed to connect to GservicesProvider");
            }
            map0 = ((u2)v20).zza(cursor0.getCount());
            while(cursor0.moveToNext()) {
                map0.put(cursor0.getString(0), cursor0.getString(1));
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return map0;
    }
}

