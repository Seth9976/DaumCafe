package com.kakao.tv.player.common.delegate;

import androidx.compose.animation.j0;
import com.google.gson.d;
import com.kakao.tv.player.network.request.http.HttpRequest;
import com.kakao.tv.player.network.url.UrlBuilder.Builder;
import com.kakao.tv.player.network.url.UrlBuilder;
import com.kakao.tv.player.utils.PlayerLog;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001:\u0003\u0005\u0006\u0007B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/common/delegate/TrackingEvent;", "", "()V", "toRequest", "Lcom/kakao/tv/player/network/request/http/HttpRequest;", "PCT", "PVT", "QOE", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class TrackingEvent {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u000F\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0010\u001A\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\b\u0010\u0018\u001A\u00020\u0019H\u0016J\t\u0010\u001A\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\tR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\t¨\u0006\u001B"}, d2 = {"Lcom/kakao/tv/player/common/delegate/TrackingEvent$PCT;", "Lcom/kakao/tv/player/common/delegate/TrackingEvent;", "url", "", "action", "value1", "value2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getUrl", "getValue1", "getValue2", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toRequest", "Lcom/kakao/tv/player/network/request/http/HttpRequest;", "toString", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class PCT extends TrackingEvent {
        private final String action;
        private final String url;
        private final String value1;
        private final String value2;

        public PCT(String s, String s1, String s2, String s3) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(s1, "action");
            super();
            this.url = s;
            this.action = s1;
            this.value1 = s2;
            this.value2 = s3;
        }

        public PCT(String s, String s1, String s2, String s3, int v, s s4) {
            if((v & 4) != 0) {
                s2 = null;
            }
            if((v & 8) != 0) {
                s3 = null;
            }
            this(s, s1, s2, s3);
        }

        public final String component1() {
            return this.url;
        }

        public final String component2() {
            return this.action;
        }

        public final String component3() {
            return this.value1;
        }

        public final String component4() {
            return this.value2;
        }

        public final PCT copy(String s, String s1, String s2, String s3) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(s1, "action");
            return new PCT(s, s1, s2, s3);
        }

        public static PCT copy$default(PCT trackingEvent$PCT0, String s, String s1, String s2, String s3, int v, Object object0) {
            if((v & 1) != 0) {
                s = trackingEvent$PCT0.url;
            }
            if((v & 2) != 0) {
                s1 = trackingEvent$PCT0.action;
            }
            if((v & 4) != 0) {
                s2 = trackingEvent$PCT0.value1;
            }
            if((v & 8) != 0) {
                s3 = trackingEvent$PCT0.value2;
            }
            return trackingEvent$PCT0.copy(s, s1, s2, s3);
        }

        // 去混淆评级： 中等(50)
        @Override
        public boolean equals(Object object0) {
            return this == object0 || object0 instanceof PCT && A.areEqual(this.url, ((PCT)object0).url) && A.areEqual(this.action, ((PCT)object0).action) && A.areEqual(this.value1, ((PCT)object0).value1) && A.areEqual(this.value2, ((PCT)object0).value2);
        }

        public final String getAction() {
            return this.action;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getValue1() {
            return this.value1;
        }

        public final String getValue2() {
            return this.value2;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.url == null ? 0 : this.url.hashCode();
            int v2 = this.action == null ? 0 : this.action.hashCode();
            int v3 = this.value1 == null ? 0 : this.value1.hashCode();
            String s = this.value2;
            if(s != null) {
                v = s.hashCode();
            }
            return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
        }

        @Override  // com.kakao.tv.player.common.delegate.TrackingEvent
        public HttpRequest toRequest() {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("Logger-Type", "kakaotv/pct");
            Builder urlBuilder$Builder0 = UrlBuilder.Companion.builder().host(this.url).query("literal1", this.action);
            String s = this.value1;
            if(s != null) {
                urlBuilder$Builder0.query("literal2", s);
            }
            String s1 = this.value2;
            if(s1 != null) {
                urlBuilder$Builder0.query("literal3", s1);
            }
            String s2 = urlBuilder$Builder0.build().toUriString();
            return HttpRequest.Companion.builder(s2).headers(hashMap0).build();
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("PCT(url=");
            stringBuilder0.append(this.url);
            stringBuilder0.append(", action=");
            stringBuilder0.append(this.action);
            stringBuilder0.append(", value1=");
            stringBuilder0.append(this.value1);
            stringBuilder0.append(", value2=");
            return j0.r(stringBuilder0, this.value2, ")");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\f\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J)\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\b\u0010\u0015\u001A\u00020\u0016H\u0016J\t\u0010\u0017\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/kakao/tv/player/common/delegate/TrackingEvent$PVT;", "Lcom/kakao/tv/player/common/delegate/TrackingEvent;", "url", "", "adid", "prefix", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdid", "()Ljava/lang/String;", "getPrefix", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toRequest", "Lcom/kakao/tv/player/network/request/http/HttpRequest;", "toString", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class PVT extends TrackingEvent {
        private final String adid;
        private final String prefix;
        private final String url;

        public PVT(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(s2, "prefix");
            super();
            this.url = s;
            this.adid = s1;
            this.prefix = s2;
        }

        public PVT(String s, String s1, String s2, int v, s s3) {
            if((v & 2) != 0) {
                s1 = null;
            }
            if((v & 4) != 0) {
                s2 = "";
            }
            this(s, s1, s2);
        }

        public final String component1() {
            return this.url;
        }

        public final String component2() {
            return this.adid;
        }

        public final String component3() {
            return this.prefix;
        }

        public final PVT copy(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(s2, "prefix");
            return new PVT(s, s1, s2);
        }

        public static PVT copy$default(PVT trackingEvent$PVT0, String s, String s1, String s2, int v, Object object0) {
            if((v & 1) != 0) {
                s = trackingEvent$PVT0.url;
            }
            if((v & 2) != 0) {
                s1 = trackingEvent$PVT0.adid;
            }
            if((v & 4) != 0) {
                s2 = trackingEvent$PVT0.prefix;
            }
            return trackingEvent$PVT0.copy(s, s1, s2);
        }

        // 去混淆评级： 低(40)
        @Override
        public boolean equals(Object object0) {
            return this == object0 || object0 instanceof PVT && A.areEqual(this.url, ((PVT)object0).url) && A.areEqual(this.adid, ((PVT)object0).adid) && A.areEqual(this.prefix, ((PVT)object0).prefix);
        }

        public final String getAdid() {
            return this.adid;
        }

        public final String getPrefix() {
            return this.prefix;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.url == null ? 0 : this.url.hashCode();
            int v2 = this.adid == null ? 0 : this.adid.hashCode();
            String s = this.prefix;
            if(s != null) {
                v = s.hashCode();
            }
            return (v1 * 0x1F + v2) * 0x1F + v;
        }

        @Override  // com.kakao.tv.player.common.delegate.TrackingEvent
        public HttpRequest toRequest() {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("Logger-Type", "kakaotv/pvt");
            hashMap0.put("Logger-Prefix", this.prefix);
            return new com.kakao.tv.player.network.request.http.HttpRequest.Builder(this.url).headers(hashMap0).addHeader("X-KAKAOTV-ADID", this.adid).build();
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("PVT(url=");
            stringBuilder0.append(this.url);
            stringBuilder0.append(", adid=");
            stringBuilder0.append(this.adid);
            stringBuilder0.append(", prefix=");
            return j0.r(stringBuilder0, this.prefix, ")");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u0011\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0012\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0013\u001A\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001J\b\u0010\u001B\u001A\u00020\u001CH\u0016J\t\u0010\u001D\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\nR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\n¨\u0006\u001E"}, d2 = {"Lcom/kakao/tv/player/common/delegate/TrackingEvent$QOE;", "Lcom/kakao/tv/player/common/delegate/TrackingEvent;", "url", "", "event", "numeric1", "literal1", "resolution", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEvent", "()Ljava/lang/String;", "getLiteral1", "getNumeric1", "getResolution", "getUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toRequest", "Lcom/kakao/tv/player/network/request/http/HttpRequest;", "toString", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class QOE extends TrackingEvent {
        private final String event;
        private final String literal1;
        private final String numeric1;
        private final String resolution;
        private final String url;

        public QOE(String s, String s1, String s2, String s3, String s4) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(s1, "event");
            super();
            this.url = s;
            this.event = s1;
            this.numeric1 = s2;
            this.literal1 = s3;
            this.resolution = s4;
        }

        public QOE(String s, String s1, String s2, String s3, String s4, int v, s s5) {
            this(s, s1, ((v & 4) == 0 ? s2 : null), ((v & 8) == 0 ? s3 : null), ((v & 16) == 0 ? s4 : null));
        }

        public final String component1() {
            return this.url;
        }

        public final String component2() {
            return this.event;
        }

        public final String component3() {
            return this.numeric1;
        }

        public final String component4() {
            return this.literal1;
        }

        public final String component5() {
            return this.resolution;
        }

        public final QOE copy(String s, String s1, String s2, String s3, String s4) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(s1, "event");
            return new QOE(s, s1, s2, s3, s4);
        }

        public static QOE copy$default(QOE trackingEvent$QOE0, String s, String s1, String s2, String s3, String s4, int v, Object object0) {
            if((v & 1) != 0) {
                s = trackingEvent$QOE0.url;
            }
            if((v & 2) != 0) {
                s1 = trackingEvent$QOE0.event;
            }
            if((v & 4) != 0) {
                s2 = trackingEvent$QOE0.numeric1;
            }
            if((v & 8) != 0) {
                s3 = trackingEvent$QOE0.literal1;
            }
            if((v & 16) != 0) {
                s4 = trackingEvent$QOE0.resolution;
            }
            return trackingEvent$QOE0.copy(s, s1, s2, s3, s4);
        }

        // 去混淆评级： 中等(60)
        @Override
        public boolean equals(Object object0) {
            return this == object0 || object0 instanceof QOE && A.areEqual(this.url, ((QOE)object0).url) && A.areEqual(this.event, ((QOE)object0).event) && A.areEqual(this.numeric1, ((QOE)object0).numeric1) && A.areEqual(this.literal1, ((QOE)object0).literal1) && A.areEqual(this.resolution, ((QOE)object0).resolution);
        }

        public final String getEvent() {
            return this.event;
        }

        public final String getLiteral1() {
            return this.literal1;
        }

        public final String getNumeric1() {
            return this.numeric1;
        }

        public final String getResolution() {
            return this.resolution;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.url == null ? 0 : this.url.hashCode();
            int v2 = this.event == null ? 0 : this.event.hashCode();
            int v3 = this.numeric1 == null ? 0 : this.numeric1.hashCode();
            int v4 = this.literal1 == null ? 0 : this.literal1.hashCode();
            String s = this.resolution;
            if(s != null) {
                v = s.hashCode();
            }
            return (((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
        }

        @Override  // com.kakao.tv.player.common.delegate.TrackingEvent
        public HttpRequest toRequest() {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("Logger-Type", "kakaotv/qoe");
            UrlBuilder urlBuilder0 = UrlBuilder.Companion.builder().host(this.url).build();
            HashMap hashMap1 = new HashMap();
            hashMap1.put("event", this.event);
            String s = this.numeric1;
            if(s != null) {
                hashMap1.put("n1", s);
            }
            String s1 = this.literal1;
            if(s1 != null) {
                hashMap1.put("l1", s1);
            }
            String s2 = this.resolution;
            if(s2 != null) {
                hashMap1.put("rslu", s2);
            }
            String s3 = new d().toJson(hashMap1);
            PlayerLog.i(("[QOE]: body=" + s3), new Object[0]);
            String s4 = urlBuilder0.toUriString();
            com.kakao.tv.player.network.request.http.HttpRequest.Builder httpRequest$Builder0 = HttpRequest.Companion.builder(s4).headers(hashMap0);
            A.checkNotNullExpressionValue(s3, "body");
            return httpRequest$Builder0.bodyString(s3).method("POST").build();
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("QOE(url=");
            stringBuilder0.append(this.url);
            stringBuilder0.append(", event=");
            stringBuilder0.append(this.event);
            stringBuilder0.append(", numeric1=");
            stringBuilder0.append(this.numeric1);
            stringBuilder0.append(", literal1=");
            stringBuilder0.append(this.literal1);
            stringBuilder0.append(", resolution=");
            return j0.r(stringBuilder0, this.resolution, ")");
        }
    }

    public TrackingEvent() {
        super();
    }

    public abstract HttpRequest toRequest();
}

