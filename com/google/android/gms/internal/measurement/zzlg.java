package com.google.android.gms.internal.measurement;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzlg extends Enum {
    public static final enum zzlg zza;
    public static final enum zzlg zzb;
    public static final enum zzlg zzc;
    private static final zzlg[] zzd;

    static {
        zzlg.zza = new zzlg("PROTO2", 0);
        zzlg.zzb = new zzlg("PROTO3", 1);
        zzlg.zzc = new zzlg("EDITIONS", 2);
        zzlg.zzd = new zzlg[]{zzlg.zza, zzlg.zzb, zzlg.zzc};
    }

    private zzlg(String s, int v) {
        super(s, v);
    }

    public static zzlg[] values() {
        return (zzlg[])zzlg.zzd.clone();
    }
}

