package com.kakao.emoticon.net.response;

import B.e;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import r6.c;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0006HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ8\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00022\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0011\u001A\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R0\u0010\u0018\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00178F@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001ER\u0014\u0010\u0004\u001A\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001ER\u0014\u0010\u0005\u001A\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001ER\u001A\u0010\u0007\u001A\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001F\u001A\u0004\b \u0010\u000B¨\u0006!"}, d2 = {"Lcom/kakao/emoticon/net/response/EmoticonResourceAuth;", "", "", "_credential", "_signature", "_path", "", "expires", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "component4", "()J", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/kakao/emoticon/net/response/EmoticonResourceAuth;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toQueryMap", "Ljava/util/Map;", "getToQueryMap", "()Ljava/util/Map;", "setToQueryMap", "(Ljava/util/Map;)V", "Ljava/lang/String;", "J", "getExpires", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
public final class EmoticonResourceAuth {
    @c("credential")
    private final String _credential;
    @c("path")
    private final String _path;
    @c("signature")
    private final String _signature;
    @c("expires")
    private final long expires;
    private Map toQueryMap;

    public EmoticonResourceAuth(String s, String s1, String s2, long v) {
        A.checkNotNullParameter(s, "_credential");
        A.checkNotNullParameter(s1, "_signature");
        A.checkNotNullParameter(s2, "_path");
        super();
        this._credential = s;
        this._signature = s1;
        this._path = s2;
        this.expires = v;
    }

    public final long component4() {
        return this.expires;
    }

    public final EmoticonResourceAuth copy(String s, String s1, String s2, long v) {
        A.checkNotNullParameter(s, "_credential");
        A.checkNotNullParameter(s1, "_signature");
        A.checkNotNullParameter(s2, "_path");
        return new EmoticonResourceAuth(s, s1, s2, v);
    }

    public static EmoticonResourceAuth copy$default(EmoticonResourceAuth emoticonResourceAuth0, String s, String s1, String s2, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = emoticonResourceAuth0._credential;
        }
        if((v1 & 2) != 0) {
            s1 = emoticonResourceAuth0._signature;
        }
        if((v1 & 4) != 0) {
            s2 = emoticonResourceAuth0._path;
        }
        if((v1 & 8) != 0) {
            v = emoticonResourceAuth0.expires;
        }
        return emoticonResourceAuth0.copy(s, s1, s2, v);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof EmoticonResourceAuth && A.areEqual(this._credential, ((EmoticonResourceAuth)object0)._credential) && A.areEqual(this._signature, ((EmoticonResourceAuth)object0)._signature) && A.areEqual(this._path, ((EmoticonResourceAuth)object0)._path) && this.expires == ((EmoticonResourceAuth)object0).expires;
    }

    public final long getExpires() {
        return this.expires;
    }

    public final Map getToQueryMap() {
        if(this.toQueryMap == null) {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("credential", this._credential);
            hashMap0.put("signature", this._signature);
            hashMap0.put("path", this._path);
            hashMap0.put("expires", String.valueOf(this.expires));
            this.toQueryMap = hashMap0;
        }
        return this.toQueryMap;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this._credential == null ? 0 : this._credential.hashCode();
        int v2 = this._signature == null ? 0 : this._signature.hashCode();
        String s = this._path;
        if(s != null) {
            v = s.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v) * 0x1F + ((int)(this.expires ^ this.expires >>> 0x20));
    }

    public final void setToQueryMap(Map map0) {
        this.toQueryMap = map0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("EmoticonResourceAuth(_credential=");
        stringBuilder0.append(this._credential);
        stringBuilder0.append(", _signature=");
        stringBuilder0.append(this._signature);
        stringBuilder0.append(", _path=");
        stringBuilder0.append(this._path);
        stringBuilder0.append(", expires=");
        return e.n(this.expires, ")", stringBuilder0);
    }
}

