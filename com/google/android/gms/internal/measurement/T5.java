package com.google.android.gms.internal.measurement;

public final class t5 implements u5 {
    public static final R2 A;
    public static final R2 B;
    public static final R2 C;
    public static final R2 D;
    public static final R2 E;
    public static final R2 F;
    public static final R2 G;
    public static final R2 H;
    public static final R2 I;
    public static final R2 J;
    public static final R2 K;
    public static final R2 L;
    public static final R2 M;
    public static final R2 N;
    public static final R2 O;
    public static final R2 P;
    public static final R2 Q;
    public static final R2 R;
    public static final R2 S;
    public static final R2 T;
    public static final R2 U;
    public static final R2 a;
    public static final R2 b;
    public static final R2 c;
    public static final R2 d;
    public static final R2 e;
    public static final R2 f;
    public static final R2 g;
    public static final R2 h;
    public static final R2 i;
    public static final R2 j;
    public static final R2 k;
    public static final R2 l;
    public static final R2 m;
    public static final R2 n;
    public static final R2 o;
    public static final R2 p;
    public static final R2 q;
    public static final R2 r;
    public static final R2 s;
    public static final R2 t;
    public static final R2 u;
    public static final R2 v;
    public static final R2 w;
    public static final R2 x;
    public static final R2 y;
    public static final R2 z;

    static {
        W2 w20 = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza();
        t5.a = w20.zza("measurement.ad_id_cache_time", 10000L);
        t5.b = w20.zza("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L);
        t5.c = w20.zza("measurement.max_bundles_per_iteration", 100L);
        t5.d = w20.zza("measurement.config.cache_time", 86400000L);
        w20.zza("measurement.log_tag", "FA");
        t5.e = w20.zza("measurement.config.url_authority", "app-measurement.com");
        t5.f = w20.zza("measurement.config.url_scheme", "https");
        t5.g = w20.zza("measurement.upload.debug_upload_interval", 1000L);
        t5.h = w20.zza("measurement.rb.attribution.event_params", "value|currency");
        w20.zza("measurement.id.rb.attribution.app_allowlist", 0L);
        t5.i = w20.zza("measurement.lifetimevalue.max_currency_tracked", 4L);
        t5.j = w20.zza("measurement.upload.max_event_parameter_value_length", 100L);
        t5.k = w20.zza("measurement.store.max_stored_events_per_app", 100000L);
        t5.l = w20.zza("measurement.experiment.max_ids", 50L);
        t5.m = w20.zza("measurement.audience.filter_result_max_count", 200L);
        t5.n = w20.zza("measurement.upload.max_item_scoped_custom_parameters", 27L);
        t5.o = w20.zza("measurement.rb.attribution.client.min_ad_services_version", 7L);
        t5.p = w20.zza("measurement.alarm_manager.minimum_interval", 60000L);
        t5.q = w20.zza("measurement.upload.minimum_delay", 500L);
        t5.r = w20.zza("measurement.monitoring.sample_period_millis", 86400000L);
        t5.s = w20.zza("measurement.rb.attribution.app_allowlist", "com.labpixies.flood,com.sofascore.results,games.spearmint.triplecrush,com.block.juggle,io.supercent.linkedcubic,com.cdtg.gunsound,com.corestudios.storemanagementidle,com.cdgames.fidget3d,io.supercent.burgeridle,io.supercent.pizzaidle,jp.ne.ibis.ibispaintx.app,com.dencreak.dlcalculator,com.ebay.kleinanzeigen,de.wetteronline.wetterapp,com.game.shape.shift,com.champion.cubes,bubbleshooter.orig,com.wolt.android,com.master.hotelmaster,com.games.bus.arrival,com.playstrom.dop2,com.huuuge.casino.slots");
        t5.t = w20.zza("measurement.upload.realtime_upload_interval", 10000L);
        t5.u = w20.zza("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        w20.zza("measurement.config.cache_time.service", 3600000L);
        t5.v = w20.zza("measurement.service_client.idle_disconnect_millis", 5000L);
        w20.zza("measurement.log_tag.service", "FA-SVC");
        t5.w = w20.zza("measurement.upload.stale_data_deletion_interval", 86400000L);
        t5.x = w20.zza("measurement.rb.attribution.uri_authority", "google-analytics.com");
        t5.y = w20.zza("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion");
        t5.z = w20.zza("measurement.rb.attribution.query_parameters_to_remove", "");
        t5.A = w20.zza("measurement.rb.attribution.uri_scheme", "https");
        t5.B = w20.zza("measurement.sdk.attribution.cache.ttl", 604800000L);
        t5.C = w20.zza("measurement.redaction.app_instance_id.ttl", 7200000L);
        t5.D = w20.zza("measurement.upload.backoff_period", 43200000L);
        t5.E = w20.zza("measurement.upload.initial_upload_delay_time", 15000L);
        t5.F = w20.zza("measurement.upload.interval", 3600000L);
        t5.G = w20.zza("measurement.upload.max_bundle_size", 0x10000L);
        t5.H = w20.zza("measurement.upload.max_bundles", 100L);
        t5.I = w20.zza("measurement.upload.max_conversions_per_day", 500L);
        t5.J = w20.zza("measurement.upload.max_error_events_per_day", 1000L);
        t5.K = w20.zza("measurement.upload.max_events_per_bundle", 1000L);
        t5.L = w20.zza("measurement.upload.max_events_per_day", 100000L);
        t5.M = w20.zza("measurement.upload.max_public_events_per_day", 50000L);
        t5.N = w20.zza("measurement.upload.max_queue_time", 2419200000L);
        t5.O = w20.zza("measurement.upload.max_realtime_events_per_day", 10L);
        t5.P = w20.zza("measurement.upload.max_batch_size", 0x10000L);
        t5.Q = w20.zza("measurement.upload.retry_count", 6L);
        t5.R = w20.zza("measurement.upload.retry_time", 1800000L);
        t5.S = w20.zza("measurement.upload.url", "https://app-measurement.com/a");
        t5.T = w20.zza("measurement.upload.window_interval", 3600000L);
        t5.U = w20.zza("measurement.rb.attribution.user_properties", "_npa,npa");
    }

    public t5() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zza() {
        return (long)(((Long)t5.a.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzaa() {
        return (long)(((Long)t5.I.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzab() {
        return (long)(((Long)t5.J.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzac() {
        return (long)(((Long)t5.K.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzad() {
        return (long)(((Long)t5.L.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzae() {
        return (long)(((Long)t5.M.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzaf() {
        return (long)(((Long)t5.N.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzag() {
        return (long)(((Long)t5.O.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzah() {
        return (long)(((Long)t5.P.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzai() {
        return (long)(((Long)t5.Q.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzaj() {
        return (long)(((Long)t5.R.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzak() {
        return (long)(((Long)t5.T.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final String zzal() {
        return (String)t5.e.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final String zzam() {
        return (String)t5.f.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final String zzan() {
        return (String)t5.h.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final String zzao() {
        return (String)t5.s.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final String zzap() {
        return (String)t5.x.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final String zzaq() {
        return (String)t5.y.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final String zzar() {
        return (String)t5.z.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final String zzas() {
        return (String)t5.A.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final String zzat() {
        return (String)t5.S.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final String zzau() {
        return (String)t5.U.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzb() {
        return (long)(((Long)t5.b.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzc() {
        return (long)(((Long)t5.c.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzd() {
        return (long)(((Long)t5.d.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zze() {
        return (long)(((Long)t5.g.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzf() {
        return (long)(((Long)t5.i.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzg() {
        return (long)(((Long)t5.j.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzh() {
        return (long)(((Long)t5.k.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzi() {
        return (long)(((Long)t5.l.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzj() {
        return (long)(((Long)t5.m.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzk() {
        return (long)(((Long)t5.n.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzl() {
        return (long)(((Long)t5.o.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzm() {
        return (long)(((Long)t5.p.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzn() {
        return (long)(((Long)t5.q.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzo() {
        return (long)(((Long)t5.r.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzp() {
        return (long)(((Long)t5.t.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzq() {
        return (long)(((Long)t5.u.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzr() {
        return (long)(((Long)t5.v.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzs() {
        return (long)(((Long)t5.w.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzt() {
        return (long)(((Long)t5.B.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzu() {
        return (long)(((Long)t5.C.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzv() {
        return (long)(((Long)t5.D.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzw() {
        return (long)(((Long)t5.E.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzx() {
        return (long)(((Long)t5.F.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzy() {
        return (long)(((Long)t5.G.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.u5
    public final long zzz() {
        return (long)(((Long)t5.H.zza()));
    }
}

