package com.kakao.tv.player.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/player/utils/NetworkUtils;", "", "()V", "Companion", "NetworkStatus", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class NetworkUtils {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\tH\u0007J\u0010\u0010\n\u001A\u00020\u000B2\u0006\u0010\b\u001A\u00020\tH\u0007J\u0010\u0010\f\u001A\u00020\r2\u0006\u0010\b\u001A\u00020\tH\u0007J\u0010\u0010\u000E\u001A\u00020\r2\u0006\u0010\b\u001A\u00020\tH\u0007R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/utils/NetworkUtils$Companion;", "", "()V", "CONNECTION_TYPE_MOBILE", "", "CONNECTION_TYPE_NONE", "CONNECTION_TYPE_WIFI", "getConnectionType", "context", "Landroid/content/Context;", "getNetworkStatus", "Lcom/kakao/tv/player/utils/NetworkUtils$NetworkStatus;", "is3G4G", "", "isError", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final String getConnectionType(Context context0) {
            A.checkNotNullParameter(context0, "context");
            switch(NetworkUtils.Companion.WhenMappings.$EnumSwitchMapping$0[this.getNetworkStatus(context0).ordinal()]) {
                case 1: {
                    return "wifi";
                }
                case 2: {
                    return "wwan";
                }
                default: {
                    return "none";
                }
            }
        }

        public final NetworkStatus getNetworkStatus(Context context0) {
            A.checkNotNullParameter(context0, "context");
            Object object0 = context0.getSystemService("connectivity");
            if(object0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
            Network[] arr_network = ((ConnectivityManager)object0).getAllNetworks();
            A.checkNotNullExpressionValue(arr_network, "manager.allNetworks");
            int v = 0;
            boolean z = false;
            boolean z1 = false;
            while(v < arr_network.length) {
                NetworkCapabilities networkCapabilities0 = ((ConnectivityManager)object0).getNetworkCapabilities(arr_network[v]);
                if(networkCapabilities0 != null) {
                    A.checkNotNullExpressionValue(networkCapabilities0, "manager.getNetworkCapabi…eturn NetworkStatus.ERROR");
                    z1 = z1 || networkCapabilities0.hasCapability(12) && networkCapabilities0.hasTransport(0);
                    z = z || networkCapabilities0.hasCapability(12) && networkCapabilities0.hasTransport(1);
                    ++v;
                    continue;
                }
                return NetworkStatus.ERROR;
            }
            if(z) {
                return NetworkStatus.WIFI;
            }
            return z1 ? NetworkStatus.MOBILE : NetworkStatus.ERROR;
        }

        public final boolean is3G4G(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return this.getNetworkStatus(context0) == NetworkStatus.MOBILE;
        }

        public final boolean isError(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return this.getNetworkStatus(context0) == NetworkStatus.ERROR;
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/utils/NetworkUtils$NetworkStatus;", "", "(Ljava/lang/String;I)V", "MOBILE", "WIFI", "ERROR", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class NetworkStatus extends Enum {
        private static final NetworkStatus[] $VALUES;
        public static final enum NetworkStatus ERROR;
        public static final enum NetworkStatus MOBILE;
        public static final enum NetworkStatus WIFI;

        static {
            NetworkStatus.MOBILE = new NetworkStatus("MOBILE", 0);
            NetworkStatus.WIFI = new NetworkStatus("WIFI", 1);
            NetworkStatus.ERROR = new NetworkStatus("ERROR", 2);
            NetworkStatus.$VALUES = new NetworkStatus[]{NetworkStatus.MOBILE, NetworkStatus.WIFI, NetworkStatus.ERROR};
        }

        private NetworkStatus(String s, int v) {
            super(s, v);
        }

        public static NetworkStatus valueOf(String s) {
            return (NetworkStatus)Enum.valueOf(NetworkStatus.class, s);
        }

        public static NetworkStatus[] values() {
            return (NetworkStatus[])NetworkStatus.$VALUES.clone();
        }
    }

    public static final String CONNECTION_TYPE_MOBILE = "wwan";
    public static final String CONNECTION_TYPE_NONE = "none";
    public static final String CONNECTION_TYPE_WIFI = "wifi";
    public static final Companion Companion;

    static {
        NetworkUtils.Companion = new Companion(null);
    }

    public NetworkUtils() {
        super();
    }

    public static final String getConnectionType(Context context0) {
        return NetworkUtils.Companion.getConnectionType(context0);
    }

    public static final NetworkStatus getNetworkStatus(Context context0) {
        return NetworkUtils.Companion.getNetworkStatus(context0);
    }

    public static final boolean is3G4G(Context context0) {
        return NetworkUtils.Companion.is3G4G(context0);
    }

    public static final boolean isError(Context context0) {
        return NetworkUtils.Companion.isError(context0);
    }
}

