package com.kakao.tv.player.player.drm;

import android.net.Uri;
import android.util.Base64;
import com.kakao.tv.common.model.DrmInfo;
import com.kakao.tv.player.network.request.http.UserAgent;
import h4.j;
import h4.k;
import h4.q;
import h4.r;
import h4.v;
import h4.w;
import h4.y;
import j4.Y;
import java.nio.charset.Charset;
import java.util.Map.Entry;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.e;
import org.json.JSONObject;
import w3.D;
import w3.t;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001F\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u001F\u0010\u000E\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\rH\u0016¢\u0006\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0011\u001A\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0017\u001A\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/kakao/tv/player/player/drm/KakaoDrmCallback;", "Lw3/D;", "Lcom/kakao/tv/common/model/DrmInfo;", "drmInfo", "<init>", "(Lcom/kakao/tv/common/model/DrmInfo;)V", "Ljava/util/UUID;", "uuid", "Lw3/y;", "request", "", "executeProvisionRequest", "(Ljava/util/UUID;Lw3/y;)[B", "Lw3/t;", "executeKeyRequest", "(Ljava/util/UUID;Lw3/t;)[B", "Lh4/r;", "dataSourceFactory", "Lh4/r;", "Lcom/kakao/tv/common/model/DrmInfo;", "", "getLicenseUrl", "()Ljava/lang/String;", "licenseUrl", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoDrmCallback implements D {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\b\u0010\t\u001A\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\u000B\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/tv/player/player/drm/KakaoDrmCallback$Companion;", "", "<init>", "()V", "Lh4/w;", "dataSourceFactory", "", "url", "", "requestBody", "", "requestProperties", "execute", "(Lh4/w;Ljava/lang/String;[BLjava/util/Map;)[B", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public static final byte[] access$execute(Companion kakaoDrmCallback$Companion0, w w0, String s, byte[] arr_b, Map map0) {
            return kakaoDrmCallback$Companion0.execute(w0, s, arr_b, map0);
        }

        private final byte[] execute(w w0, String s, byte[] arr_b, Map map0) {
            byte[] arr_b1;
            y y0 = ((v)w0).createDataSource();
            if(map0 != null) {
                for(Object object0: map0.entrySet()) {
                    ((q)y0).setRequestProperty(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
                }
            }
            j j0 = new j(y0, new k(Uri.parse(s), 2, arr_b, 0L, 0L, -1L, null, 1));
            try {
                arr_b1 = Y.toByteArray(j0);
                A.checkNotNullExpressionValue(arr_b1, "Util.toByteArray(it)");
                try {
                    byte[] arr_b2 = Base64.decode(new JSONObject(new String(arr_b1, e.UTF_8)).getString("payload"), 2);
                    A.checkNotNullExpressionValue(arr_b2, "Base64.decode(payload, Base64.NO_WRAP)");
                    arr_b1 = arr_b2;
                }
                catch(Exception exception0) {
                    exception0.printStackTrace();
                }
            }
            catch(Throwable throwable0) {
                c.closeFinally(j0, throwable0);
                throw throwable0;
            }
            c.closeFinally(j0, null);
            return arr_b1;
        }

        public static byte[] execute$default(Companion kakaoDrmCallback$Companion0, w w0, String s, byte[] arr_b, Map map0, int v, Object object0) {
            if((v & 8) != 0) {
                map0 = null;
            }
            return kakaoDrmCallback$Companion0.execute(w0, s, arr_b, map0);
        }
    }

    public static final Companion Companion;
    private final r dataSourceFactory;
    private final DrmInfo drmInfo;

    static {
        KakaoDrmCallback.Companion = new Companion(null);
    }

    public KakaoDrmCallback(DrmInfo drmInfo0) {
        A.checkNotNullParameter(drmInfo0, "drmInfo");
        super();
        this.drmInfo = drmInfo0;
        this.dataSourceFactory = new r(UserAgent.INSTANCE.getData());
    }

    @Override  // w3.D
    public byte[] executeKeyRequest(UUID uUID0, t t0) {
        A.checkNotNullParameter(uUID0, "uuid");
        A.checkNotNullParameter(t0, "request");
        Map map0 = F0.mapOf(kotlin.t.to("Content-Type", "application/x-www-form-urlencoded"));
        String s = Base64.encodeToString(t0.getData(), 2);
        String s1 = "token=" + this.drmInfo.getToken() + "&provider=" + this.drmInfo.getProvider() + "&payload=" + s;
        Companion kakaoDrmCallback$Companion0 = KakaoDrmCallback.Companion;
        r r0 = this.dataSourceFactory;
        String s2 = this.getLicenseUrl();
        Charset charset0 = e.UTF_8;
        if(s1 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] arr_b = s1.getBytes(charset0);
        A.checkNotNullExpressionValue(arr_b, "(this as java.lang.String).getBytes(charset)");
        return Companion.access$execute(kakaoDrmCallback$Companion0, r0, s2, arr_b, map0);
    }

    @Override  // w3.D
    public byte[] executeProvisionRequest(UUID uUID0, w3.y y0) {
        A.checkNotNullParameter(uUID0, "uuid");
        A.checkNotNullParameter(y0, "request");
        return Companion.access$execute(KakaoDrmCallback.Companion, this.dataSourceFactory, y0.getDefaultUrl() + "&signedRequest=" + Y.fromUtf8Bytes(y0.getData()), null, null);
    }

    private final String getLicenseUrl() {
        String s = this.drmInfo.getLicenseUrl();
        return s == null ? "https://drm-license.dev.kakaopage.com/v1/license" : s;
    }
}

