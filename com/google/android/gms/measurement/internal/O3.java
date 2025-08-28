package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.f;
import com.google.android.gms.internal.measurement.D5;
import com.google.android.gms.internal.measurement.G6;
import com.google.android.gms.internal.measurement.V5;
import com.google.android.gms.internal.measurement.W5;
import com.google.android.gms.internal.measurement.u6;
import com.google.common.util.concurrent.b1;
import com.google.common.util.concurrent.l1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import u4.s;
import y4.g;
import y4.i;
import y4.o;

public final class o3 extends a1 {
    public Y3 c;
    public k3 d;
    public final CopyOnWriteArraySet e;
    public boolean f;
    public final AtomicReference g;
    public final Object h;
    public boolean i;
    public PriorityQueue j;
    public f3 k;
    public final AtomicLong l;
    public long m;
    public final K5 n;
    public boolean o;
    public I3 p;
    public w3 q;
    public E3 r;
    public final Q3 s;

    public o3(D2 d20) {
        super(d20);
        this.e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.i = false;
        this.o = true;
        this.s = new Q3(this);
        this.g = new AtomicReference();
        this.k = f3.zza;
        this.m = -1L;
        this.l = new AtomicLong(0L);
        this.n = new K5(d20);
    }

    public final void b(long v, Object object0, String s, String s1) {
        String s3;
        Object object1;
        String s2 = "false";
        s.checkNotEmpty(s);
        s.checkNotEmpty(s1);
        this.zzt();
        this.zzu();
        if(!"allow_personalized_ads".equals(s1)) {
            object1 = object0;
            s3 = s1;
        }
        else if(object0 instanceof String && !TextUtils.isEmpty(((String)object0))) {
            long v1 = "false".equals(((String)object0).toLowerCase(Locale.ENGLISH)) ? 1L : 0L;
            object0 = v1;
            h2 h20 = this.zzk().zzh;
            if(v1 == 1L) {
                s2 = "true";
            }
            h20.zza(s2);
            object1 = object0;
            s3 = "_npa";
        }
        else if(object0 == null) {
            this.zzk().zzh.zza("unset");
            object1 = null;
            s3 = "_npa";
        }
        else {
            object1 = object0;
            s3 = s1;
        }
        D2 d20 = this.a;
        if(!d20.zzac()) {
            this.zzj().zzp().zza("User property not set since app measurement is disabled");
            return;
        }
        if(!d20.c()) {
            return;
        }
        zznb zznb0 = new zznb(v, object1, s3, s);
        s4 s40 = this.zzo();
        s40.zzt();
        s40.zzu();
        boolean z = s40.zzh().zza(zznb0);
        s40.e(new v4(s40, s40.j(true), z, zznb0));
    }

    public final void c(long v, boolean z) {
        this.zzt();
        this.zzu();
        this.zzj().zzc().zza("Resetting analytics data (FE)");
        b5 b50 = this.zzp();
        b50.zzt();
        b50.f.c.a();
        b50.f.a = 0L;
        b50.f.b = 0L;
        if(G6.zza() && this.zze().zza(D.zzbq)) {
            this.zzg().c();
        }
        boolean z1 = this.a.zzac();
        b2 b20 = this.zzk();
        b20.zzc.zza(v);
        if(!TextUtils.isEmpty(b20.zzk().zzq.zza())) {
            b20.zzq.zza(null);
        }
        if(V5.zza() && b20.zze().zza(D.zzbl)) {
            b20.zzk.zza(0L);
        }
        b20.zzl.zza(0L);
        if(!b20.zze().zzw()) {
            b20.d(!z1);
        }
        b20.zzr.zza(null);
        b20.zzs.zza(0L);
        b20.zzt.zza(null);
        if(z) {
            s4 s40 = this.zzo();
            s40.zzt();
            s40.zzu();
            zzo zzo0 = s40.j(false);
            s40.zzh().zzaa();
            s40.e(new y4(s40, zzo0));
        }
        if(V5.zza() && this.zze().zza(D.zzbl)) {
            this.zzp().e.f();
        }
        this.o = !z1;
    }

    public final void d(Bundle bundle0, int v, long v1) {
        this.zzu();
        String s = f3.zza(bundle0);
        if(s != null) {
            this.zzj().zzv().zza("Ignoring invalid consent setting", s);
            this.zzj().zzv().zza("Valid consent values are \'granted\', \'denied\'");
        }
        f3 f30 = f3.zza(bundle0, v);
        if(D5.zza() && this.zze().zza(D.zzcl)) {
            if(f30.zzi()) {
                this.zza(f30, v1);
            }
            t t0 = t.zza(bundle0, v);
            if(t0.zzg()) {
                this.zzl().zzb(new X3(this, t0));
            }
            Boolean boolean0 = t.zza(bundle0);
            if(boolean0 != null) {
                this.zza((v == -30 ? "tcf" : "app"), "allow_personalized_ads", boolean0.toString(), false);
            }
            return;
        }
        this.zza(f30, v1);
    }

    public final void e(f3 f30) {
        this.zzt();
        boolean z = f30.zzh() && f30.zzg() || this.zzo().f();
        D2 d20 = this.a;
        if(z != d20.zzad()) {
            d20.zzb(z);
            b2 b20 = this.zzk();
            b20.zzt();
            Boolean boolean0 = b20.f().contains("measurement_enabled_from_api") ? Boolean.valueOf(b20.f().getBoolean("measurement_enabled_from_api", true)) : null;
            if(!z || boolean0 == null || boolean0.booleanValue()) {
                this.h(Boolean.valueOf(z), false);
            }
        }
    }

    public static void f(o3 o30, f3 f30, long v, boolean z, boolean z1) {
        o30.zzt();
        o30.zzu();
        f3 f31 = o30.zzk().h();
        if(v <= o30.m && f3.zza(f31.zza(), f30.zza())) {
            o30.zzj().zzn().zza("Dropped out-of-date consent setting, proposed settings", f30);
            return;
        }
        b2 b20 = o30.zzk();
        b20.zzt();
        int v1 = f30.zza();
        if(f3.zza(v1, b20.f().getInt("consent_source", 100))) {
            SharedPreferences.Editor sharedPreferences$Editor0 = b20.f().edit();
            sharedPreferences$Editor0.putString("consent_settings", f30.zze());
            sharedPreferences$Editor0.putInt("consent_source", v1);
            sharedPreferences$Editor0.apply();
            o30.m = v;
            o30.zzo().d(z);
            if(z1) {
                o30.zzo().zza(new AtomicReference());
            }
        }
        else {
            o30.zzj().zzn().zza("Lower precedence consent source ignored, proposed source", f30.zza());
        }
    }

    public static void g(o3 o30, f3 f30, f3 f31) {
        if(f30.zza(f31, new zzif.zza[]{zzif.zza.zzb, zzif.zza.zza}) || f30.zzb(f31, new zzif.zza[]{zzif.zza.zzb, zzif.zza.zza})) {
            o30.zzg().c();
        }
    }

    public final void h(Boolean boolean0, boolean z) {
        this.zzt();
        this.zzu();
        this.zzj().zzc().zza("Setting app measurement enabled (FE)", boolean0);
        b2 b20 = this.zzk();
        b20.zzt();
        SharedPreferences.Editor sharedPreferences$Editor0 = b20.f().edit();
        if(boolean0 == null) {
            sharedPreferences$Editor0.remove("measurement_enabled");
        }
        else {
            sharedPreferences$Editor0.putBoolean("measurement_enabled", boolean0.booleanValue());
        }
        sharedPreferences$Editor0.apply();
        if(z) {
            b2 b21 = this.zzk();
            b21.zzt();
            SharedPreferences.Editor sharedPreferences$Editor1 = b21.f().edit();
            if(boolean0 == null) {
                sharedPreferences$Editor1.remove("measurement_enabled_from_api");
            }
            else {
                sharedPreferences$Editor1.putBoolean("measurement_enabled_from_api", boolean0.booleanValue());
            }
            sharedPreferences$Editor1.apply();
        }
        if(this.a.zzad() || boolean0 != null && !boolean0.booleanValue()) {
            this.n();
        }
    }

    public final void i(String s) {
        this.g.set(s);
    }

    public final void j(String s, String s1, long v, Bundle bundle0, boolean z, boolean z1, boolean z2, String s2) {
        Bundle[] arr_bundle;
        boolean z5;
        int v2;
        s.checkNotEmpty(s);
        s.checkNotNull(bundle0);
        this.zzt();
        this.zzu();
        D2 d20 = this.a;
        if(!d20.zzac()) {
            this.zzj().zzc().zza("Event not sent since app measurement is disabled");
            return;
        }
        List list0 = this.zzg().i;
        if(list0 != null && !list0.contains(s1)) {
            this.zzj().zzc().zza("Dropping non-safelisted event. event name, origin", s1, s);
            return;
        }
        if(!this.f) {
            try {
                this.f = true;
                Class class0 = d20.zzag() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService") : Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.zza().getClassLoader());
                try {
                    class0.getDeclaredMethod("initialize", Context.class).invoke(null, this.zza());
                }
                catch(Exception exception0) {
                    this.zzj().zzu().zza("Failed to invoke Tag Manager\'s initialize() method", exception0);
                }
            }
            catch(ClassNotFoundException unused_ex) {
                this.zzj().zzn().zza("Tag Manager is not found and thus will not be used");
            }
        }
        if("_cmp".equals(s1)) {
            if(bundle0.containsKey("gclid")) {
                String s3 = bundle0.getString("gclid");
                this.b(((i)this.zzb()).currentTimeMillis(), s3, "auto", "_lgclid");
            }
            if(W5.zza() && this.zze().zza(D.zzcs) && bundle0.containsKey("gbraid")) {
                String s4 = bundle0.getString("gbraid");
                this.b(((i)this.zzb()).currentTimeMillis(), s4, "auto", "_gbraid");
            }
        }
        if(z && H5.zzj(s1)) {
            this.zzq().l(bundle0, this.zzk().zzt.zza());
        }
        Q3 q30 = this.s;
        int v1 = 0;
        if(!z2 && !"_iap".equals(s1)) {
            H5 h50 = d20.zzt();
            if(!h50.I("event", s1)) {
                v2 = 2;
            }
            else if(!h50.A("event", g3.zza, g3.zzb, s1)) {
                v2 = 13;
            }
            else if(h50.r(40, "event", s1)) {
                v2 = 0;
            }
            else {
                v2 = 2;
            }
            if(v2 != 0) {
                this.zzj().zzh().zza("Invalid public event name. Event will not be logged (FE)", this.zzi().c(s1));
                d20.zzt();
                String s5 = H5.zza(s1, 40, true);
                if(s1 != null) {
                    v1 = s1.length();
                }
                d20.zzt();
                H5.zza(q30, v2, "_ev", s5, v1);
                return;
            }
        }
        k4 k40 = this.zzn().zza(false);
        if(k40 != null && !bundle0.containsKey("_sc")) {
            k40.a = true;
        }
        H5.zza(k40, bundle0, z && !z2);
        boolean z3 = "am".equals(s);
        boolean z4 = H5.L(s1);
        if(z && this.d != null && !z4 && !z3) {
            this.zzj().zzc().zza("Passing event to registered event handler (FE)", this.zzi().c(s1), this.zzi().a(bundle0));
            s.checkNotNull(this.d);
            ((b)this.d).interceptEvent(s, s1, bundle0, v);
            return;
        }
        if(!d20.c()) {
            return;
        }
        int v3 = this.zzq().d(s1);
        if(v3 != 0) {
            this.zzj().zzh().zza("Invalid event name. Event will not be logged (FE)", this.zzi().c(s1));
            this.zzq();
            String s6 = H5.zza(s1, 40, true);
            if(s1 != null) {
                v1 = s1.length();
            }
            d20.zzt();
            H5.o(q30, s2, v3, "_ev", s6, v1);
            return;
        }
        List list1 = g.listOf(new String[]{"_o", "_sn", "_sc", "_si"});
        Bundle bundle1 = this.zzq().h(s1, bundle0, list1, z2);
        s.checkNotNull(bundle1);
        if(this.zzn().zza(false) != null && "_ae".equals(s1)) {
            b5 b50 = this.zzp();
            long v4 = ((i)b50.f.d.zzb()).elapsedRealtime();
            long v5 = v4 - b50.f.b;
            b50.f.b = v4;
            if(v5 > 0L) {
                this.zzq().zza(bundle1, v5);
            }
        }
        if(!"auto".equals(s) && "_ssr".equals(s1)) {
            H5 h51 = this.zzq();
            String s7 = bundle1.getString("_ffr");
            if(o.isEmptyOrWhitespace(s7)) {
                s7 = null;
            }
            else if(s7 != null) {
                s7 = s7.trim();
            }
            if(Objects.equals(s7, h51.zzk().zzq.zza())) {
                h51.zzj().zzc().zza("Not logging duplicate session_start_with_rollout event");
                return;
            }
            h51.zzk().zzq.zza(s7);
        }
        else if("_ae".equals(s1)) {
            String s8 = this.zzq().zzk().zzq.zza();
            if(!TextUtils.isEmpty(s8)) {
                bundle1.putString("_ffr", s8);
            }
        }
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(bundle1);
        if(this.zze().zza(D.zzcj)) {
            b5 b51 = this.zzp();
            b51.zzt();
            z5 = b51.d;
        }
        else {
            z5 = this.zzk().zzn.zza();
        }
        if(this.zzk().zzk.zza() > 0L && this.zzk().c(v) && z5) {
            this.zzj().zzp().zza("Current session is expired, remove the session number, ID, and engagement time");
            this.b(((i)this.zzb()).currentTimeMillis(), null, "auto", "_sid");
            this.b(((i)this.zzb()).currentTimeMillis(), null, "auto", "_sno");
            this.b(((i)this.zzb()).currentTimeMillis(), null, "auto", "_se");
            this.zzk().zzl.zza(0L);
        }
        if(bundle1.getLong("extend_session", 0L) == 1L) {
            this.zzj().zzp().zza("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
            d20.zzs().e.g(v, true);
        }
        ArrayList arrayList1 = new ArrayList(bundle1.keySet());
        Collections.sort(arrayList1);
        int v6 = arrayList1.size();
        int v7 = 0;
        while(v7 < v6) {
            Object object0 = arrayList1.get(v7);
            ++v7;
            String s9 = (String)object0;
            if(s9 != null) {
                this.zzq();
                Object object1 = bundle1.get(s9);
                if(object1 instanceof Bundle) {
                    arr_bundle = new Bundle[]{((Bundle)object1)};
                }
                else if(object1 instanceof Parcelable[]) {
                    arr_bundle = (Bundle[])Arrays.copyOf(((Parcelable[])object1), ((Parcelable[])object1).length, Bundle[].class);
                }
                else {
                    arr_bundle = object1 instanceof ArrayList ? ((Bundle[])((ArrayList)object1).toArray(new Bundle[((ArrayList)object1).size()])) : null;
                }
                if(arr_bundle != null) {
                    bundle1.putParcelableArray(s9, arr_bundle);
                }
            }
        }
        for(int v8 = 0; v8 < arrayList0.size(); ++v8) {
            Bundle bundle2 = (Bundle)arrayList0.get(v8);
            bundle2.putString("_o", s);
            if(z1) {
                bundle2 = this.zzq().C(bundle2);
            }
            Bundle bundle3 = bundle2;
            zzbe zzbe0 = new zzbe((v8 == 0 ? s1 : "_ep"), new zzaz(bundle3), s, v);
            s4 s40 = this.zzo();
            s40.getClass();
            s.checkNotNull(zzbe0);
            s40.zzt();
            s40.zzu();
            boolean z6 = s40.zzh().zza(zzbe0);
            s40.e(new J4(s40, s40.j(true), z6, zzbe0, s2));
            if(!z3) {
                for(Object object2: this.e) {
                    ((j3)object2).onEvent(s, s1, new Bundle(bundle3), v);
                }
            }
        }
        if(this.zzn().zza(false) != null && "_ae".equals(s1)) {
            this.zzp().zza(true, true, ((i)this.zzb()).elapsedRealtime());
        }
    }

    public final void k(String s, String s1, Bundle bundle0, long v) {
        this.zzt();
        this.j(s, s1, v, bundle0, true, this.d == null || H5.L(s1), true, null);
    }

    public final void l() {
        this.zzt();
        if(!this.m().isEmpty() && !this.i) {
            zzmh zzmh0 = (zzmh)this.m().poll();
            if(zzmh0 == null) {
                return;
            }
            H5 h50 = this.zzq();
            if(h50.f == null) {
                h50.f = androidx.privacysandbox.ads.adservices.java.measurement.b.from(h50.zza());
            }
            androidx.privacysandbox.ads.adservices.java.measurement.b b0 = h50.f;
            if(b0 == null) {
                return;
            }
            this.i = true;
            this.zzj().zzp().zza("Registering trigger URI", zzmh0.zza);
            l1 l10 = b0.registerTriggerAsync(Uri.parse(zzmh0.zza));
            if(l10 == null) {
                this.i = false;
                this.m().add(zzmh0);
                return;
            }
            SparseArray sparseArray0 = this.zzk().g();
            sparseArray0.put(zzmh0.zzc, zzmh0.zzb);
            b2 b20 = this.zzk();
            int[] arr_v = new int[sparseArray0.size()];
            long[] arr_v1 = new long[sparseArray0.size()];
            for(int v = 0; v < sparseArray0.size(); ++v) {
                arr_v[v] = sparseArray0.keyAt(v);
                arr_v1[v] = (long)(((Long)sparseArray0.valueAt(v)));
            }
            Bundle bundle0 = new Bundle();
            bundle0.putIntArray("uriSources", arr_v);
            bundle0.putLongArray("uriTimestamps", arr_v1);
            b20.zzi.zza(bundle0);
            B3 b30 = new B3(this);
            b1.addCallback(l10, new z3(this, zzmh0), b30);
        }
    }

    public final PriorityQueue m() {
        if(this.j == null) {
            this.j = new PriorityQueue(y3.zza(n3.zza, q3.zza));
        }
        return this.j;
    }

    public final void n() {
        this.zzt();
        String s = this.zzk().zzh.zza();
        if(s != null) {
            if("unset".equals(s)) {
                this.b(((i)this.zzb()).currentTimeMillis(), null, "app", "_npa");
            }
            else {
                this.b(((i)this.zzb()).currentTimeMillis(), ((long)("true".equals(s) ? 1L : 0L)), "app", "_npa");
            }
        }
        if(this.a.zzac() && this.o) {
            this.zzj().zzc().zza("Recording app launch after enabling measurement for the first time (FE)");
            this.zzaj();
            if(V5.zza() && this.zze().zza(D.zzbl)) {
                this.zzp().e.f();
            }
            this.zzl().zzb(new C3(this));
            return;
        }
        this.zzj().zzc().zza("Updating Scion state (FE)");
        s4 s40 = this.zzo();
        s40.zzt();
        s40.zzu();
        s40.e(new H4(s40, s40.j(true)));
    }

    public final void o(String s, String s1, Bundle bundle0) {
        this.zzt();
        this.k(s, s1, bundle0, ((i)this.zzb()).currentTimeMillis());
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    public final ArrayList zza(String s, String s1) {
        if(this.zzl().zzg()) {
            this.zzj().zzg().zza("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if(e.zza()) {
            this.zzj().zzg().zza("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference0 = new AtomicReference();
        this.a.zzl().c(atomicReference0, 5000L, "get conditional user properties", new P3(this, atomicReference0, s, s1));
        List list0 = (List)atomicReference0.get();
        if(list0 == null) {
            this.zzj().zzg().zza("Timed out waiting for get conditional user properties", null);
            return new ArrayList();
        }
        return H5.zzb(list0);
    }

    public final List zza(boolean z) {
        this.zzu();
        this.zzj().zzp().zza("Getting user properties (FE)");
        if(this.zzl().zzg()) {
            this.zzj().zzg().zza("Cannot get all user properties from analytics worker thread");
            return Collections.emptyList();
        }
        if(e.zza()) {
            this.zzj().zzg().zza("Cannot get all user properties from main thread");
            return Collections.emptyList();
        }
        AtomicReference atomicReference0 = new AtomicReference();
        this.a.zzl().c(atomicReference0, 5000L, "get user properties", new J3(this, atomicReference0, z));
        List list0 = (List)atomicReference0.get();
        if(list0 == null) {
            this.zzj().zzg().zza("Timed out waiting for get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.emptyList();
        }
        return list0;
    }

    public final Map zza(String s, String s1, boolean z) {
        if(this.zzl().zzg()) {
            this.zzj().zzg().zza("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        if(e.zza()) {
            this.zzj().zzg().zza("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference0 = new AtomicReference();
        this.a.zzl().c(atomicReference0, 5000L, "get user properties", new O3(this, atomicReference0, s, s1, z));
        List list0 = (List)atomicReference0.get();
        if(list0 == null) {
            this.zzj().zzg().zza("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.emptyMap();
        }
        Map map0 = new f(list0.size());
        for(Object object0: list0) {
            zznb zznb0 = (zznb)object0;
            Object object1 = zznb0.zza();
            if(object1 != null) {
                map0.put(zznb0.zza, object1);
            }
        }
        return map0;
    }

    public final void zza(Bundle bundle0, long v) {
        s.checkNotNull(bundle0);
        Bundle bundle1 = new Bundle(bundle0);
        if(!TextUtils.isEmpty(bundle1.getString("app_id"))) {
            this.zzj().zzu().zza("Package name should be null when calling setConditionalUserProperty");
        }
        bundle1.remove("app_id");
        s.checkNotNull(bundle1);
        d3.zza(bundle1, "app_id", String.class, null);
        d3.zza(bundle1, "origin", String.class, null);
        d3.zza(bundle1, "name", String.class, null);
        d3.zza(bundle1, "value", Object.class, null);
        d3.zza(bundle1, "trigger_event_name", String.class, null);
        d3.zza(bundle1, "trigger_timeout", Long.class, 0L);
        d3.zza(bundle1, "timed_out_event_name", String.class, null);
        d3.zza(bundle1, "timed_out_event_params", Bundle.class, null);
        d3.zza(bundle1, "triggered_event_name", String.class, null);
        d3.zza(bundle1, "triggered_event_params", Bundle.class, null);
        d3.zza(bundle1, "time_to_live", Long.class, 0L);
        d3.zza(bundle1, "expired_event_name", String.class, null);
        d3.zza(bundle1, "expired_event_params", Bundle.class, null);
        s.checkNotEmpty(bundle1.getString("name"));
        s.checkNotEmpty(bundle1.getString("origin"));
        s.checkNotNull(bundle1.get("value"));
        bundle1.putLong("creation_timestamp", v);
        String s = bundle1.getString("name");
        Object object0 = bundle1.get("value");
        if(this.zzq().zzb(s) != 0) {
            this.zzj().zzg().zza("Invalid conditional user property name", this.zzi().g(s));
            return;
        }
        if(this.zzq().c(object0, s) != 0) {
            this.zzj().zzg().zza("Invalid conditional user property value", this.zzi().g(s), object0);
            return;
        }
        Object object1 = this.zzq().H(object0, s);
        if(object1 == null) {
            this.zzj().zzg().zza("Unable to normalize conditional user property value", this.zzi().g(s), object0);
            return;
        }
        d3.zza(bundle1, object1);
        long v1 = bundle1.getLong("trigger_timeout");
        if(!TextUtils.isEmpty(bundle1.getString("trigger_event_name")) && (v1 > 15552000000L || v1 < 1L)) {
            this.zzj().zzg().zza("Invalid conditional user property timeout", this.zzi().g(s), v1);
            return;
        }
        long v2 = bundle1.getLong("time_to_live");
        if(v2 <= 15552000000L && v2 >= 1L) {
            this.zzl().zzb(new N3(this, bundle1));
            return;
        }
        this.zzj().zzg().zza("Invalid conditional user property time to live", this.zzi().g(s), v2);
    }

    public final void zza(f3 f30, long v) {
        boolean z2;
        f3 f33;
        boolean z1;
        f3 f31;
        this.zzu();
        int v1 = f30.zza();
        if(v1 != -10 && f30.zzc() == null && f30.zzd() == null) {
            this.zzj().zzv().zza("Discarding empty consent settings");
            return;
        }
        Object object0 = this.h;
        __monitor_enter(object0);
        try {
            f31 = this.k;
            boolean z = false;
            if(f3.zza(v1, f31.zza())) {
                z1 = f30.zzc(this.k);
                if(f30.zzh() && !this.k.zzh()) {
                    z = true;
                }
                f3 f32 = f30.zzb(this.k);
                this.k = f32;
                f33 = f32;
                z2 = z;
                z = true;
            }
            else {
                f33 = f30;
                z2 = false;
                z1 = false;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(!z) {
            this.zzj().zzn().zza("Ignoring lower-priority consent settings, proposed settings", f33);
            return;
        }
        long v2 = this.l.getAndIncrement();
        if(z1) {
            this.i(null);
            this.zzl().zzc(new W3(this, f33, v, v2, z2, f31));
            return;
        }
        Z3 z30 = new Z3(this, f33, v2, z2, f31);
        if(v1 != -10 && v1 != 30) {
            this.zzl().zzb(z30);
            return;
        }
        this.zzl().zzc(z30);
    }

    public final void zza(j3 j30) {
        this.zzu();
        s.checkNotNull(j30);
        if(!this.e.add(j30)) {
            this.zzj().zzu().zza("OnEventListener already registered");
        }
    }

    public final void zza(k3 k30) {
        this.zzt();
        this.zzu();
        if(k30 != null) {
            k3 k31 = this.d;
            if(k30 != k31) {
                s.checkState(k31 == null, "EventInterceptor already set.");
            }
        }
        this.d = k30;
    }

    public final void zza(Boolean boolean0) {
        this.zzu();
        this.zzl().zzb(new U3(this, boolean0));
    }

    public final void zza(String s, String s1, Bundle bundle0) {
        long v = ((i)this.zzb()).currentTimeMillis();
        s.checkNotEmpty(s);
        Bundle bundle1 = new Bundle();
        bundle1.putString("name", s);
        bundle1.putLong("creation_timestamp", v);
        if(s1 != null) {
            bundle1.putString("expired_event_name", s1);
            bundle1.putBundle("expired_event_params", bundle0);
        }
        this.zzl().zzb(new M3(this, bundle1));
    }

    public final void zza(String s, String s1, Bundle bundle0, String s2) {
        this.zzs();
        long v = ((i)this.zzb()).currentTimeMillis();
        Bundle bundle1 = H5.zza(bundle0);
        this.zzl().zzb(new H3(this, s, s1, v, bundle1, false, true, true, s2));
    }

    public final void zza(String s, String s1, Bundle bundle0, boolean z, boolean z1, long v) {
        Bundle bundle1 = bundle0 == null ? new Bundle() : bundle0;
        if(Objects.equals(s1, "screen_view")) {
            this.zzn().zza(bundle1, v);
            return;
        }
        boolean z2 = !z1 || this.d == null || H5.L(s1);
        Bundle bundle2 = H5.zza(bundle1);
        this.zzl().zzb(new H3(this, (s == null ? "app" : s), s1, v, bundle2, z1, z2, z, null));
    }

    public final void zza(String s, String s1, Object object0, boolean z) {
        this.zza(s, s1, object0, z, ((i)this.zzb()).currentTimeMillis());
    }

    public final void zza(String s, String s1, Object object0, boolean z, long v) {
        int v2;
        if(s == null) {
            s = "app";
        }
        int v1 = 0;
        if(z) {
            v2 = this.zzq().zzb(s1);
        }
        else {
            H5 h50 = this.zzq();
            if(!h50.I("user property", s1)) {
                v2 = 6;
            }
            else if(!h50.A("user property", h3.zza, null, s1)) {
                v2 = 15;
            }
            else if(h50.r(24, "user property", s1)) {
                v2 = 0;
            }
            else {
                v2 = 6;
            }
        }
        Q3 q30 = this.s;
        D2 d20 = this.a;
        if(v2 != 0) {
            this.zzq();
            String s2 = H5.zza(s1, 24, true);
            if(s1 != null) {
                v1 = s1.length();
            }
            d20.zzt();
            H5.zza(q30, v2, "_ev", s2, v1);
            return;
        }
        if(object0 != null) {
            int v3 = this.zzq().c(object0, s1);
            if(v3 != 0) {
                this.zzq();
                String s3 = H5.zza(s1, 24, true);
                if(object0 instanceof String || object0 instanceof CharSequence) {
                    v1 = String.valueOf(object0).length();
                }
                d20.zzt();
                H5.zza(q30, v3, "_ev", s3, v1);
                return;
            }
            Object object1 = this.zzq().H(object0, s1);
            if(object1 != null) {
                this.zzl().zzb(new G3(this, s, s1, object1, v));
            }
            return;
        }
        this.zzl().zzb(new G3(this, s, s1, null, v));
    }

    public final Boolean zzaa() {
        AtomicReference atomicReference0 = new AtomicReference();
        return (Boolean)this.zzl().c(atomicReference0, 15000L, "boolean test flag value", new x3(this, atomicReference0));
    }

    public final Double zzab() {
        AtomicReference atomicReference0 = new AtomicReference();
        return (Double)this.zzl().c(atomicReference0, 15000L, "double test flag value", new V3(this, atomicReference0));
    }

    public final Integer zzac() {
        AtomicReference atomicReference0 = new AtomicReference();
        return (Integer)this.zzl().c(atomicReference0, 15000L, "int test flag value", new S3(this, atomicReference0));
    }

    public final Long zzad() {
        AtomicReference atomicReference0 = new AtomicReference();
        return (Long)this.zzl().c(atomicReference0, 15000L, "long test flag value", new T3(this, atomicReference0));
    }

    public final String zzae() {
        return (String)this.g.get();
    }

    public final String zzaf() {
        k4 k40 = this.a.zzq().zzaa();
        return k40 == null ? null : k40.zzb;
    }

    public final String zzag() {
        k4 k40 = this.a.zzq().zzaa();
        return k40 == null ? null : k40.zza;
    }

    public final String zzah() {
        D2 d20 = this.a;
        if(d20.zzu() != null) {
            return d20.zzu();
        }
        try {
            return new x2(this.zza(), d20.zzx()).zza("google_app_id");
        }
        catch(IllegalStateException illegalStateException0) {
            d20.zzj().zzg().zza("getGoogleAppId failed with exception", illegalStateException0);
            return null;
        }
    }

    public final String zzai() {
        AtomicReference atomicReference0 = new AtomicReference();
        return (String)this.zzl().c(atomicReference0, 15000L, "String test flag value", new L3(this, atomicReference0));
    }

    public final void zzaj() {
        this.zzt();
        this.zzu();
        if(!this.a.c()) {
            return;
        }
        Boolean boolean0 = this.zze().c("google_analytics_deferred_deep_link_enabled");
        if(boolean0 != null && boolean0.booleanValue()) {
            this.zzj().zzc().zza("Deferred Deep Link feature enabled.");
            this.zzl().zzb(new t3(this));
        }
        s4 s40 = this.zzo();
        s40.zzt();
        s40.zzu();
        zzo zzo0 = s40.j(true);
        s40.zzh().zzab();
        s40.e(new z4(s40, zzo0));
        this.o = false;
        b2 b20 = this.zzk();
        b20.zzt();
        String s = b20.f().getString("previous_os_version", null);
        b20.zzf().a();
        String s1 = Build.VERSION.RELEASE;
        if(!TextUtils.isEmpty(s1) && !s1.equals(s)) {
            SharedPreferences.Editor sharedPreferences$Editor0 = b20.f().edit();
            sharedPreferences$Editor0.putString("previous_os_version", s1);
            sharedPreferences$Editor0.apply();
        }
        if(!TextUtils.isEmpty(s)) {
            this.zzf().a();
            if(!s.equals(s1)) {
                Bundle bundle0 = new Bundle();
                bundle0.putString("_po", s);
                this.o("auto", "_ou", bundle0);
            }
        }
    }

    public final void zzak() {
        if(this.zza().getApplicationContext() instanceof Application && this.c != null) {
            ((Application)this.zza().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
        }
    }

    public final void zzal() {
        if(u6.zza() && this.zze().zza(D.zzcf)) {
            if(this.zzl().zzg()) {
                this.zzj().zzg().zza("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if(e.zza()) {
                this.zzj().zzg().zza("Cannot get trigger URIs from main thread");
                return;
            }
            this.zzu();
            this.zzj().zzp().zza("Getting trigger URIs (FE)");
            AtomicReference atomicReference0 = new AtomicReference();
            this.zzl().c(atomicReference0, 5000L, "get trigger URIs", new p3(this, atomicReference0));
            List list0 = (List)atomicReference0.get();
            if(list0 == null) {
                this.zzj().zzg().zza("Timed out waiting for get trigger URIs");
                return;
            }
            this.zzl().zzb(new s3(this, list0));
        }
    }

    public final void zzam() {
        this.zzt();
        if(this.zzk().zzo.zza()) {
            this.zzj().zzc().zza("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long v = this.zzk().zzp.zza();
        this.zzk().zzp.zza(v + 1L);
        if(v >= 5L) {
            this.zzj().zzu().zza("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            this.zzk().zzo.zza(true);
            return;
        }
        boolean z = D5.zza();
        D2 d20 = this.a;
        if(z && this.zze().zza(D.zzcn)) {
            if(this.p == null) {
                this.p = new I3(this, d20);
            }
            this.p.zza(0L);
            return;
        }
        d20.zzah();
    }

    public final void zzan() {
        this.zzt();
        this.zzj().zzc().zza("Handle tcf update.");
        SharedPreferences sharedPreferences0 = this.zzk().e();
        Boolean boolean0 = this.zze().c(" google_analytics_tcf_data_enabled");
        i5 i50 = i5.zza(sharedPreferences0, (boolean0 == null ? true : boolean0.booleanValue()));
        b2 b20 = this.zzk();
        b20.zzt();
        String s = b20.f().getString("stored_tcf_param", "");
        String s1 = i50.a();
        if(!s1.equals(s)) {
            SharedPreferences.Editor sharedPreferences$Editor0 = b20.f().edit();
            sharedPreferences$Editor0.putString("stored_tcf_param", s1);
            sharedPreferences$Editor0.apply();
            Bundle bundle0 = i50.zza();
            if(bundle0 != Bundle.EMPTY) {
                this.d(bundle0, -30, ((i)this.zzb()).currentTimeMillis());
            }
            Bundle bundle1 = new Bundle();
            bundle1.putString("_tcfd", i50.zzb());
            this.o("auto", "_tcf", bundle1);
        }
    }

    public final void zzap() {
        this.zzt();
        this.zzj().zzc().zza("Register tcfPrefChangeListener.");
        if(this.q == null) {
            this.r = new E3(this, this.a);
            this.q = new w3(this);
        }
        this.zzk().e().registerOnSharedPreferenceChangeListener(this.q);
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final y4.f zzb() {
        return super.zzb();
    }

    public final void zzb(Bundle bundle0) {
        this.zza(bundle0, ((i)this.zzb()).currentTimeMillis());
    }

    public final void zzb(j3 j30) {
        this.zzu();
        s.checkNotNull(j30);
        if(!this.e.remove(j30)) {
            this.zzj().zzu().zza("OnEventListener had not been registered");
        }
    }

    public final void zzb(String s, String s1, Bundle bundle0) {
        this.zza(s, s1, bundle0, true, true, ((i)this.zzb()).currentTimeMillis());
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final x zzc() {
        return super.zzc();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final e zzd() {
        return super.zzd();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final h zze() {
        return super.zze();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w zzf() {
        return super.zzf();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final J1 zzg() {
        return super.zzg();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final M1 zzh() {
        return super.zzh();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final O1 zzi() {
        return super.zzi();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final P1 zzj() {
        return super.zzj();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final b2 zzk() {
        return super.zzk();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w2 zzl() {
        return super.zzl();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final o3 zzm() {
        return super.zzm();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final j4 zzn() {
        return super.zzn();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final s4 zzo() {
        return super.zzo();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final b5 zzp() {
        return super.zzp();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final H5 zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final void zzr() {
        super.zzr();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final void zzs() {
        super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final void zzt() {
        super.zzt();
    }

    @Override  // com.google.android.gms.measurement.internal.a1
    public final boolean zzz() {
        return false;
    }
}

