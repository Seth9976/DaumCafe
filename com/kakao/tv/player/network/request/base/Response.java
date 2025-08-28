package com.kakao.tv.player.network.request.base;

import com.kakao.tv.player.network.request.http.HttpRequest;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import kotlin.text.e;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\"BA\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u000B0\n\u0012\u0006\u0010\f\u001A\u00020\r¢\u0006\u0002\u0010\u000ER\u0011\u0010\f\u001A\u00020\r¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0011\u001A\u00020\b8F¢\u0006\u0006\u001A\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u000B0\n¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u001D\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001A\u00020\u00198F¢\u0006\u0006\u001A\u0004\b\u0018\u0010\u001AR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u001D\u0010\u001D\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001E8F¢\u0006\u0006\u001A\u0004\b\u001F\u0010\u0017R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/kakao/tv/player/network/request/base/Response;", "", "request", "Lcom/kakao/tv/player/network/request/http/HttpRequest;", "statusCode", "", "header", "", "", "cookie", "", "Ljava/net/HttpCookie;", "body", "", "(Lcom/kakao/tv/player/network/request/http/HttpRequest;ILjava/util/Map;Ljava/util/List;[B)V", "getBody", "()[B", "bodyString", "getBodyString", "()Ljava/lang/String;", "getCookie", "()Ljava/util/List;", "getHeader", "()Ljava/util/Map;", "isSuccess", "", "()Z", "getRequest", "()Lcom/kakao/tv/player/network/request/http/HttpRequest;", "requestHeader", "", "getRequestHeader", "getStatusCode", "()I", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class Response {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\bH\u0007J\u0010\u0010\t\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\bH\u0002J\u0010\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\nH\u0002J\u0016\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0007\u001A\u00020\bH\u0002J\u001C\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0007\u001A\u00020\bH\u0002¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/player/network/request/base/Response$Companion;", "", "()V", "createResponse", "Lcom/kakao/tv/player/network/request/base/Response;", "request", "Lcom/kakao/tv/player/network/request/http/HttpRequest;", "connection", "Ljava/net/HttpURLConnection;", "getInputStream", "Ljava/io/InputStream;", "urlConnection", "readBody", "", "inputStream", "readCookie", "", "Ljava/net/HttpCookie;", "readHeader", "", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Response createResponse(HttpRequest httpRequest0, HttpURLConnection httpURLConnection0) {
            int v;
            A.checkNotNullParameter(httpRequest0, "request");
            A.checkNotNullParameter(httpURLConnection0, "connection");
            boolean z = false;
            try {
                v = httpURLConnection0.getResponseCode();
            }
            catch(IOException iOException0) {
                String s = iOException0.getMessage();
                if(s == null || s.length() == 0 || !T.contains$default(s, "authentication challenge", false, 2, null)) {
                    throw iOException0;
                }
                v = 401;
            }
            Map map0 = this.readHeader(httpURLConnection0);
            String s1 = (String)map0.get("Content-Encoding");
            if(s1 == null) {
                s1 = (String)map0.get("content-encoding");
            }
            if(s1 != null) {
                z = T.contains$default(s1, "gzip", false, 2, null);
            }
            List list0 = this.readCookie(httpURLConnection0);
            return z ? new Response(httpRequest0, v, map0, list0, this.readBody(new BufferedInputStream(new GZIPInputStream(this.getInputStream(httpURLConnection0)))), null) : new Response(httpRequest0, v, map0, list0, this.readBody(new BufferedInputStream(this.getInputStream(httpURLConnection0))), null);
        }

        private final InputStream getInputStream(HttpURLConnection httpURLConnection0) {
            InputStream inputStream0;
            if(httpURLConnection0.getResponseCode() < 400) {
                inputStream0 = httpURLConnection0.getInputStream();
                if(inputStream0 == null) {
                    return new ByteArrayInputStream(new byte[0]);
                }
            }
            else {
                inputStream0 = httpURLConnection0.getErrorStream();
                if(inputStream0 == null) {
                    return new ByteArrayInputStream(new byte[0]);
                }
            }
            return inputStream0;
        }

        private final byte[] readBody(InputStream inputStream0) {
            byte[] arr_b1;
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            try {
                byte[] arr_b = new byte[0x400];
                int v;
                while((v = inputStream0.read(arr_b, 0, 0x400)) >= 0) {
                    byteArrayOutputStream0.write(arr_b, 0, v);
                }
                arr_b1 = byteArrayOutputStream0.toByteArray();
                A.checkNotNullExpressionValue(arr_b1, "outputStream.toByteArray()");
            }
            catch(Throwable throwable0) {
                try {
                    byteArrayOutputStream0.close();
                    inputStream0.close();
                }
                catch(IOException unused_ex) {
                }
                throw throwable0;
            }
            try {
                byteArrayOutputStream0.close();
                inputStream0.close();
            }
            catch(IOException unused_ex) {
            }
            return arr_b1;
        }

        private final List readCookie(HttpURLConnection httpURLConnection0) {
            Map map0 = httpURLConnection0.getHeaderFields();
            if(map0 != null) {
                List list0 = (List)map0.get("Set-Cookie");
                if(list0 != null) {
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                    for(Object object0: list0) {
                        arrayList0.add(HttpCookie.parse(((String)object0)));
                    }
                    List list1 = i0.flatten(arrayList0);
                    if(list1 != null) {
                        ArrayList arrayList1 = new ArrayList();
                        for(Object object1: list1) {
                            A.checkNotNullExpressionValue(((HttpCookie)object1), "it");
                            String s = ((HttpCookie)object1).getValue();
                            if(s != null && s.length() != 0) {
                                arrayList1.add(object1);
                            }
                        }
                        List list2 = s0.toList(arrayList1);
                        return list2 == null ? h0.emptyList() : list2;
                    }
                }
            }
            return h0.emptyList();
        }

        private final Map readHeader(HttpURLConnection httpURLConnection0) {
            Map map0 = httpURLConnection0.getHeaderFields();
            if(map0 != null && !map0.isEmpty()) {
                Map map1 = new HashMap();
                for(Object object0: map0.entrySet()) {
                    String s = (String)((Map.Entry)object0).getKey();
                    List list0 = (List)((Map.Entry)object0).getValue();
                    if(s != null && s.length() != 0 && !A.areEqual(s, "null")) {
                        StringBuilder stringBuilder0 = new StringBuilder();
                        if(list0 != null) {
                            int v = 0;
                            for(Object object1: list0) {
                                if(v < 0) {
                                    h0.throwIndexOverflow();
                                }
                                if(v != 0) {
                                    stringBuilder0.append(" : ");
                                }
                                stringBuilder0.append(((String)object1));
                                ++v;
                            }
                        }
                        String s1 = stringBuilder0.toString();
                        A.checkNotNullExpressionValue(s1, "sb.toString()");
                        map1.put(s, s1);
                    }
                }
                return map1;
            }
            return new HashMap();
        }
    }

    public static final Companion Companion;
    private final byte[] body;
    private final List cookie;
    private final Map header;
    private final HttpRequest request;
    private final int statusCode;

    static {
        Response.Companion = new Companion(null);
    }

    private Response(HttpRequest httpRequest0, int v, Map map0, List list0, byte[] arr_b) {
        super();
        this.request = httpRequest0;
        this.statusCode = v;
        this.header = map0;
        this.cookie = list0;
        this.body = arr_b;
    }

    public Response(HttpRequest httpRequest0, int v, Map map0, List list0, byte[] arr_b, s s0) {
        this(httpRequest0, v, map0, list0, arr_b);
    }

    public static final Response createResponse(HttpRequest httpRequest0, HttpURLConnection httpURLConnection0) {
        return Response.Companion.createResponse(httpRequest0, httpURLConnection0);
    }

    public final byte[] getBody() {
        return this.body;
    }

    public final String getBodyString() {
        return new String(this.body, e.UTF_8);
    }

    public final List getCookie() {
        return this.cookie;
    }

    public final Map getHeader() {
        return this.header;
    }

    public final HttpRequest getRequest() {
        return this.request;
    }

    public final Map getRequestHeader() {
        return this.request.getHeaders();
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final boolean isSuccess() {
        return 200 <= this.statusCode && 299 >= this.statusCode;
    }
}

