package com.google.android.gms.measurement.internal;

import B.e;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.f;
import com.google.android.gms.internal.measurement.D5;
import com.google.android.gms.internal.measurement.G6;
import com.google.android.gms.internal.measurement.I5;
import com.google.android.gms.internal.measurement.N1;
import com.google.android.gms.internal.measurement.O1;
import com.google.android.gms.internal.measurement.O6;
import com.google.android.gms.internal.measurement.Q3;
import com.google.android.gms.internal.measurement.S1;
import com.google.android.gms.internal.measurement.W1;
import com.google.android.gms.internal.measurement.X1;
import com.google.android.gms.internal.measurement.d1;
import com.google.android.gms.internal.measurement.e1;
import com.google.android.gms.internal.measurement.f2;
import com.google.android.gms.internal.measurement.j1;
import com.google.android.gms.internal.measurement.k1;
import com.google.android.gms.internal.measurement.u6;
import com.google.android.gms.internal.measurement.x5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jeb.synthetic.TWR;
import u4.s;
import y4.i;

public final class k extends p5 {
    public final q d;
    public final j5 e;
    public static final String[] f;
    public static final String[] g;
    public static final String[] h;
    public static final String[] i;
    public static final String[] j;
    public static final String[] k;
    public static final String[] l;
    public static final String[] m;
    public static final String[] n;
    public static final String[] o;

    static {
        k.f = new String[]{"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
        k.g = new String[]{"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
        k.h = new String[]{"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;"};
        k.i = new String[]{"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
        k.j = new String[]{"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
        k.k = new String[]{"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
        k.l = new String[]{"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
        k.m = new String[]{"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
        k.n = new String[]{"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;"};
        k.o = new String[]{"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};
    }

    public k(s5 s50) {
        super(s50);
        this.e = new j5(this.zzb());
        this.d = new q(this, this.zza());
    }

    public final SQLiteDatabase a() {
        this.zzt();
        try {
            return this.d.getWritableDatabase();
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzu().zza("Error opening database", sQLiteException0);
            throw sQLiteException0;
        }
    }

    public final long b(String s, String[] arr_s, long v) {
        long v1;
        SQLiteDatabase sQLiteDatabase0 = this.a();
        Cursor cursor0 = null;
        try {
            try {
                cursor0 = sQLiteDatabase0.rawQuery(s, arr_s);
                if(cursor0.moveToFirst()) {
                    v1 = cursor0.getLong(0);
                    goto label_12;
                }
                goto label_14;
            }
            catch(SQLiteException sQLiteException0) {
                this.zzj().zzg().zza("Database error", s, sQLiteException0);
                throw sQLiteException0;
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
    label_12:
        cursor0.close();
        return v1;
    label_14:
        cursor0.close();
        return v;
    }

    public final long b_() {
        long v;
        Cursor cursor0;
        try {
            try {
                cursor0 = null;
                cursor0 = this.a().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if(cursor0.moveToFirst()) {
                    v = cursor0.getLong(0);
                    goto label_13;
                }
                goto label_15;
            }
            catch(SQLiteException sQLiteException0) {
            }
            this.zzj().zzg().zza("Error querying raw events", sQLiteException0);
            if(cursor0 != null) {
                goto label_8;
            }
            return -1L;
        }
        catch(Throwable throwable0) {
            goto label_11;
        }
    label_8:
        cursor0.close();
        return -1L;
    label_11:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_13:
        cursor0.close();
        return v;
    label_15:
        cursor0.close();
        return -1L;
    }

    public final Object c(Cursor cursor0, int v) {
        int v1 = cursor0.getType(v);
        switch(v1) {
            case 0: {
                this.zzj().zzg().zza("Loaded invalid null value from database");
                return null;
            }
            case 1: {
                return cursor0.getLong(v);
            }
            case 2: {
                return cursor0.getDouble(v);
            }
            case 3: {
                return cursor0.getString(v);
            }
            case 4: {
                this.zzj().zzg().zza("Loaded invalid blob type value, ignoring it");
                return null;
            }
            default: {
                this.zzj().zzg().zza("Loaded invalid unknown value type, ignoring it", v1);
                return null;
            }
        }
    }

    public final long c_() {
        return this.b("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    public final String d(String s, String s1, String[] arr_s) {
        String s2;
        SQLiteDatabase sQLiteDatabase0 = this.a();
        Cursor cursor0 = null;
        try {
            try {
                cursor0 = sQLiteDatabase0.rawQuery(s, arr_s);
                if(cursor0.moveToFirst()) {
                    s2 = cursor0.getString(0);
                    goto label_12;
                }
                goto label_14;
            }
            catch(SQLiteException sQLiteException0) {
                this.zzj().zzg().zza("Database error", s, sQLiteException0);
                throw sQLiteException0;
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
    label_12:
        cursor0.close();
        return s2;
    label_14:
        cursor0.close();
        return s1;
    }

    public final long d_() {
        return this.b("select max(timestamp) from raw_events", null, 0L);
    }

    public final void e(ContentValues contentValues0) {
        try {
            SQLiteDatabase sQLiteDatabase0 = this.a();
            String s = contentValues0.getAsString("app_id");
            if(s == null) {
                this.zzj().zzh().zza("Value of the primary key is not set.", P1.c("app_id"));
                return;
            }
            if(((long)sQLiteDatabase0.update("consent_settings", contentValues0, "app_id = ?", new String[]{s})) == 0L && sQLiteDatabase0.insertWithOnConflict("consent_settings", null, contentValues0, 5) == -1L) {
                this.zzj().zzg().zza("Failed to insert/update table (got -1). key", P1.c("consent_settings"), P1.c("app_id"));
            }
            return;
        }
        catch(SQLiteException sQLiteException0) {
        }
        this.zzj().zzg().zza("Error storing into table. key", P1.c("consent_settings"), P1.c("app_id"), sQLiteException0);
    }

    public static void f(Object object0, ContentValues contentValues0) {
        s.checkNotEmpty("value");
        s.checkNotNull(object0);
        if(object0 instanceof String) {
            contentValues0.put("value", ((String)object0));
            return;
        }
        if(object0 instanceof Long) {
            contentValues0.put("value", ((Long)object0));
            return;
        }
        if(!(object0 instanceof Double)) {
            throw new IllegalArgumentException("Invalid value type");
        }
        contentValues0.put("value", ((Double)object0));
    }

    public final String f_() {
        String s;
        Cursor cursor0;
        SQLiteDatabase sQLiteDatabase0 = this.a();
        try {
            cursor0 = null;
            cursor0 = sQLiteDatabase0.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
        }
        catch(SQLiteException sQLiteException0) {
            goto label_7;
        }
        try {
            try {
                if(cursor0.moveToFirst()) {
                    s = cursor0.getString(0);
                    goto label_14;
                }
                goto label_16;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_7:
            this.zzj().zzg().zza("Database error getting next bundle app id", sQLiteException0);
            if(cursor0 != null) {
                goto label_9;
            }
            return null;
        }
        catch(Throwable throwable0) {
            goto label_12;
        }
    label_9:
        cursor0.close();
        return null;
    label_12:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_14:
        cursor0.close();
        return s;
    label_16:
        cursor0.close();
        return null;
    }

    public final void g(List list0) {
        this.zzt();
        this.zzak();
        s.checkNotNull(list0);
        s.checkNotZero(list0.size());
        if(!this.zza().getDatabasePath("google_app_measurement.db").exists()) {
            return;
        }
        String s = e.o("(", TextUtils.join(",", list0), ")");
        if(this.j("SELECT COUNT(1) FROM queue WHERE rowid IN " + s + " AND retry_count =  2147483647 LIMIT 1", null) > 0L) {
            this.zzj().zzu().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
        }
        try {
            this.a().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + s + " AND (retry_count IS NULL OR retry_count < 2147483647)");
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error incrementing retry count. error", sQLiteException0);
        }
    }

    public final boolean h(String s, int v, e1 e10) {
        this.zzak();
        this.zzt();
        s.checkNotEmpty(s);
        s.checkNotNull(e10);
        Integer integer0 = null;
        if(e10.zzf().isEmpty()) {
            R1 r10 = this.zzj().zzu();
            U1 u10 = P1.c(s);
            Integer integer1 = v;
            if(e10.zzl()) {
                integer0 = e10.zzb();
            }
            r10.zza("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", u10, integer1, String.valueOf(integer0));
            return false;
        }
        byte[] arr_b = e10.zzbv();
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("app_id", s);
        contentValues0.put("audience_id", v);
        contentValues0.put("filter_id", (e10.zzl() ? e10.zzb() : null));
        contentValues0.put("event_name", e10.zzf());
        contentValues0.put("session_scoped", (e10.zzm() ? Boolean.valueOf(e10.zzj()) : null));
        contentValues0.put("data", arr_b);
        try {
            if(this.a().insertWithOnConflict("event_filters", null, contentValues0, 5) == -1L) {
                this.zzj().zzg().zza("Failed to insert event filter (got -1). appId", P1.c(s));
                return true;
            }
            return true;
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing event filter. appId", P1.c(s), sQLiteException0);
            return false;
        }
    }

    public final boolean i(String s, int v, k1 k10) {
        this.zzak();
        this.zzt();
        s.checkNotEmpty(s);
        s.checkNotNull(k10);
        Integer integer0 = null;
        if(k10.zze().isEmpty()) {
            R1 r10 = this.zzj().zzu();
            U1 u10 = P1.c(s);
            Integer integer1 = v;
            if(k10.zzi()) {
                integer0 = k10.zza();
            }
            r10.zza("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", u10, integer1, String.valueOf(integer0));
            return false;
        }
        byte[] arr_b = k10.zzbv();
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("app_id", s);
        contentValues0.put("audience_id", v);
        contentValues0.put("filter_id", (k10.zzi() ? k10.zza() : null));
        contentValues0.put("property_name", k10.zze());
        contentValues0.put("session_scoped", (k10.zzj() ? Boolean.valueOf(k10.zzh()) : null));
        contentValues0.put("data", arr_b);
        try {
            if(this.a().insertWithOnConflict("property_filters", null, contentValues0, 5) == -1L) {
                this.zzj().zzg().zza("Failed to insert property filter (got -1). appId", P1.c(s));
                return false;
            }
            return true;
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing property filter. appId", P1.c(s), sQLiteException0);
            return false;
        }
    }

    public final long j(String s, String[] arr_s) {
        long v;
        SQLiteDatabase sQLiteDatabase0 = this.a();
        Cursor cursor0 = null;
        try {
            try {
                cursor0 = sQLiteDatabase0.rawQuery(s, arr_s);
                if(!cursor0.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                v = cursor0.getLong(0);
            }
            catch(SQLiteException sQLiteException0) {
                this.zzj().zzg().zza("Database error", s, sQLiteException0);
                throw sQLiteException0;
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return v;
    }

    public final void k(String s, ArrayList arrayList0) {
        s.checkNotEmpty(s);
        this.zzak();
        this.zzt();
        SQLiteDatabase sQLiteDatabase0 = this.a();
        try {
            long v = this.j("select count(1) from audience_filter_values where app_id=?", new String[]{s});
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Database error querying filters. appId", P1.c(s), sQLiteException0);
            return;
        }
        int v2 = Math.max(0, Math.min(2000, this.zze().zzb(s, D.zzaf)));
        if(v <= ((long)v2)) {
            return;
        }
        ArrayList arrayList1 = new ArrayList();
        for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
            Integer integer0 = (Integer)arrayList0.get(v1);
            if(integer0 == null) {
                return;
            }
            arrayList1.add(Integer.toString(((int)integer0)));
        }
        sQLiteDatabase0.delete("audience_filter_values", e.o("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ", e.o("(", TextUtils.join(",", arrayList1), ")"), " order by rowid desc limit -1 offset ?)"), new String[]{s, Integer.toString(v2)});
    }

    public final long l(String s) {
        long v1;
        s.checkNotEmpty(s);
        s.checkNotEmpty("first_open_count");
        this.zzt();
        this.zzak();
        SQLiteDatabase sQLiteDatabase0 = this.a();
        sQLiteDatabase0.beginTransaction();
        long v = 0L;
        try {
            v1 = this.b("select first_open_count from app2 where app_id=?", new String[]{s}, -1L);
            if(Long.compare(v1, -1L) == 0) {
                ContentValues contentValues0 = new ContentValues();
                contentValues0.put("app_id", s);
                contentValues0.put("first_open_count", 0);
                contentValues0.put("previous_install_count", 0);
                if(sQLiteDatabase0.insertWithOnConflict("app2", null, contentValues0, 5) == -1L) {
                    this.zzj().zzg().zza("Failed to insert column (got -1). appId", P1.c(s), "first_open_count");
                    goto label_15;
                }
                v1 = 0L;
            }
            goto label_21;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_33;
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
    label_15:
        sQLiteDatabase0.endTransaction();
        return -1L;
        try {
            v1 = 0L;
            goto label_21;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_33;
            try {
            label_21:
                ContentValues contentValues1 = new ContentValues();
                contentValues1.put("app_id", s);
                contentValues1.put("first_open_count", ((long)(v1 + 1L)));
                if(((long)sQLiteDatabase0.update("app2", contentValues1, "app_id = ?", new String[]{s})) == 0L) {
                    this.zzj().zzg().zza("Failed to update column (got 0). appId", P1.c(s), "first_open_count");
                    goto label_26;
                }
                goto label_28;
            }
            catch(SQLiteException sQLiteException1) {
                goto label_31;
            }
            catch(Throwable throwable0) {
                sQLiteDatabase0.endTransaction();
                throw throwable0;
            }
        label_26:
            sQLiteDatabase0.endTransaction();
            return -1L;
            try {
            label_28:
                sQLiteDatabase0.setTransactionSuccessful();
                goto label_39;
            }
            catch(SQLiteException sQLiteException1) {
            }
            catch(Throwable throwable0) {
                sQLiteDatabase0.endTransaction();
                throw throwable0;
            }
        label_31:
            sQLiteException0 = sQLiteException1;
            v = v1;
            try {
            label_33:
                this.zzj().zzg().zza("Error inserting column. appId", P1.c(s), "first_open_count", sQLiteException0);
            }
            catch(Throwable throwable0) {
                sQLiteDatabase0.endTransaction();
                throw throwable0;
            }
            sQLiteDatabase0.endTransaction();
            return v;
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
    label_39:
        sQLiteDatabase0.endTransaction();
        return v1;
    }

    public final Map m(String s, String s1) {
        Map map2;
        e1 e10;
        Map map1;
        this.zzak();
        this.zzt();
        s.checkNotEmpty(s);
        s.checkNotEmpty(s1);
        Map map0 = new f();
        SQLiteDatabase sQLiteDatabase0 = this.a();
        Cursor cursor0 = null;
        try {
            cursor0 = sQLiteDatabase0.query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{s, s1}, null, null, null);
            if(!cursor0.moveToFirst()) {
                map1 = Collections.emptyMap();
                goto label_10;
            }
            goto label_12;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_27;
        }
        catch(Throwable throwable0) {
            goto label_33;
        }
    label_10:
        cursor0.close();
        return map1;
        try {
            do {
            label_12:
                byte[] arr_b = cursor0.getBlob(1);
                try {
                    e10 = (e1)(((Q3)((d1)A5.f(e1.zzc(), arr_b)).zzah()));
                }
                catch(IOException iOException0) {
                    this.zzj().zzg().zza("Failed to merge filter. appId", P1.c(s), iOException0);
                    continue;
                }
                int v = cursor0.getInt(0);
                List list0 = (List)((f)map0).get(v);
                if(list0 == null) {
                    list0 = new ArrayList();
                    map0.put(v, list0);
                }
                list0.add(e10);
            }
            while(cursor0.moveToNext());
        }
        catch(SQLiteException sQLiteException0) {
            try {
            label_27:
                this.zzj().zzg().zza("Database error querying filters. appId", P1.c(s), sQLiteException0);
                map2 = Collections.emptyMap();
                if(cursor0 != null) {
                    goto label_30;
                }
                return map2;
            }
            catch(Throwable throwable0) {
                goto label_33;
            }
        label_30:
            cursor0.close();
            return map2;
        }
        catch(Throwable throwable0) {
        label_33:
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return map0;
    }

    public final Map n(String s, String s1) {
        Map map2;
        k1 k10;
        Map map1;
        this.zzak();
        this.zzt();
        s.checkNotEmpty(s);
        s.checkNotEmpty(s1);
        Map map0 = new f();
        SQLiteDatabase sQLiteDatabase0 = this.a();
        Cursor cursor0 = null;
        try {
            cursor0 = sQLiteDatabase0.query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{s, s1}, null, null, null);
            if(!cursor0.moveToFirst()) {
                map1 = Collections.emptyMap();
                goto label_10;
            }
            goto label_12;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_27;
        }
        catch(Throwable throwable0) {
            goto label_33;
        }
    label_10:
        cursor0.close();
        return map1;
        try {
            do {
            label_12:
                byte[] arr_b = cursor0.getBlob(1);
                try {
                    k10 = (k1)(((Q3)((j1)A5.f(k1.zzc(), arr_b)).zzah()));
                }
                catch(IOException iOException0) {
                    this.zzj().zzg().zza("Failed to merge filter", P1.c(s), iOException0);
                    continue;
                }
                int v = cursor0.getInt(0);
                List list0 = (List)((f)map0).get(v);
                if(list0 == null) {
                    list0 = new ArrayList();
                    map0.put(v, list0);
                }
                list0.add(k10);
            }
            while(cursor0.moveToNext());
        }
        catch(SQLiteException sQLiteException0) {
            try {
            label_27:
                this.zzj().zzg().zza("Database error querying filters. appId", P1.c(s), sQLiteException0);
                map2 = Collections.emptyMap();
                if(cursor0 != null) {
                    goto label_30;
                }
                return map2;
            }
            catch(Throwable throwable0) {
                goto label_33;
            }
        label_30:
            cursor0.close();
            return map2;
        }
        catch(Throwable throwable0) {
        label_33:
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return map0;
    }

    public final int zza(String s, String s1) {
        s.checkNotEmpty(s);
        s.checkNotEmpty(s1);
        this.zzt();
        this.zzak();
        try {
            return this.a().delete("conditional_properties", "app_id=? and name=?", new String[]{s, s1});
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error deleting conditional property", P1.c(s), this.zzi().g(s1), sQLiteException0);
            return 0;
        }
    }

    public final long zza(X1 x10) {
        this.zzt();
        this.zzak();
        s.checkNotNull(x10);
        s.checkNotEmpty(x10.zzx());
        byte[] arr_b = x10.zzbv();
        long v = this.g_().b(arr_b);
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("app_id", x10.zzx());
        contentValues0.put("metadata_fingerprint", v);
        contentValues0.put("metadata", arr_b);
        try {
            this.a().insertWithOnConflict("raw_events_metadata", null, contentValues0, 4);
            return v;
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing raw event metadata. appId", P1.c(x10.zzx()), sQLiteException0);
            throw sQLiteException0;
        }
    }

    public final long zza(String s) {
        s.checkNotEmpty(s);
        this.zzt();
        this.zzak();
        try {
            return (long)this.a().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{s, String.valueOf(Math.max(0, Math.min(1000000, this.zze().zzb(s, D.zzp))))});
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error deleting over the limit events. appId", P1.c(s), sQLiteException0);
            return 0L;
        }
    }

    public final Pair zza(String s, Long long0) {
        Pair pair0;
        O1 o10;
        Long long1;
        Cursor cursor0;
        this.zzt();
        this.zzak();
        try {
            cursor0 = null;
            cursor0 = this.a().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{s, String.valueOf(long0)});
            goto label_8;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_23;
        }
        catch(Throwable throwable0) {
        }
        TWR.safeClose$NT(null, throwable0);
        throw throwable0;
        try {
        label_8:
            if(!cursor0.moveToFirst()) {
                this.zzj().zzp().zza("Main event not found");
                goto label_10;
            }
            goto label_12;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_23;
        }
        catch(Throwable throwable0) {
            goto label_28;
        }
    label_10:
        cursor0.close();
        return null;
        try {
        label_12:
            byte[] arr_b = cursor0.getBlob(0);
            long1 = cursor0.getLong(1);
            try {
                o10 = (O1)(((Q3)((N1)A5.f(O1.zze(), arr_b)).zzah()));
                goto label_20;
            }
            catch(IOException iOException0) {
            }
            this.zzj().zzg().zza("Failed to merge main event. appId, eventId", P1.c(s), long0, iOException0);
        }
        catch(SQLiteException sQLiteException0) {
            goto label_23;
        }
        catch(Throwable throwable0) {
            goto label_28;
        }
        cursor0.close();
        return null;
        try {
            try {
            label_20:
                pair0 = Pair.create(o10, long1);
                goto label_30;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_23:
            this.zzj().zzg().zza("Error selecting main event", sQLiteException0);
            if(cursor0 != null) {
                goto label_25;
            }
            return null;
        }
        catch(Throwable throwable0) {
            goto label_28;
        }
    label_25:
        cursor0.close();
        return null;
    label_28:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_30:
        cursor0.close();
        return pair0;
    }

    public final p zza(long v, String s, long v1, boolean z, boolean z1, boolean z2, boolean z3, boolean z4) {
        s.checkNotEmpty(s);
        this.zzt();
        this.zzak();
        String[] arr_s = {s};
        p p0 = new p();
        Cursor cursor0 = null;
        try {
            SQLiteDatabase sQLiteDatabase0 = this.a();
            cursor0 = sQLiteDatabase0.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{s}, null, null, null);
            if(cursor0.moveToFirst()) {
                if(cursor0.getLong(0) == v) {
                    p0.b = cursor0.getLong(1);
                    p0.a = cursor0.getLong(2);
                    p0.c = cursor0.getLong(3);
                    p0.d = cursor0.getLong(4);
                    p0.e = cursor0.getLong(5);
                }
                if(z) {
                    p0.b += v1;
                }
                if(z1) {
                    p0.a += v1;
                }
                if(z2) {
                    p0.c += v1;
                }
                if(z3) {
                    p0.d += v1;
                }
                if(z4) {
                    p0.e += v1;
                }
                ContentValues contentValues0 = new ContentValues();
                contentValues0.put("day", v);
                contentValues0.put("daily_public_events_count", p0.a);
                contentValues0.put("daily_events_count", p0.b);
                contentValues0.put("daily_conversions_count", p0.c);
                contentValues0.put("daily_error_events_count", p0.d);
                contentValues0.put("daily_realtime_events_count", p0.e);
                sQLiteDatabase0.update("apps", contentValues0, "app_id=?", arr_s);
                goto label_33;
            }
            goto label_35;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_38;
        }
        catch(Throwable throwable0) {
            goto label_43;
        }
    label_33:
        cursor0.close();
        return p0;
        try {
            try {
            label_35:
                this.zzj().zzu().zza("Not updating daily counts, app is not known. appId", P1.c(s));
                goto label_45;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_38:
            this.zzj().zzg().zza("Error updating daily counts. appId", P1.c(s), sQLiteException0);
            if(cursor0 != null) {
                goto label_40;
            }
            return p0;
        }
        catch(Throwable throwable0) {
            goto label_43;
        }
    label_40:
        cursor0.close();
        return p0;
    label_43:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_45:
        cursor0.close();
        return p0;
    }

    public final p zza(long v, String s, boolean z, boolean z1, boolean z2, boolean z3, boolean z4) {
        return this.zza(v, s, 1L, false, false, z2, false, z4);
    }

    public final String zza(long v) {
        String s;
        Cursor cursor0;
        this.zzt();
        this.zzak();
        try {
            cursor0 = null;
            cursor0 = this.a().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(v)});
            goto label_8;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_15;
        }
        catch(Throwable throwable0) {
        }
        TWR.safeClose$NT(null, throwable0);
        throw throwable0;
        try {
        label_8:
            if(!cursor0.moveToFirst()) {
                this.zzj().zzp().zza("No expired configs for apps with pending events");
                goto label_10;
            }
            goto label_12;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_15;
        }
        catch(Throwable throwable0) {
            goto label_20;
        }
    label_10:
        cursor0.close();
        return null;
        try {
            try {
            label_12:
                s = cursor0.getString(0);
                goto label_22;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_15:
            this.zzj().zzg().zza("Error selecting expired configs", sQLiteException0);
            if(cursor0 != null) {
                goto label_17;
            }
            return null;
        }
        catch(Throwable throwable0) {
            goto label_20;
        }
    label_17:
        cursor0.close();
        return null;
    label_20:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_22:
        cursor0.close();
        return s;
    }

    public final List zza(String s, int v, int v1) {
        List list2;
        List list1;
        long v5;
        W1 w10;
        byte[] arr_b1;
        List list0;
        this.zzt();
        this.zzak();
        s.checkArgument(v > 0);
        s.checkArgument(v1 > 0);
        s.checkNotEmpty(s);
        Cursor cursor0 = null;
        try {
            cursor0 = this.a().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{s}, null, null, "rowid", String.valueOf(v));
            if(cursor0.moveToFirst()) {
                list0 = new ArrayList();
                int v2 = 0;
                while(true) {
                    long v3 = cursor0.getLong(0);
                    try {
                        byte[] arr_b = cursor0.getBlob(1);
                        arr_b1 = this.g_().I(arr_b);
                    }
                    catch(IOException iOException0) {
                        this.zzj().zzg().zza("Failed to unzip queued bundle. appId", P1.c(s), iOException0);
                        goto label_49;
                    }
                    if(!((ArrayList)list0).isEmpty()) {
                        if(arr_b1.length + v2 <= v1) {
                            goto label_19;
                        }
                        goto label_50;
                    }
                    try {
                    label_19:
                        w10 = (W1)A5.f(X1.zzu(), arr_b1);
                    }
                    catch(IOException iOException1) {
                        this.zzj().zzg().zza("Failed to merge queued bundle. appId", P1.c(s), iOException1);
                        goto label_49;
                    }
                    if(D5.zza() && this.zze().zza(D.zzcq) && !((ArrayList)list0).isEmpty()) {
                        X1 x10 = (X1)((Pair)((ArrayList)list0).get(0)).first;
                        X1 x11 = (X1)(((Q3)w10.zzah()));
                        if(!x10.zzac().equals(x11.zzac()) || !x10.zzab().equals(x11.zzab()) || x10.zzas() != x11.zzas() || !x10.zzad().equals(x11.zzad())) {
                            goto label_50;
                        }
                        long v4 = -1L;
                        Iterator iterator0 = x10.zzaq().iterator();
                        while(true) {
                            v5 = -1L;
                            if(!iterator0.hasNext()) {
                                break;
                            }
                            Object object0 = iterator0.next();
                            f2 f20 = (f2)object0;
                            if("_npa".equals(f20.zzg())) {
                                v4 = f20.zzc();
                                break;
                            }
                        }
                        for(Object object1: x11.zzaq()) {
                            f2 f21 = (f2)object1;
                            if("_npa".equals(f21.zzg())) {
                                v5 = f21.zzc();
                                break;
                            }
                            if(false) {
                                break;
                            }
                        }
                        if(v4 == v5) {
                            goto label_45;
                        }
                        goto label_50;
                    }
                label_45:
                    if(!cursor0.isNull(2)) {
                        w10.zzh(cursor0.getInt(2));
                    }
                    v2 += arr_b1.length;
                    ((ArrayList)list0).add(Pair.create(((X1)(((Q3)w10.zzah()))), v3));
                label_49:
                    if(cursor0.moveToNext() && v2 <= v1) {
                        continue;
                    }
                    goto label_50;
                }
            }
            goto label_52;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_55;
        }
        catch(Throwable throwable0) {
            goto label_61;
        }
    label_50:
        cursor0.close();
        return list0;
        try {
            try {
            label_52:
                list1 = Collections.emptyList();
                goto label_63;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_55:
            this.zzj().zzg().zza("Error querying bundles. appId", P1.c(s), sQLiteException0);
            list2 = Collections.emptyList();
            if(cursor0 != null) {
                goto label_58;
            }
            return list2;
        }
        catch(Throwable throwable0) {
            goto label_61;
        }
    label_58:
        cursor0.close();
        return list2;
    label_61:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_63:
        cursor0.close();
        return list1;
    }

    public final List zza(String s, String s1, String s2) {
        s.checkNotEmpty(s);
        this.zzt();
        this.zzak();
        ArrayList arrayList0 = new ArrayList(3);
        arrayList0.add(s);
        StringBuilder stringBuilder0 = new StringBuilder("app_id=?");
        if(!TextUtils.isEmpty(s1)) {
            arrayList0.add(s1);
            stringBuilder0.append(" and origin=?");
        }
        if(!TextUtils.isEmpty(s2)) {
            arrayList0.add(s2 + "*");
            stringBuilder0.append(" and name glob ?");
        }
        return this.zza(stringBuilder0.toString(), ((String[])arrayList0.toArray(new String[arrayList0.size()])));
    }

    public final List zza(String s, String[] arr_s) {
        List list1;
        this.zzt();
        this.zzak();
        List list0 = new ArrayList();
        Cursor cursor0 = null;
        try {
            cursor0 = this.a().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, s, arr_s, null, null, "rowid", "1001");
            if(cursor0.moveToFirst()) {
                while(true) {
                    if(((ArrayList)list0).size() >= 1000) {
                        goto label_25;
                    }
                    boolean z = false;
                    String s1 = cursor0.getString(0);
                    String s2 = cursor0.getString(1);
                    String s3 = cursor0.getString(2);
                    Object object0 = this.c(cursor0, 3);
                    if(cursor0.getInt(4) != 0) {
                        z = true;
                    }
                    String s4 = cursor0.getString(5);
                    long v = cursor0.getLong(6);
                    Parcelable parcelable0 = this.g_().d(cursor0.getBlob(7), zzbe.CREATOR);
                    long v1 = cursor0.getLong(8);
                    Parcelable parcelable1 = this.g_().d(cursor0.getBlob(9), zzbe.CREATOR);
                    long v2 = cursor0.getLong(10);
                    long v3 = cursor0.getLong(11);
                    Parcelable parcelable2 = this.g_().d(cursor0.getBlob(12), zzbe.CREATOR);
                    ((ArrayList)list0).add(new zzae(s1, s2, new zznb(v2, object0, s3, s2), v1, z, s4, ((zzbe)parcelable0), v, ((zzbe)parcelable1), v3, ((zzbe)parcelable2)));
                    if(!cursor0.moveToNext()) {
                        goto label_24;
                    }
                }
            }
            goto label_38;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_28;
        }
        catch(Throwable throwable0) {
            goto label_34;
        }
    label_24:
        goto label_36;
        try {
            try {
            label_25:
                this.zzj().zzg().zza("Read more than the max allowed conditional properties, ignoring extra", 1000);
                goto label_36;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_28:
            this.zzj().zzg().zza("Error querying conditional user property value", sQLiteException0);
            list1 = Collections.emptyList();
            if(cursor0 != null) {
                goto label_31;
            }
            return list1;
        }
        catch(Throwable throwable0) {
            goto label_34;
        }
    label_31:
        cursor0.close();
        return list1;
    label_34:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_36:
        cursor0.close();
        return list0;
    label_38:
        cursor0.close();
        return list0;
    }

    public final void zza(Z1 z10) {
        s.checkNotNull(z10);
        this.zzt();
        this.zzak();
        String s = z10.zzx();
        s.checkNotNull(s);
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("app_id", s);
        contentValues0.put("app_instance_id", z10.zzy());
        contentValues0.put("gmp_app_id", z10.zzac());
        contentValues0.put("resettable_device_id_hash", z10.zzae());
        contentValues0.put("last_bundle_index", z10.zzq());
        contentValues0.put("last_bundle_start_timestamp", z10.zzr());
        contentValues0.put("last_bundle_end_timestamp", z10.zzp());
        contentValues0.put("app_version", z10.zzaa());
        contentValues0.put("app_store", z10.zzz());
        contentValues0.put("gmp_version", z10.zzo());
        contentValues0.put("dev_cert_hash", z10.zzl());
        contentValues0.put("measurement_enabled", Boolean.valueOf(z10.zzal()));
        contentValues0.put("day", z10.zzk());
        contentValues0.put("daily_public_events_count", z10.zzi());
        contentValues0.put("daily_events_count", z10.zzh());
        contentValues0.put("daily_conversions_count", z10.zzf());
        contentValues0.put("config_fetched_time", z10.zze());
        contentValues0.put("failed_config_fetch_time", z10.zzn());
        contentValues0.put("app_version_int", z10.zzc());
        contentValues0.put("firebase_instance_id", z10.zzab());
        contentValues0.put("daily_error_events_count", z10.zzg());
        contentValues0.put("daily_realtime_events_count", z10.zzj());
        contentValues0.put("health_monitor_sample", z10.zzad());
        contentValues0.put("android_id", z10.zzb());
        contentValues0.put("adid_reporting_enabled", Boolean.valueOf(z10.zzak()));
        contentValues0.put("admob_app_id", z10.zzv());
        contentValues0.put("dynamite_version", z10.zzm());
        contentValues0.put("session_stitching_token", z10.zzaf());
        contentValues0.put("sgtm_upload_enabled", Boolean.valueOf(z10.zzan()));
        contentValues0.put("target_os_version", z10.zzt());
        contentValues0.put("session_stitching_token_hash", z10.zzs());
        if(u6.zza() && this.zze().zze(s, D.zzce)) {
            contentValues0.put("ad_services_version", z10.zza());
            contentValues0.put("attribution_eligibility_status", z10.zzd());
        }
        if(x5.zza() && this.zze().zze(s, D.zzcr)) {
            contentValues0.put("unmatched_first_open_without_ad_id", Boolean.valueOf(z10.zzao()));
        }
        if(O6.zza() && this.zze().zze(s, D.zzbt)) {
            contentValues0.put("sgtm_preview_key", z10.zzag());
        }
        List list0 = z10.zzah();
        if(list0 != null) {
            if(list0.isEmpty()) {
                this.zzj().zzu().zza("Safelisted events should not be an empty list. appId", s);
            }
            else {
                contentValues0.put("safelisted_events", TextUtils.join(",", list0));
            }
        }
        if(I5.zza() && this.zze().zza(D.zzbn) && !contentValues0.containsKey("safelisted_events")) {
            contentValues0.put("safelisted_events", null);
        }
        if(D5.zza() && this.zze().zze(s, D.zzcm)) {
            contentValues0.put("npa_metadata_value", z10.zzu());
        }
        try {
            SQLiteDatabase sQLiteDatabase0 = this.a();
            if(((long)sQLiteDatabase0.update("apps", contentValues0, "app_id = ?", new String[]{s})) == 0L && sQLiteDatabase0.insertWithOnConflict("apps", null, contentValues0, 5) == -1L) {
                this.zzj().zzg().zza("Failed to insert/update app (got -1). appId", P1.c(s));
            }
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing app. appId", P1.c(s), sQLiteException0);
        }
    }

    public final void zza(y y0) {
        s.checkNotNull(y0);
        this.zzt();
        this.zzak();
        ContentValues contentValues0 = new ContentValues();
        String s = y0.a;
        contentValues0.put("app_id", s);
        contentValues0.put("name", y0.b);
        contentValues0.put("lifetime_count", y0.c);
        contentValues0.put("current_bundle_count", y0.d);
        contentValues0.put("last_fire_timestamp", y0.f);
        contentValues0.put("last_bundled_timestamp", y0.g);
        contentValues0.put("last_bundled_day", y0.h);
        contentValues0.put("last_sampled_complex_event_id", y0.i);
        contentValues0.put("last_sampling_rate", y0.j);
        contentValues0.put("current_session_count", y0.e);
        contentValues0.put("last_exempt_from_sampling", (y0.k == null || !y0.k.booleanValue() ? null : 1L));
        try {
            if(this.a().insertWithOnConflict("events", null, contentValues0, 5) == -1L) {
                this.zzj().zzg().zza("Failed to insert/update event aggregates (got -1). appId", P1.c(s));
            }
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing event aggregates. appId", P1.c(s), sQLiteException0);
        }
    }

    public final void zza(String s, f3 f30) {
        s.checkNotNull(s);
        s.checkNotNull(f30);
        this.zzt();
        this.zzak();
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("app_id", s);
        contentValues0.put("consent_state", f30.zze());
        if(D5.zza() && this.zze().zza(D.zzcm)) {
            contentValues0.put("consent_source", f30.zza());
            this.e(contentValues0);
            return;
        }
        try {
            if(this.a().insertWithOnConflict("consent_settings", null, contentValues0, 5) == -1L) {
                this.zzj().zzg().zza("Failed to insert/update consent setting (got -1). appId", P1.c(s));
            }
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing consent setting. appId, error", P1.c(s), sQLiteException0);
        }
    }

    public final void zza(String s, t t0) {
        if(D5.zza() && this.zze().zza(D.zzcm)) {
            s.checkNotNull(s);
            s.checkNotNull(t0);
            this.zzt();
            this.zzak();
            ContentValues contentValues0 = new ContentValues();
            contentValues0.put("app_id", s);
            contentValues0.put("dma_consent_settings", t0.zzf());
            this.e(contentValues0);
        }
    }

    public final boolean zza(X1 x10, boolean z) {
        byte[] arr_b1;
        this.zzt();
        this.zzak();
        s.checkNotNull(x10);
        s.checkNotEmpty(x10.zzx());
        s.checkState(x10.zzbe());
        this.zzv();
        long v = ((i)this.zzb()).currentTimeMillis();
        if(x10.zzl() < v - h.zzm() || x10.zzl() > h.zzm() + v) {
            this.zzj().zzu().zza("Storing bundle outside of the max uploading time span. appId, now, timestamp", P1.c(x10.zzx()), v, x10.zzl());
        }
        byte[] arr_b = x10.zzbv();
        try {
            arr_b1 = this.g_().F(arr_b);
        }
        catch(IOException iOException0) {
            this.zzj().zzg().zza("Data loss. Failed to serialize bundle. appId", P1.c(x10.zzx()), iOException0);
            return false;
        }
        this.zzj().zzp().zza("Saving bundle, size", ((int)arr_b1.length));
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("app_id", x10.zzx());
        contentValues0.put("bundle_end_timestamp", x10.zzl());
        contentValues0.put("data", arr_b1);
        contentValues0.put("has_realtime", ((int)z));
        if(x10.zzbl()) {
            contentValues0.put("retry_count", x10.zzf());
        }
        try {
            if(this.a().insert("queue", null, contentValues0) == -1L) {
                this.zzj().zzg().zza("Failed to insert bundle (got -1). appId", P1.c(x10.zzx()));
                return false;
            }
            return true;
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing bundle. appId", P1.c(x10.zzx()), sQLiteException0);
            return false;
        }
    }

    public final boolean zza(E5 e50) {
        s.checkNotNull(e50);
        this.zzt();
        this.zzak();
        String s = e50.c;
        E5 e51 = this.zze(e50.a, s);
        String s1 = e50.b;
        String s2 = e50.a;
        if(e51 == null) {
            if(H5.M(s)) {
                if(this.j("select count(1) from user_attributes where app_id=? and name not like \'!_%\' escape \'!\'", new String[]{s2}) >= ((long)this.zze().zza(s2, D.zzag, 25, 100))) {
                    return false;
                }
            }
            else if(!"_npa".equals(s) && this.j("select count(1) from user_attributes where app_id=? and origin=? AND name like \'!_%\' escape \'!\'", new String[]{s2, s1}) >= 25L) {
                return false;
            }
        }
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("app_id", s2);
        contentValues0.put("origin", s1);
        contentValues0.put("name", s);
        contentValues0.put("set_timestamp", e50.d);
        k.f(e50.e, contentValues0);
        try {
            if(this.a().insertWithOnConflict("user_attributes", null, contentValues0, 5) == -1L) {
                this.zzj().zzg().zza("Failed to insert/update user property (got -1). appId", P1.c(s2));
                return true;
            }
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing user property. appId", P1.c(s2), sQLiteException0);
        }
        return true;
    }

    public final boolean zza(v v0, long v1, boolean z) {
        this.zzt();
        this.zzak();
        s.checkNotNull(v0);
        s.checkNotEmpty(v0.a);
        A5 a50 = this.g_();
        a50.getClass();
        N1 n10 = O1.zze().zza(v0.e);
        zzaz zzaz0 = v0.f;
        for(Object object0: zzaz0) {
            com.google.android.gms.internal.measurement.R1 r10 = S1.zze().zza(((String)object0));
            Object object1 = zzaz0.b.get(((String)object0));
            s.checkNotNull(object1);
            a50.s(r10, object1);
            n10.zza(r10);
        }
        byte[] arr_b = ((O1)(((Q3)n10.zzah()))).zzbv();
        ContentValues contentValues0 = new ContentValues();
        String s = v0.a;
        contentValues0.put("app_id", s);
        contentValues0.put("name", v0.b);
        contentValues0.put("timestamp", v0.d);
        contentValues0.put("metadata_fingerprint", v1);
        contentValues0.put("data", arr_b);
        contentValues0.put("realtime", ((int)z));
        try {
            if(this.a().insert("raw_events", null, contentValues0) == -1L) {
                this.zzj().zzg().zza("Failed to insert raw event (got -1). appId", P1.c(s));
                return false;
            }
            return true;
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing raw event. appId", P1.c(s), sQLiteException0);
            return false;
        }
    }

    public final boolean zza(zzae zzae0) {
        s.checkNotNull(zzae0);
        this.zzt();
        this.zzak();
        String s = zzae0.zza;
        s.checkNotNull(s);
        if(this.zze(s, zzae0.zzc.zza) == null && this.j("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{s}) >= 1000L) {
            return false;
        }
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("app_id", s);
        contentValues0.put("origin", zzae0.zzb);
        contentValues0.put("name", zzae0.zzc.zza);
        k.f(s.checkNotNull(zzae0.zzc.zza()), contentValues0);
        contentValues0.put("active", Boolean.valueOf(zzae0.zze));
        contentValues0.put("trigger_event_name", zzae0.zzf);
        contentValues0.put("trigger_timeout", zzae0.zzh);
        this.zzq();
        contentValues0.put("timed_out_event", H5.B(zzae0.zzg));
        contentValues0.put("creation_timestamp", zzae0.zzd);
        this.zzq();
        contentValues0.put("triggered_event", H5.B(zzae0.zzi));
        contentValues0.put("triggered_timestamp", zzae0.zzc.zzb);
        contentValues0.put("time_to_live", zzae0.zzj);
        this.zzq();
        contentValues0.put("expired_event", H5.B(zzae0.zzk));
        try {
            if(this.a().insertWithOnConflict("conditional_properties", null, contentValues0, 5) == -1L) {
                this.zzj().zzg().zza("Failed to insert/update conditional user property (got -1)", P1.c(s));
                return true;
            }
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing conditional user property", P1.c(s), sQLiteException0);
        }
        return true;
    }

    public final boolean zza(String s, zzmh zzmh0) {
        this.zzt();
        this.zzak();
        s.checkNotNull(zzmh0);
        s.checkNotEmpty(s);
        long v = ((i)this.zzb()).currentTimeMillis();
        long v1 = h.zzm();
        if(zzmh0.zzb >= v - v1) {
            long v2 = h.zzm();
            if(zzmh0.zzb > v2 + v) {
                this.zzj().zzu().zza("Storing trigger URI outside of the max retention time span. appId, now, timestamp", P1.c(s), v, zzmh0.zzb);
            }
        }
        else {
            this.zzj().zzu().zza("Storing trigger URI outside of the max retention time span. appId, now, timestamp", P1.c(s), v, zzmh0.zzb);
        }
        this.zzj().zzp().zza("Saving trigger URI");
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("app_id", s);
        contentValues0.put("trigger_uri", zzmh0.zza);
        contentValues0.put("source", zzmh0.zzc);
        contentValues0.put("timestamp_millis", zzmh0.zzb);
        try {
            if(this.a().insert("trigger_uris", null, contentValues0) == -1L) {
                this.zzj().zzg().zza("Failed to insert trigger URI (got -1). appId", P1.c(s));
                return false;
            }
            return true;
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing trigger URI. appId", P1.c(s), sQLiteException0);
            return false;
        }
    }

    public final boolean zza(String s, Long long0, long v, O1 o10) {
        this.zzt();
        this.zzak();
        s.checkNotNull(o10);
        s.checkNotEmpty(s);
        s.checkNotNull(long0);
        byte[] arr_b = o10.zzbv();
        this.zzj().zzp().zza("Saving complex main event, appId, data size", this.zzi().c(s), ((int)arr_b.length));
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("app_id", s);
        contentValues0.put("event_id", long0);
        contentValues0.put("children_to_process", v);
        contentValues0.put("main_event", arr_b);
        try {
            if(this.a().insertWithOnConflict("main_event_params", null, contentValues0, 5) == -1L) {
                this.zzj().zzg().zza("Failed to insert complex main event (got -1). appId", P1.c(s));
                return false;
            }
            return true;
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error storing complex main event. appId", P1.c(s), sQLiteException0);
            return false;
        }
    }

    public final long zzb(String s) {
        s.checkNotEmpty(s);
        return this.b("select count(1) from events where app_id=? and name not like \'!_%\' escape \'!\'", new String[]{s}, 0L);
    }

    public final List zzb(String s, String s1, String s2) {
        List list1;
        String s5;
        Object object0;
        long v;
        String s4;
        StringBuilder stringBuilder0;
        ArrayList arrayList0;
        s.checkNotEmpty(s);
        this.zzt();
        this.zzak();
        List list0 = new ArrayList();
        Cursor cursor0 = null;
        try {
            arrayList0 = new ArrayList(3);
            arrayList0.add(s);
            stringBuilder0 = new StringBuilder("app_id=?");
            if(TextUtils.isEmpty(s1)) {
                goto label_17;
            }
            else {
                goto label_13;
            }
            goto label_18;
        }
        catch(SQLiteException sQLiteException0) {
            String s3 = s1;
            goto label_46;
            try {
                try {
                label_13:
                    s3 = s1;
                    arrayList0.add(s3);
                    stringBuilder0.append(" and origin=?");
                    goto label_18;
                label_17:
                    s3 = s1;
                label_18:
                    if(!TextUtils.isEmpty(s2)) {
                        arrayList0.add(s2 + "*");
                        stringBuilder0.append(" and name glob ?");
                    }
                    Object[] arr_object = arrayList0.toArray(new String[arrayList0.size()]);
                    cursor0 = this.a().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, stringBuilder0.toString(), ((String[])arr_object), null, null, "rowid", "1001");
                    if(cursor0.moveToFirst()) {
                        while(true) {
                        label_24:
                            if(((ArrayList)list0).size() >= 1000) {
                                this.zzj().zzg().zza("Read more than the max allowed user properties, ignoring excess", 1000);
                            }
                            else {
                                s4 = cursor0.getString(0);
                                v = cursor0.getLong(1);
                                object0 = this.c(cursor0, 2);
                                s5 = cursor0.getString(3);
                                if(object0 == null) {
                                    goto label_32;
                                }
                                else {
                                    goto label_34;
                                }
                                goto label_35;
                            }
                            goto label_40;
                        }
                    }
                    goto label_54;
                }
                catch(SQLiteException sQLiteException0) {
                    goto label_46;
                }
                try {
                label_32:
                    this.zzj().zzg().zza("(2)Read invalid user property value, ignoring it", P1.c(s), s5, s2);
                    goto label_35;
                label_34:
                    ((ArrayList)list0).add(new E5(s, s5, s4, v, object0));
                label_35:
                    if(cursor0.moveToNext()) {
                        goto label_42;
                    }
                    goto label_40;
                }
                catch(SQLiteException sQLiteException0) {
                }
            }
            catch(Throwable throwable0) {
                goto label_52;
            }
            try {
            label_38:
                s3 = s5;
                goto label_46;
            }
            catch(SQLiteException sQLiteException0) {
                goto label_38;
            }
            catch(Throwable throwable0) {
                goto label_52;
            }
        label_40:
            cursor0.close();
            return list0;
            try {
                try {
                label_42:
                    s3 = s5;
                    goto label_24;
                }
                catch(SQLiteException sQLiteException0) {
                }
            label_46:
                this.zzj().zzg().zza("(2)Error querying user properties", P1.c(s), s3, sQLiteException0);
                list1 = Collections.emptyList();
                if(cursor0 != null) {
                    goto label_49;
                }
                return list1;
            }
            catch(Throwable throwable0) {
                goto label_52;
            }
        label_49:
            cursor0.close();
            return list1;
        }
        catch(Throwable throwable0) {
        label_52:
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
    label_54:
        cursor0.close();
        return list0;
    }

    public final Bundle zzc(String s) {
        Bundle bundle0;
        O1 o10;
        Cursor cursor0;
        this.zzt();
        this.zzak();
        try {
            cursor0 = null;
            cursor0 = this.a().rawQuery("select parameters from default_event_params where app_id=?", new String[]{s});
            goto label_8;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_23;
        }
        catch(Throwable throwable0) {
        }
        TWR.safeClose$NT(null, throwable0);
        throw throwable0;
        try {
        label_8:
            if(!cursor0.moveToFirst()) {
                this.zzj().zzp().zza("Default event parameters not found");
                goto label_10;
            }
            goto label_12;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_23;
        }
        catch(Throwable throwable0) {
            goto label_28;
        }
    label_10:
        cursor0.close();
        return null;
        try {
        label_12:
            byte[] arr_b = cursor0.getBlob(0);
            try {
                o10 = (O1)(((Q3)((N1)A5.f(O1.zze(), arr_b)).zzah()));
                goto label_19;
            }
            catch(IOException iOException0) {
            }
            this.zzj().zzg().zza("Failed to retrieve default event parameters. appId", P1.c(s), iOException0);
        }
        catch(SQLiteException sQLiteException0) {
            goto label_23;
        }
        catch(Throwable throwable0) {
            goto label_28;
        }
        cursor0.close();
        return null;
        try {
            try {
            label_19:
                this.g_();
                bundle0 = A5.zza(o10.zzh());
                goto label_30;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_23:
            this.zzj().zzg().zza("Error selecting default event parameters", sQLiteException0);
            if(cursor0 != null) {
                goto label_25;
            }
            return null;
        }
        catch(Throwable throwable0) {
            goto label_28;
        }
    label_25:
        cursor0.close();
        return null;
    label_28:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_30:
        cursor0.close();
        return bundle0;
    }

    public final zzae zzc(String s, String s1) {
        zzae zzae0;
        Cursor cursor0;
        s.checkNotEmpty(s);
        s.checkNotEmpty(s1);
        this.zzt();
        this.zzak();
        try {
            cursor0 = null;
            cursor0 = this.a().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{s, s1}, null, null, null);
            goto label_10;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_29;
        }
        catch(Throwable throwable0) {
        }
        TWR.safeClose$NT(null, throwable0);
        throw throwable0;
        try {
            try {
            label_10:
                if(cursor0.moveToFirst()) {
                    String s2 = cursor0.getString(0);
                    if(s2 == null) {
                        s2 = "";
                    }
                    Object object0 = this.c(cursor0, 1);
                    boolean z = cursor0.getInt(2) != 0;
                    String s3 = cursor0.getString(3);
                    long v = cursor0.getLong(4);
                    Parcelable parcelable0 = this.g_().d(cursor0.getBlob(5), zzbe.CREATOR);
                    long v1 = cursor0.getLong(6);
                    zzbe zzbe0 = (zzbe)this.g_().d(cursor0.getBlob(7), zzbe.CREATOR);
                    long v2 = cursor0.getLong(8);
                    long v3 = cursor0.getLong(9);
                    Parcelable parcelable1 = this.g_().d(cursor0.getBlob(10), zzbe.CREATOR);
                    zzae0 = new zzae(s, s2, new zznb(v2, object0, s1, s2), v1, z, s3, ((zzbe)parcelable0), v, zzbe0, v3, ((zzbe)parcelable1));
                    if(cursor0.moveToNext()) {
                        this.zzj().zzg().zza("Got multiple records for conditional property, expected one", P1.c(s), this.zzi().g(s1));
                    }
                    goto label_36;
                }
                goto label_38;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_29:
            this.zzj().zzg().zza("Error querying conditional property", P1.c(s), this.zzi().g(s1), sQLiteException0);
            if(cursor0 != null) {
                goto label_31;
            }
            return null;
        }
        catch(Throwable throwable0) {
            goto label_34;
        }
    label_31:
        cursor0.close();
        return null;
    label_34:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_36:
        cursor0.close();
        return zzae0;
    label_38:
        cursor0.close();
        return null;
    }

    @Override  // com.google.android.gms.measurement.internal.p5
    public final boolean zzc() {
        return false;
    }

    public final Z1 zzd(String s) {
        Boolean boolean0;
        Z1 z10;
        Cursor cursor0;
        s.checkNotEmpty(s);
        this.zzt();
        this.zzak();
        try {
            cursor0 = null;
            cursor0 = this.a().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key"}, "app_id=?", new String[]{s}, null, null, null);
            goto label_9;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_65;
        }
        catch(Throwable throwable0) {
        }
        TWR.safeClose$NT(null, throwable0);
        throw throwable0;
        try {
            try {
            label_9:
                if(cursor0.moveToFirst()) {
                    z10 = new Z1(this.b.l, s);
                    boolean z = false;
                    z10.zzb(cursor0.getString(0));
                    z10.zzf(cursor0.getString(1));
                    z10.zzh(cursor0.getString(2));
                    z10.zzo(cursor0.getLong(3));
                    z10.zzp(cursor0.getLong(4));
                    z10.zzn(cursor0.getLong(5));
                    z10.zzd(cursor0.getString(6));
                    z10.zzc(cursor0.getString(7));
                    z10.zzm(cursor0.getLong(8));
                    z10.zzj(cursor0.getLong(9));
                    z10.zzb(cursor0.isNull(10) || cursor0.getInt(10) != 0);
                    z10.zzi(cursor0.getLong(11));
                    z10.zzg(cursor0.getLong(12));
                    z10.zzf(cursor0.getLong(13));
                    z10.zzd(cursor0.getLong(14));
                    z10.zzc(cursor0.getLong(15));
                    z10.zzl(cursor0.getLong(16));
                    z10.zza((cursor0.isNull(17) ? 0xFFFFFFFF80000000L : ((long)cursor0.getInt(17))));
                    z10.zze(cursor0.getString(18));
                    z10.zze(cursor0.getLong(19));
                    z10.zzh(cursor0.getLong(20));
                    z10.zzg(cursor0.getString(21));
                    z10.zza(cursor0.isNull(23) || cursor0.getInt(23) != 0);
                    z10.zza(cursor0.getString(24));
                    z10.zzk((cursor0.isNull(25) ? 0L : cursor0.getLong(25)));
                    if(!cursor0.isNull(26)) {
                        z10.zza(Arrays.asList(cursor0.getString(26).split(",", -1)));
                    }
                    if(G6.zza() && (this.zze().zze(s, D.zzbr) || this.zze().zza(D.zzbp))) {
                        z10.zzi(cursor0.getString(28));
                    }
                    if(O6.zza() && this.zze().zza(D.zzbs)) {
                        z10.zzc(!cursor0.isNull(29) && cursor0.getInt(29) != 0);
                        if(this.zze().zza(D.zzbt)) {
                            z10.zzj(cursor0.getString(36));
                        }
                    }
                    z10.zzr(cursor0.getLong(30));
                    z10.zzq(cursor0.getLong(0x1F));
                    if(u6.zza() && this.zze().zze(s, D.zzce)) {
                        z10.zza(cursor0.getInt(0x20));
                        z10.zzb(cursor0.getLong(35));
                    }
                    if(x5.zza() && this.zze().zze(s, D.zzcr)) {
                        z10.zzd(!cursor0.isNull(33) && cursor0.getInt(33) != 0);
                    }
                    if(D5.zza() && this.zze().zze(s, D.zzcm)) {
                        if(cursor0.isNull(34)) {
                            boolean0 = null;
                        }
                        else {
                            if(cursor0.getInt(34) != 0) {
                                z = true;
                            }
                            boolean0 = Boolean.valueOf(z);
                        }
                        z10.zza(boolean0);
                    }
                    z10.zzai();
                    if(cursor0.moveToNext()) {
                        this.zzj().zzg().zza("Got multiple records for app, expected one. appId", P1.c(s));
                    }
                    goto label_72;
                }
                goto label_74;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_65:
            this.zzj().zzg().zza("Error querying app. appId", P1.c(s), sQLiteException0);
            if(cursor0 != null) {
                goto label_67;
            }
            return null;
        }
        catch(Throwable throwable0) {
            goto label_70;
        }
    label_67:
        cursor0.close();
        return null;
    label_70:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_72:
        cursor0.close();
        return z10;
    label_74:
        cursor0.close();
        return null;
    }

    public final y zzd(String s, String s1) {
        y y0;
        Boolean boolean0;
        Cursor cursor0;
        boolean z;
        s.checkNotEmpty(s);
        s.checkNotEmpty(s1);
        this.zzt();
        this.zzak();
        ArrayList arrayList0 = new ArrayList(Arrays.asList(new String[]{"lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count"}));
        try {
            z = false;
            cursor0 = null;
            cursor0 = this.a().query("events", ((String[])arrayList0.toArray(new String[0])), "app_id=? and name=?", new String[]{s, s1}, null, null, null);
            goto label_12;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_31;
        }
        catch(Throwable throwable0) {
        }
        TWR.safeClose$NT(null, throwable0);
        throw throwable0;
        try {
            try {
            label_12:
                if(cursor0.moveToFirst()) {
                    long v = cursor0.getLong(0);
                    long v1 = cursor0.getLong(1);
                    long v2 = cursor0.getLong(2);
                    long v3 = cursor0.isNull(3) ? 0L : cursor0.getLong(3);
                    Long long0 = cursor0.isNull(4) ? null : cursor0.getLong(4);
                    Long long1 = cursor0.isNull(5) ? null : cursor0.getLong(5);
                    Long long2 = cursor0.isNull(6) ? null : cursor0.getLong(6);
                    if(cursor0.isNull(7)) {
                        boolean0 = null;
                    }
                    else {
                        if(cursor0.getLong(7) == 1L) {
                            z = true;
                        }
                        boolean0 = Boolean.valueOf(z);
                    }
                    y0 = new y(s, s1, v, v1, (cursor0.isNull(8) ? 0L : cursor0.getLong(8)), v2, v3, long0, long1, long2, boolean0);
                    if(cursor0.moveToNext()) {
                        this.zzj().zzg().zza("Got multiple records for event aggregates, expected one. appId", P1.c(s));
                    }
                    goto label_38;
                }
                goto label_40;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_31:
            this.zzj().zzg().zza("Error querying events. appId", P1.c(s), this.zzi().c(s1), sQLiteException0);
            if(cursor0 != null) {
                goto label_33;
            }
            return null;
        }
        catch(Throwable throwable0) {
            goto label_36;
        }
    label_33:
        cursor0.close();
        return null;
    label_36:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_38:
        cursor0.close();
        return y0;
    label_40:
        cursor0.close();
        return null;
    }

    public final E5 zze(String s, String s1) {
        E5 e50;
        Cursor cursor0;
        s.checkNotEmpty(s);
        s.checkNotEmpty(s1);
        this.zzt();
        this.zzak();
        try {
            cursor0 = null;
            cursor0 = this.a().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{s, s1}, null, null, null);
            goto label_10;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_19;
        }
        catch(Throwable throwable0) {
        }
        TWR.safeClose$NT(null, throwable0);
        throw throwable0;
        try {
            try {
            label_10:
                if(cursor0.moveToFirst()) {
                    long v = cursor0.getLong(0);
                    Object object0 = this.c(cursor0, 1);
                    if(object0 != null) {
                        e50 = new E5(s, cursor0.getString(2), s1, v, object0);
                        if(cursor0.moveToNext()) {
                            this.zzj().zzg().zza("Got multiple records for user property, expected one. appId", P1.c(s));
                        }
                        goto label_26;
                    }
                    goto label_28;
                }
                goto label_30;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_19:
            this.zzj().zzg().zza("Error querying user property. appId", P1.c(s), this.zzi().g(s1), sQLiteException0);
            if(cursor0 != null) {
                goto label_21;
            }
            return null;
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
    label_21:
        cursor0.close();
        return null;
    label_24:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_26:
        cursor0.close();
        return e50;
    label_28:
        cursor0.close();
        return null;
    label_30:
        cursor0.close();
        return null;
    }

    public final m zze(String s) {
        m m0;
        String s2;
        String s1;
        byte[] arr_b;
        Cursor cursor0;
        s.checkNotEmpty(s);
        this.zzt();
        this.zzak();
        try {
            cursor0 = null;
            cursor0 = this.a().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{s}, null, null, null);
            goto label_9;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_21;
        }
        catch(Throwable throwable0) {
        }
        TWR.safeClose$NT(null, throwable0);
        throw throwable0;
        try {
        label_9:
            if(cursor0.moveToFirst()) {
                arr_b = cursor0.getBlob(0);
                s1 = cursor0.getString(1);
                s2 = cursor0.getString(2);
                if(cursor0.moveToNext()) {
                    this.zzj().zzg().zza("Got multiple records for app config, expected one. appId", P1.c(s));
                }
                goto label_15;
            }
            goto label_30;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_21;
        }
        catch(Throwable throwable0) {
            goto label_26;
        }
    label_15:
        if(arr_b == null) {
            cursor0.close();
            return null;
        }
        try {
            try {
                m0 = new m(arr_b, s1, s2);
                goto label_28;
            }
            catch(SQLiteException sQLiteException0) {
            }
        label_21:
            this.zzj().zzg().zza("Error querying remote config. appId", P1.c(s), sQLiteException0);
            if(cursor0 != null) {
                goto label_23;
            }
            return null;
        }
        catch(Throwable throwable0) {
            goto label_26;
        }
    label_23:
        cursor0.close();
        return null;
    label_26:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_28:
        cursor0.close();
        return m0;
    label_30:
        cursor0.close();
        return null;
    }

    public final t zzf(String s) {
        if(D5.zza() && this.zze().zza(D.zzcm)) {
            s.checkNotNull(s);
            this.zzt();
            this.zzak();
            return t.zza(this.d("select dma_consent_settings from consent_settings where app_id=? limit 1;", "", new String[]{s}));
        }
        return t.zza;
    }

    public final f3 zzg(String s) {
        Cursor cursor0;
        Object object0;
        n n0;
        s.checkNotNull(s);
        this.zzt();
        this.zzak();
        if(D5.zza() && this.zze().zza(D.zzcm)) {
            try {
                n0 = n.zza;
                object0 = null;
                cursor0 = null;
                cursor0 = this.a().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{s});
                goto label_11;
            }
            catch(SQLiteException sQLiteException0) {
                goto label_18;
            }
            catch(Throwable throwable0) {
            }
            goto label_24;
            try {
            label_11:
                if(!cursor0.moveToFirst()) {
                    this.zzj().zzp().zza("No data found");
                    goto label_13;
                }
                object0 = n0.zza(cursor0);
                goto label_27;
            }
            catch(SQLiteException sQLiteException0) {
                goto label_18;
            }
            catch(Throwable throwable0) {
                goto label_23;
            }
        label_13:
            cursor0.close();
            return f3.zza;
            try {
                try {
                    object0 = n0.zza(cursor0);
                    goto label_27;
                }
                catch(SQLiteException sQLiteException0) {
                }
            label_18:
                this.zzj().zzg().zza("Error querying database.", sQLiteException0);
                if(cursor0 != null) {
                    goto label_20;
                }
                return ((f3)object0) == null ? f3.zza : ((f3)object0);
            }
            catch(Throwable throwable0) {
                goto label_23;
            }
        label_20:
            cursor0.close();
            return f3.zza;
        label_23:
            object0 = cursor0;
        label_24:
            if(object0 != null) {
                ((Cursor)object0).close();
            }
            throw throwable0;
        label_27:
            cursor0.close();
            return ((f3)object0) == null ? f3.zza : ((f3)object0);
        }
        return f3.zza(this.d("select consent_state from consent_settings where app_id=? limit 1;", "G1", new String[]{s}));
    }

    public final List zzh(String s) {
        List list1;
        s.checkNotEmpty(s);
        this.zzt();
        this.zzak();
        List list0 = new ArrayList();
        Cursor cursor0 = null;
        try {
            cursor0 = this.a().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{s}, null, null, "rowid", null);
            if(cursor0.moveToFirst()) {
                do {
                    String s1 = cursor0.getString(0);
                    if(s1 == null) {
                        s1 = "";
                    }
                    long v = cursor0.getLong(1);
                    ((ArrayList)list0).add(new zzmh(cursor0.getInt(2), s1, v));
                }
                while(cursor0.moveToNext());
                goto label_23;
            }
            goto label_25;
        }
        catch(SQLiteException sQLiteException0) {
            try {
                try {
                }
                catch(SQLiteException sQLiteException0) {
                }
                this.zzj().zzg().zza("Error querying trigger uris. appId", P1.c(s), sQLiteException0);
                list1 = Collections.emptyList();
                if(cursor0 != null) {
                    goto label_18;
                }
                return list1;
            }
            catch(Throwable throwable0) {
                goto label_21;
            }
        label_18:
            cursor0.close();
            return list1;
        }
        catch(Throwable throwable0) {
        label_21:
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
    label_23:
        cursor0.close();
        return list0;
    label_25:
        cursor0.close();
        return list0;
    }

    public final void zzh(String s, String s1) {
        s.checkNotEmpty(s);
        s.checkNotEmpty(s1);
        this.zzt();
        this.zzak();
        try {
            this.a().delete("user_attributes", "app_id=? and name=?", new String[]{s, s1});
        }
        catch(SQLiteException sQLiteException0) {
            this.zzj().zzg().zza("Error deleting user property. appId", P1.c(s), this.zzi().g(s1), sQLiteException0);
        }
    }

    public final List zzi(String s) {
        List list1;
        s.checkNotEmpty(s);
        this.zzt();
        this.zzak();
        List list0 = new ArrayList();
        Cursor cursor0 = null;
        try {
            cursor0 = this.a().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{s}, null, null, "rowid", "1000");
            if(cursor0.moveToFirst()) {
                do {
                    String s1 = cursor0.getString(0);
                    String s2 = cursor0.getString(1);
                    if(s2 == null) {
                        s2 = "";
                    }
                    long v = cursor0.getLong(2);
                    Object object0 = this.c(cursor0, 3);
                    if(object0 == null) {
                        this.zzj().zzg().zza("Read invalid user property value, ignoring it. appId", P1.c(s));
                    }
                    else {
                        ((ArrayList)list0).add(new E5(s, s2, s1, v, object0));
                    }
                }
                while(cursor0.moveToNext());
                goto label_28;
            }
            goto label_30;
        }
        catch(SQLiteException sQLiteException0) {
            try {
                try {
                }
                catch(SQLiteException sQLiteException0) {
                }
                this.zzj().zzg().zza("Error querying user properties. appId", P1.c(s), sQLiteException0);
                list1 = Collections.emptyList();
                if(cursor0 != null) {
                    goto label_23;
                }
                return list1;
            }
            catch(Throwable throwable0) {
                goto label_26;
            }
        label_23:
            cursor0.close();
            return list1;
        }
        catch(Throwable throwable0) {
        label_26:
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
    label_28:
        cursor0.close();
        return list0;
    label_30:
        cursor0.close();
        return list0;
    }

    public final void zzp() {
        this.zzak();
        this.a().beginTransaction();
    }

    public final void zzu() {
        this.zzak();
        this.a().endTransaction();
    }

    public final void zzv() {
        this.zzt();
        this.zzak();
        if(!this.zza().getDatabasePath("google_app_measurement.db").exists()) {
            return;
        }
        long v = this.zzn().zza.zza();
        long v1 = ((i)this.zzb()).elapsedRealtime();
        if(Math.abs(v1 - v) > ((long)(((Long)D.zzy.zza(null))))) {
            this.zzn().zza.zza(v1);
            this.zzt();
            this.zzak();
            if(this.zza().getDatabasePath("google_app_measurement.db").exists()) {
                int v2 = this.a().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(((i)this.zzb()).currentTimeMillis()), String.valueOf(h.zzm())});
                if(v2 > 0) {
                    this.zzj().zzp().zza("Deleted stale rows. rowsDeleted", v2);
                }
            }
        }
    }

    public final void zzw() {
        this.zzak();
        this.a().setTransactionSuccessful();
    }

    public final boolean zzx() {
        return this.j("select count(1) > 0 from raw_events", null) != 0L;
    }

    public final boolean zzy() {
        return this.j("select count(1) > 0 from queue where has_realtime = 1", null) != 0L;
    }

    public final boolean zzz() {
        return this.j("select count(1) > 0 from raw_events where realtime = 1", null) != 0L;
    }
}

