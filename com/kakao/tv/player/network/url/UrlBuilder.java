package com.kakao.tv.player.network.url;

import android.net.Uri;
import androidx.compose.ui.contentcapture.a;
import com.kakao.tv.player.utils.PlayerLog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0002\u001A\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001F\u0010\n\u001A\u00020\t2\u0006\u0010\u0007\u001A\u00020\u00062\b\u0010\b\u001A\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000BJ\r\u0010\f\u001A\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u000E\u001A\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\u0010\u0010\rR\u0019\u0010\u0011\u001A\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000F\u001A\u0004\b\u0012\u0010\rR \u0010\u0014\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0017\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001B"}, d2 = {"Lcom/kakao/tv/player/network/url/UrlBuilder;", "", "Lcom/kakao/tv/player/network/url/UrlBuilder$Builder;", "builder", "<init>", "(Lcom/kakao/tv/player/network/url/UrlBuilder$Builder;)V", "", "key", "value", "Lkotlin/L;", "addQuery", "(Ljava/lang/String;Ljava/lang/Object;)V", "toUriString", "()Ljava/lang/String;", "host", "Ljava/lang/String;", "getHost", "path", "getPath", "Ljava/util/HashMap;", "pathMap", "Ljava/util/HashMap;", "Ljava/util/LinkedHashMap;", "queryMap", "Ljava/util/LinkedHashMap;", "Companion", "Builder", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class UrlBuilder {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0018\u001A\u00020\u0019J\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010\u001A\u001A\u00020\u0004J\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010\u001A\u001A\u00020\u0004J\u0018\u0010\u001B\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\u00042\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001J\u0018\u0010\u001D\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\u00042\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001R\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001C\u0010\t\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0006\"\u0004\b\u000B\u0010\bR&\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\rX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R&\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0013X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001E"}, d2 = {"Lcom/kakao/tv/player/network/url/UrlBuilder$Builder;", "", "()V", "host", "", "getHost", "()Ljava/lang/String;", "setHost", "(Ljava/lang/String;)V", "path", "getPath", "setPath", "pathMap", "Ljava/util/HashMap;", "getPathMap", "()Ljava/util/HashMap;", "setPathMap", "(Ljava/util/HashMap;)V", "queryMap", "Ljava/util/LinkedHashMap;", "getQueryMap", "()Ljava/util/LinkedHashMap;", "setQueryMap", "(Ljava/util/LinkedHashMap;)V", "build", "Lcom/kakao/tv/player/network/url/UrlBuilder;", "value", "pathVariable", "key", "query", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private String host;
        private String path;
        private HashMap pathMap;
        private LinkedHashMap queryMap;

        public Builder() {
            super();
            this.pathMap = new HashMap();
            this.queryMap = new LinkedHashMap();
        }

        public final UrlBuilder build() {
            return new UrlBuilder(this, null);
        }

        public final String getHost() {
            return this.host;
        }

        public final String getPath() {
            return this.path;
        }

        public final HashMap getPathMap() {
            return this.pathMap;
        }

        public final LinkedHashMap getQueryMap() {
            return this.queryMap;
        }

        public final Builder host(String s) {
            A.checkNotNullParameter(s, "value");
            this.host = s;
            return this;
        }

        public final Builder path(String s) {
            A.checkNotNullParameter(s, "value");
            this.path = s;
            return this;
        }

        public final Builder pathVariable(String s, Object object0) {
            A.checkNotNullParameter(s, "key");
            if(object0 == null) {
                object0 = "null";
            }
            this.pathMap.put(s, object0);
            return this;
        }

        public final Builder query(String s, Object object0) {
            A.checkNotNullParameter(s, "key");
            if(object0 == null) {
                object0 = "null";
            }
            this.queryMap.put(s, object0);
            return this;
        }

        public final void setHost(String s) {
            this.host = s;
        }

        public final void setPath(String s) {
            this.path = s;
        }

        public final void setPathMap(HashMap hashMap0) {
            A.checkNotNullParameter(hashMap0, "<set-?>");
            this.pathMap = hashMap0;
        }

        public final void setQueryMap(LinkedHashMap linkedHashMap0) {
            A.checkNotNullParameter(linkedHashMap0, "<set-?>");
            this.queryMap = linkedHashMap0;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001A\u00020\u0006H\u0007R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/network/url/UrlBuilder$Companion;", "", "()V", "URL_PATTERN", "", "builder", "Lcom/kakao/tv/player/network/url/UrlBuilder$Builder;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Builder builder() {
            return new Builder();
        }
    }

    public static final Companion Companion = null;
    private static final String URL_PATTERN = "^(http|https?):\\/\\/([^:\\/\\s]+)(:([^\\/]*))?((\\/[^\\s/\\/]+)*)?\\/?([^#\\s\\?]*)(\\?([^#\\s]*))?(#(\\w*))?$";
    private final String host;
    private final String path;
    private final HashMap pathMap;
    private final LinkedHashMap queryMap;

    static {
        UrlBuilder.Companion = new Companion(null);
    }

    private UrlBuilder(Builder urlBuilder$Builder0) {
        super();
        this.host = urlBuilder$Builder0.getHost();
        this.path = urlBuilder$Builder0.getPath();
        this.pathMap = urlBuilder$Builder0.getPathMap();
        this.queryMap = urlBuilder$Builder0.getQueryMap();
    }

    public UrlBuilder(Builder urlBuilder$Builder0, s s0) {
        this(urlBuilder$Builder0);
    }

    public final void addQuery(String s, Object object0) {
        A.checkNotNullParameter(s, "key");
        if(object0 != null) {
            this.queryMap.put(s, object0);
        }
    }

    public static final Builder builder() {
        return UrlBuilder.Companion.builder();
    }

    public final String getHost() {
        return this.host;
    }

    public final String getPath() {
        return this.path;
    }

    public final String toUriString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.host == null || this.host.length() == 0) {
            throw new UrlBuilderException("host must not be null!!");
        }
        stringBuilder0.append(this.host);
        if(this.path != null && this.path.length() != 0) {
            stringBuilder0.append(this.path);
        }
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "queryBuilder.toString()");
        if(T.contains$default(s, "?", false, 2, null)) {
            Uri uri0 = Uri.parse(stringBuilder0.toString());
            StringBuilder stringBuilder1 = new StringBuilder();
            A.checkNotNullExpressionValue(uri0, "uri");
            stringBuilder1.append(uri0.getScheme());
            stringBuilder1.append("://");
            stringBuilder1.append(uri0.getHost());
            stringBuilder1.append(uri0.getPath());
            for(Object object0: uri0.getQueryParameterNames()) {
                String s1 = (String)object0;
                String s2 = uri0.getQueryParameter(s1);
                if(s2 != null) {
                    A.checkNotNullExpressionValue(s1, "key");
                    this.queryMap.put(s1, s2);
                }
            }
            stringBuilder0 = stringBuilder1;
        }
        if(!this.queryMap.isEmpty()) {
            stringBuilder0.append("?");
            boolean z = true;
            for(Object object1: this.queryMap.keySet()) {
                if(z) {
                    z = false;
                }
                else {
                    stringBuilder0.append("&");
                }
                stringBuilder0.append(((String)object1));
                stringBuilder0.append("=");
                String s3 = String.valueOf(this.queryMap.get(((String)object1)));
                if(s3.length() != 0) {
                    try {
                        stringBuilder0.append(URLEncoder.encode(s3, "UTF-8"));
                    }
                    catch(UnsupportedEncodingException unsupportedEncodingException0) {
                        PlayerLog.e(unsupportedEncodingException0);
                    }
                }
            }
        }
        String s4 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s4, "queryBuilder.toString()");
        String s5 = s4;
        for(Object object2: this.pathMap.keySet()) {
            s5 = N.replace$default(s5, a.h('}', "{", ((String)object2)), String.valueOf(this.pathMap.get(((String)object2))), false, 4, null);
        }
        if(!Pattern.compile("^(http|https?):\\/\\/([^:\\/\\s]+)(:([^\\/]*))?((\\/[^\\s/\\/]+)*)?\\/?([^#\\s\\?]*)(\\?([^#\\s]*))?(#(\\w*))?$").matcher(s5).matches()) {
            throw new UrlBuilderException("not request url pattern.");
        }
        return s5;
    }
}

