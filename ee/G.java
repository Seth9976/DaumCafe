package ee;

import Zd.c;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import okio.ByteString;

public final class g {
    public static final ByteString CONNECTION_PREFACE = null;
    public static final int FLAG_ACK = 1;
    public static final int FLAG_COMPRESSED = 0x20;
    public static final int FLAG_END_HEADERS = 4;
    public static final int FLAG_END_PUSH_PROMISE = 4;
    public static final int FLAG_END_STREAM = 1;
    public static final int FLAG_NONE = 0;
    public static final int FLAG_PADDED = 8;
    public static final int FLAG_PRIORITY = 0x20;
    public static final int INITIAL_MAX_FRAME_SIZE = 0x4000;
    public static final g INSTANCE = null;
    public static final int TYPE_CONTINUATION = 9;
    public static final int TYPE_DATA = 0;
    public static final int TYPE_GOAWAY = 7;
    public static final int TYPE_HEADERS = 1;
    public static final int TYPE_PING = 6;
    public static final int TYPE_PRIORITY = 2;
    public static final int TYPE_PUSH_PROMISE = 5;
    public static final int TYPE_RST_STREAM = 3;
    public static final int TYPE_SETTINGS = 4;
    public static final int TYPE_WINDOW_UPDATE = 8;
    public static final String[] a;
    public static final String[] b;
    public static final String[] c;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.CONNECTION_PREFACE = ByteString.Companion.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        g.a = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        g.b = new String[0x40];
        String[] arr_s = new String[0x100];
        for(int v1 = 0; v1 < 0x100; ++v1) {
            String s = Integer.toBinaryString(v1);
            A.checkNotNullExpressionValue(s, "toBinaryString(it)");
            arr_s[v1] = N.replace$default(c.format("%8s", new Object[]{s}), ' ', '0', false, 4, null);
        }
        g.c = arr_s;
        g.b[0] = "";
        g.b[1] = "END_STREAM";
        g.b[8] = "PADDED";
        g.b[9] = j0.r(new StringBuilder(), g.b[1], "|PADDED");
        g.b[4] = "END_HEADERS";
        g.b[0x20] = "PRIORITY";
        g.b[36] = "END_HEADERS|PRIORITY";
        for(int v2 = 0; v2 < 3; ++v2) {
            int v3 = new int[]{4, 0x20, 36}[v2];
            g.b[1 | v3] = g.b[1] + '|' + g.b[v3];
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append(g.b[1]);
            stringBuilder0.append('|');
            g.b[1 | v3 | 8] = j0.r(stringBuilder0, g.b[v3], "|PADDED");
        }
        for(int v = 0; v < g.b.length; ++v) {
            String[] arr_s1 = g.b;
            if(arr_s1[v] == null) {
                arr_s1[v] = g.c[v];
            }
        }
    }

    public final String formatFlags(int v, int v1) {
        String s;
        if(v1 == 0) {
            return "";
        }
        String[] arr_s = g.c;
        switch(v) {
            case 4: 
            case 6: {
                return v1 == 1 ? "ACK" : arr_s[v1];
            }
            case 2: 
            case 3: 
            case 7: 
            case 8: {
                return arr_s[v1];
            }
            default: {
                String[] arr_s1 = g.b;
                if(v1 < arr_s1.length) {
                    s = arr_s1[v1];
                    A.checkNotNull(s);
                }
                else {
                    s = arr_s[v1];
                }
                if(v == 5 && (v1 & 4) != 0) {
                    return N.replace$default(s, "HEADERS", "PUSH_PROMISE", false, 4, null);
                }
                return v != 0 || (v1 & 0x20) == 0 ? s : N.replace$default(s, "PRIORITY", "COMPRESSED", false, 4, null);
            }
        }
    }

    public final String formattedType$okhttp(int v) {
        return v >= g.a.length ? c.format("0x%02x", new Object[]{v}) : g.a[v];
    }

    public final String frameLog(boolean z, int v, int v1, int v2, int v3) {
        String s = this.formattedType$okhttp(v2);
        String s1 = this.formatFlags(v2, v3);
        return z ? c.format("%s 0x%08x %5d %-13s %s", new Object[]{"<<", v, v1, s, s1}) : c.format("%s 0x%08x %5d %-13s %s", new Object[]{">>", v, v1, s, s1});
    }
}

