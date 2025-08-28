package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class NetworkConnectionInfo.NetworkType extends Enum {
    private static final NetworkConnectionInfo.NetworkType[] $VALUES;
    public static final enum NetworkConnectionInfo.NetworkType BLUETOOTH;
    public static final enum NetworkConnectionInfo.NetworkType DUMMY;
    public static final enum NetworkConnectionInfo.NetworkType ETHERNET;
    public static final enum NetworkConnectionInfo.NetworkType MOBILE;
    public static final enum NetworkConnectionInfo.NetworkType MOBILE_CBS;
    public static final enum NetworkConnectionInfo.NetworkType MOBILE_DUN;
    public static final enum NetworkConnectionInfo.NetworkType MOBILE_EMERGENCY;
    public static final enum NetworkConnectionInfo.NetworkType MOBILE_FOTA;
    public static final enum NetworkConnectionInfo.NetworkType MOBILE_HIPRI;
    public static final enum NetworkConnectionInfo.NetworkType MOBILE_IA;
    public static final enum NetworkConnectionInfo.NetworkType MOBILE_IMS;
    public static final enum NetworkConnectionInfo.NetworkType MOBILE_MMS;
    public static final enum NetworkConnectionInfo.NetworkType MOBILE_SUPL;
    public static final enum NetworkConnectionInfo.NetworkType NONE;
    public static final enum NetworkConnectionInfo.NetworkType PROXY;
    public static final enum NetworkConnectionInfo.NetworkType VPN;
    public static final enum NetworkConnectionInfo.NetworkType WIFI;
    public static final enum NetworkConnectionInfo.NetworkType WIFI_P2P;
    public static final enum NetworkConnectionInfo.NetworkType WIMAX;
    private final int value;
    private static final SparseArray valueMap;

    static {
        NetworkConnectionInfo.NetworkType.MOBILE = new NetworkConnectionInfo.NetworkType("MOBILE", 0, 0);
        NetworkConnectionInfo.NetworkType.WIFI = new NetworkConnectionInfo.NetworkType("WIFI", 1, 1);
        NetworkConnectionInfo.NetworkType.MOBILE_MMS = new NetworkConnectionInfo.NetworkType("MOBILE_MMS", 2, 2);
        NetworkConnectionInfo.NetworkType.MOBILE_SUPL = new NetworkConnectionInfo.NetworkType("MOBILE_SUPL", 3, 3);
        NetworkConnectionInfo.NetworkType.MOBILE_DUN = new NetworkConnectionInfo.NetworkType("MOBILE_DUN", 4, 4);
        NetworkConnectionInfo.NetworkType.MOBILE_HIPRI = new NetworkConnectionInfo.NetworkType("MOBILE_HIPRI", 5, 5);
        NetworkConnectionInfo.NetworkType.WIMAX = new NetworkConnectionInfo.NetworkType("WIMAX", 6, 6);
        NetworkConnectionInfo.NetworkType.BLUETOOTH = new NetworkConnectionInfo.NetworkType("BLUETOOTH", 7, 7);
        NetworkConnectionInfo.NetworkType.DUMMY = new NetworkConnectionInfo.NetworkType("DUMMY", 8, 8);
        NetworkConnectionInfo.NetworkType.ETHERNET = new NetworkConnectionInfo.NetworkType("ETHERNET", 9, 9);
        NetworkConnectionInfo.NetworkType.MOBILE_FOTA = new NetworkConnectionInfo.NetworkType("MOBILE_FOTA", 10, 10);
        NetworkConnectionInfo.NetworkType.MOBILE_IMS = new NetworkConnectionInfo.NetworkType("MOBILE_IMS", 11, 11);
        NetworkConnectionInfo.NetworkType.MOBILE_CBS = new NetworkConnectionInfo.NetworkType("MOBILE_CBS", 12, 12);
        NetworkConnectionInfo.NetworkType.WIFI_P2P = new NetworkConnectionInfo.NetworkType("WIFI_P2P", 13, 13);
        NetworkConnectionInfo.NetworkType.MOBILE_IA = new NetworkConnectionInfo.NetworkType("MOBILE_IA", 14, 14);
        NetworkConnectionInfo.NetworkType.MOBILE_EMERGENCY = new NetworkConnectionInfo.NetworkType("MOBILE_EMERGENCY", 15, 15);
        NetworkConnectionInfo.NetworkType.PROXY = new NetworkConnectionInfo.NetworkType("PROXY", 16, 16);
        NetworkConnectionInfo.NetworkType.VPN = new NetworkConnectionInfo.NetworkType("VPN", 17, 17);
        NetworkConnectionInfo.NetworkType.NONE = new NetworkConnectionInfo.NetworkType("NONE", 18, -1);
        NetworkConnectionInfo.NetworkType.$VALUES = new NetworkConnectionInfo.NetworkType[]{NetworkConnectionInfo.NetworkType.MOBILE, NetworkConnectionInfo.NetworkType.WIFI, NetworkConnectionInfo.NetworkType.MOBILE_MMS, NetworkConnectionInfo.NetworkType.MOBILE_SUPL, NetworkConnectionInfo.NetworkType.MOBILE_DUN, NetworkConnectionInfo.NetworkType.MOBILE_HIPRI, NetworkConnectionInfo.NetworkType.WIMAX, NetworkConnectionInfo.NetworkType.BLUETOOTH, NetworkConnectionInfo.NetworkType.DUMMY, NetworkConnectionInfo.NetworkType.ETHERNET, NetworkConnectionInfo.NetworkType.MOBILE_FOTA, NetworkConnectionInfo.NetworkType.MOBILE_IMS, NetworkConnectionInfo.NetworkType.MOBILE_CBS, NetworkConnectionInfo.NetworkType.WIFI_P2P, NetworkConnectionInfo.NetworkType.MOBILE_IA, NetworkConnectionInfo.NetworkType.MOBILE_EMERGENCY, NetworkConnectionInfo.NetworkType.PROXY, NetworkConnectionInfo.NetworkType.VPN, NetworkConnectionInfo.NetworkType.NONE};
        SparseArray sparseArray0 = new SparseArray();
        NetworkConnectionInfo.NetworkType.valueMap = sparseArray0;
        sparseArray0.put(0, NetworkConnectionInfo.NetworkType.MOBILE);
        sparseArray0.put(1, NetworkConnectionInfo.NetworkType.WIFI);
        sparseArray0.put(2, NetworkConnectionInfo.NetworkType.MOBILE_MMS);
        sparseArray0.put(3, NetworkConnectionInfo.NetworkType.MOBILE_SUPL);
        sparseArray0.put(4, NetworkConnectionInfo.NetworkType.MOBILE_DUN);
        sparseArray0.put(5, NetworkConnectionInfo.NetworkType.MOBILE_HIPRI);
        sparseArray0.put(6, NetworkConnectionInfo.NetworkType.WIMAX);
        sparseArray0.put(7, NetworkConnectionInfo.NetworkType.BLUETOOTH);
        sparseArray0.put(8, NetworkConnectionInfo.NetworkType.DUMMY);
        sparseArray0.put(9, NetworkConnectionInfo.NetworkType.ETHERNET);
        sparseArray0.put(10, NetworkConnectionInfo.NetworkType.MOBILE_FOTA);
        sparseArray0.put(11, NetworkConnectionInfo.NetworkType.MOBILE_IMS);
        sparseArray0.put(12, NetworkConnectionInfo.NetworkType.MOBILE_CBS);
        sparseArray0.put(13, NetworkConnectionInfo.NetworkType.WIFI_P2P);
        sparseArray0.put(14, NetworkConnectionInfo.NetworkType.MOBILE_IA);
        sparseArray0.put(15, NetworkConnectionInfo.NetworkType.MOBILE_EMERGENCY);
        sparseArray0.put(16, NetworkConnectionInfo.NetworkType.PROXY);
        sparseArray0.put(17, NetworkConnectionInfo.NetworkType.VPN);
        sparseArray0.put(-1, NetworkConnectionInfo.NetworkType.NONE);
    }

    private NetworkConnectionInfo.NetworkType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static NetworkConnectionInfo.NetworkType forNumber(int v) {
        return (NetworkConnectionInfo.NetworkType)NetworkConnectionInfo.NetworkType.valueMap.get(v);
    }

    public int getValue() {
        return this.value;
    }

    public static NetworkConnectionInfo.NetworkType valueOf(String s) {
        return (NetworkConnectionInfo.NetworkType)Enum.valueOf(NetworkConnectionInfo.NetworkType.class, s);
    }

    public static NetworkConnectionInfo.NetworkType[] values() {
        return (NetworkConnectionInfo.NetworkType[])NetworkConnectionInfo.NetworkType.$VALUES.clone();
    }
}

