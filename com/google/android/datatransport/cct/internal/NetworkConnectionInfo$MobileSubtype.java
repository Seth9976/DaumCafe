package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class NetworkConnectionInfo.MobileSubtype extends Enum {
    private static final NetworkConnectionInfo.MobileSubtype[] $VALUES;
    public static final enum NetworkConnectionInfo.MobileSubtype CDMA;
    public static final enum NetworkConnectionInfo.MobileSubtype COMBINED;
    public static final enum NetworkConnectionInfo.MobileSubtype EDGE;
    public static final enum NetworkConnectionInfo.MobileSubtype EHRPD;
    public static final enum NetworkConnectionInfo.MobileSubtype EVDO_0;
    public static final enum NetworkConnectionInfo.MobileSubtype EVDO_A;
    public static final enum NetworkConnectionInfo.MobileSubtype EVDO_B;
    public static final enum NetworkConnectionInfo.MobileSubtype GPRS;
    public static final enum NetworkConnectionInfo.MobileSubtype GSM;
    public static final enum NetworkConnectionInfo.MobileSubtype HSDPA;
    public static final enum NetworkConnectionInfo.MobileSubtype HSPA;
    public static final enum NetworkConnectionInfo.MobileSubtype HSPAP;
    public static final enum NetworkConnectionInfo.MobileSubtype HSUPA;
    public static final enum NetworkConnectionInfo.MobileSubtype IDEN;
    public static final enum NetworkConnectionInfo.MobileSubtype IWLAN;
    public static final enum NetworkConnectionInfo.MobileSubtype LTE;
    public static final enum NetworkConnectionInfo.MobileSubtype LTE_CA;
    public static final enum NetworkConnectionInfo.MobileSubtype RTT;
    public static final enum NetworkConnectionInfo.MobileSubtype TD_SCDMA;
    public static final enum NetworkConnectionInfo.MobileSubtype UMTS;
    public static final enum NetworkConnectionInfo.MobileSubtype UNKNOWN_MOBILE_SUBTYPE;
    private final int value;
    private static final SparseArray valueMap;

    static {
        NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE = new NetworkConnectionInfo.MobileSubtype("UNKNOWN_MOBILE_SUBTYPE", 0, 0);
        NetworkConnectionInfo.MobileSubtype.GPRS = new NetworkConnectionInfo.MobileSubtype("GPRS", 1, 1);
        NetworkConnectionInfo.MobileSubtype.EDGE = new NetworkConnectionInfo.MobileSubtype("EDGE", 2, 2);
        NetworkConnectionInfo.MobileSubtype.UMTS = new NetworkConnectionInfo.MobileSubtype("UMTS", 3, 3);
        NetworkConnectionInfo.MobileSubtype.CDMA = new NetworkConnectionInfo.MobileSubtype("CDMA", 4, 4);
        NetworkConnectionInfo.MobileSubtype.EVDO_0 = new NetworkConnectionInfo.MobileSubtype("EVDO_0", 5, 5);
        NetworkConnectionInfo.MobileSubtype.EVDO_A = new NetworkConnectionInfo.MobileSubtype("EVDO_A", 6, 6);
        NetworkConnectionInfo.MobileSubtype.RTT = new NetworkConnectionInfo.MobileSubtype("RTT", 7, 7);
        NetworkConnectionInfo.MobileSubtype.HSDPA = new NetworkConnectionInfo.MobileSubtype("HSDPA", 8, 8);
        NetworkConnectionInfo.MobileSubtype.HSUPA = new NetworkConnectionInfo.MobileSubtype("HSUPA", 9, 9);
        NetworkConnectionInfo.MobileSubtype.HSPA = new NetworkConnectionInfo.MobileSubtype("HSPA", 10, 10);
        NetworkConnectionInfo.MobileSubtype.IDEN = new NetworkConnectionInfo.MobileSubtype("IDEN", 11, 11);
        NetworkConnectionInfo.MobileSubtype.EVDO_B = new NetworkConnectionInfo.MobileSubtype("EVDO_B", 12, 12);
        NetworkConnectionInfo.MobileSubtype.LTE = new NetworkConnectionInfo.MobileSubtype("LTE", 13, 13);
        NetworkConnectionInfo.MobileSubtype.EHRPD = new NetworkConnectionInfo.MobileSubtype("EHRPD", 14, 14);
        NetworkConnectionInfo.MobileSubtype.HSPAP = new NetworkConnectionInfo.MobileSubtype("HSPAP", 15, 15);
        NetworkConnectionInfo.MobileSubtype.GSM = new NetworkConnectionInfo.MobileSubtype("GSM", 16, 16);
        NetworkConnectionInfo.MobileSubtype.TD_SCDMA = new NetworkConnectionInfo.MobileSubtype("TD_SCDMA", 17, 17);
        NetworkConnectionInfo.MobileSubtype.IWLAN = new NetworkConnectionInfo.MobileSubtype("IWLAN", 18, 18);
        NetworkConnectionInfo.MobileSubtype.LTE_CA = new NetworkConnectionInfo.MobileSubtype("LTE_CA", 19, 19);
        NetworkConnectionInfo.MobileSubtype.COMBINED = new NetworkConnectionInfo.MobileSubtype("COMBINED", 20, 100);
        NetworkConnectionInfo.MobileSubtype.$VALUES = new NetworkConnectionInfo.MobileSubtype[]{NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE, NetworkConnectionInfo.MobileSubtype.GPRS, NetworkConnectionInfo.MobileSubtype.EDGE, NetworkConnectionInfo.MobileSubtype.UMTS, NetworkConnectionInfo.MobileSubtype.CDMA, NetworkConnectionInfo.MobileSubtype.EVDO_0, NetworkConnectionInfo.MobileSubtype.EVDO_A, NetworkConnectionInfo.MobileSubtype.RTT, NetworkConnectionInfo.MobileSubtype.HSDPA, NetworkConnectionInfo.MobileSubtype.HSUPA, NetworkConnectionInfo.MobileSubtype.HSPA, NetworkConnectionInfo.MobileSubtype.IDEN, NetworkConnectionInfo.MobileSubtype.EVDO_B, NetworkConnectionInfo.MobileSubtype.LTE, NetworkConnectionInfo.MobileSubtype.EHRPD, NetworkConnectionInfo.MobileSubtype.HSPAP, NetworkConnectionInfo.MobileSubtype.GSM, NetworkConnectionInfo.MobileSubtype.TD_SCDMA, NetworkConnectionInfo.MobileSubtype.IWLAN, NetworkConnectionInfo.MobileSubtype.LTE_CA, NetworkConnectionInfo.MobileSubtype.COMBINED};
        SparseArray sparseArray0 = new SparseArray();
        NetworkConnectionInfo.MobileSubtype.valueMap = sparseArray0;
        sparseArray0.put(0, NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE);
        sparseArray0.put(1, NetworkConnectionInfo.MobileSubtype.GPRS);
        sparseArray0.put(2, NetworkConnectionInfo.MobileSubtype.EDGE);
        sparseArray0.put(3, NetworkConnectionInfo.MobileSubtype.UMTS);
        sparseArray0.put(4, NetworkConnectionInfo.MobileSubtype.CDMA);
        sparseArray0.put(5, NetworkConnectionInfo.MobileSubtype.EVDO_0);
        sparseArray0.put(6, NetworkConnectionInfo.MobileSubtype.EVDO_A);
        sparseArray0.put(7, NetworkConnectionInfo.MobileSubtype.RTT);
        sparseArray0.put(8, NetworkConnectionInfo.MobileSubtype.HSDPA);
        sparseArray0.put(9, NetworkConnectionInfo.MobileSubtype.HSUPA);
        sparseArray0.put(10, NetworkConnectionInfo.MobileSubtype.HSPA);
        sparseArray0.put(11, NetworkConnectionInfo.MobileSubtype.IDEN);
        sparseArray0.put(12, NetworkConnectionInfo.MobileSubtype.EVDO_B);
        sparseArray0.put(13, NetworkConnectionInfo.MobileSubtype.LTE);
        sparseArray0.put(14, NetworkConnectionInfo.MobileSubtype.EHRPD);
        sparseArray0.put(15, NetworkConnectionInfo.MobileSubtype.HSPAP);
        sparseArray0.put(16, NetworkConnectionInfo.MobileSubtype.GSM);
        sparseArray0.put(17, NetworkConnectionInfo.MobileSubtype.TD_SCDMA);
        sparseArray0.put(18, NetworkConnectionInfo.MobileSubtype.IWLAN);
        sparseArray0.put(19, NetworkConnectionInfo.MobileSubtype.LTE_CA);
    }

    private NetworkConnectionInfo.MobileSubtype(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static NetworkConnectionInfo.MobileSubtype forNumber(int v) {
        return (NetworkConnectionInfo.MobileSubtype)NetworkConnectionInfo.MobileSubtype.valueMap.get(v);
    }

    public int getValue() {
        return this.value;
    }

    public static NetworkConnectionInfo.MobileSubtype valueOf(String s) {
        return (NetworkConnectionInfo.MobileSubtype)Enum.valueOf(NetworkConnectionInfo.MobileSubtype.class, s);
    }

    public static NetworkConnectionInfo.MobileSubtype[] values() {
        return (NetworkConnectionInfo.MobileSubtype[])NetworkConnectionInfo.MobileSubtype.$VALUES.clone();
    }
}

