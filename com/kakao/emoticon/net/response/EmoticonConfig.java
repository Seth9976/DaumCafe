package com.kakao.emoticon.net.response;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import r6.c;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0002\b\t\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001A\u00020\u00022\u0006\u0010\t\u001A\u00020\u0002\u00A2\u0006\u0004\b\n\u0010\u000BJ\u0015\u0010\f\u001A\u00020\u00022\u0006\u0010\t\u001A\u00020\u0002\u00A2\u0006\u0004\b\f\u0010\u000BJ\u0015\u0010\r\u001A\u00020\u00022\u0006\u0010\t\u001A\u00020\u0002\u00A2\u0006\u0004\b\r\u0010\u000BJ\u001D\u0010\u0010\u001A\u00020\u00022\u0006\u0010\t\u001A\u00020\u00022\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001A\u00020\u00022\u0006\u0010\u0013\u001A\u00020\u00122\u0006\u0010\t\u001A\u00020\u00022\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u001D\u0010\u0016\u001A\u00020\u00022\u0006\u0010\t\u001A\u00020\u00022\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001A\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ.\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u0005H\u00C6\u0001\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0010\u0010\u001E\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u0018J\u0010\u0010\u001F\u001A\u00020\u000EH\u00D6\u0001\u00A2\u0006\u0004\b\u001F\u0010 J\u001A\u0010#\u001A\u00020\"2\b\u0010!\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\b#\u0010$R\u001A\u0010\u0003\u001A\u00020\u00028\u0006X\u0087\u0004\u00A2\u0006\f\n\u0004\b\u0003\u0010%\u001A\u0004\b&\u0010\u0018R\u001A\u0010\u0004\u001A\u00020\u00028\u0006X\u0087\u0004\u00A2\u0006\f\n\u0004\b\u0004\u0010%\u001A\u0004\b\'\u0010\u0018R\u001A\u0010\u0006\u001A\u00020\u00058\u0006X\u0087\u0004\u00A2\u0006\f\n\u0004\b\u0006\u0010(\u001A\u0004\b)\u0010\u001B\u00A8\u0006+"}, d2 = {"Lcom/kakao/emoticon/net/response/EmoticonConfig;", "", "", "host", "base", "Lcom/kakao/emoticon/net/response/EmoticonResourceAuth;", "resourceAuth", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakao/emoticon/net/response/EmoticonResourceAuth;)V", "itemId", "getTitleUrl", "(Ljava/lang/String;)Ljava/lang/String;", "getOnUrl", "getOffUrl", "", "resourceId", "getThumbUrl", "(Ljava/lang/String;I)Ljava/lang/String;", "Lcom/kakao/emoticon/net/response/ItemSubType;", "itemSubType", "getEmotUrl", "(Lcom/kakao/emoticon/net/response/ItemSubType;Ljava/lang/String;I)Ljava/lang/String;", "getSoundUrl", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/kakao/emoticon/net/response/EmoticonResourceAuth;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakao/emoticon/net/response/EmoticonResourceAuth;)Lcom/kakao/emoticon/net/response/EmoticonConfig;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHost", "getBase", "Lcom/kakao/emoticon/net/response/EmoticonResourceAuth;", "getResourceAuth", "Companion", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
public final class EmoticonConfig {
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/emoticon/net/response/EmoticonConfig$Companion;", "", "", "SCHEME", "Ljava/lang/String;", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        public Companion(s s0) {
            super();
        }
    }

    public static final Companion Companion = null;
    private static final String SCHEME = "https";
    @c("base")
    private final String base;
    @c("host")
    private final String host;
    @c("auth")
    private final EmoticonResourceAuth resourceAuth;

    static {
        EmoticonConfig.Companion = new Companion(null);
    }

    public EmoticonConfig(String s, String s1, EmoticonResourceAuth emoticonResourceAuth0) {
        A.checkNotNullParameter(s, "host");
        A.checkNotNullParameter(s1, "base");
        A.checkNotNullParameter(emoticonResourceAuth0, "resourceAuth");
        super();
        this.host = s;
        this.base = s1;
        this.resourceAuth = emoticonResourceAuth0;
    }

    public final String component1() {
        return this.host;
    }

    public final String component2() {
        return this.base;
    }

    public final EmoticonResourceAuth component3() {
        return this.resourceAuth;
    }

    public final EmoticonConfig copy(String s, String s1, EmoticonResourceAuth emoticonResourceAuth0) {
        A.checkNotNullParameter(s, "host");
        A.checkNotNullParameter(s1, "base");
        A.checkNotNullParameter(emoticonResourceAuth0, "resourceAuth");
        return new EmoticonConfig(s, s1, emoticonResourceAuth0);
    }

    public static EmoticonConfig copy$default(EmoticonConfig emoticonConfig0, String s, String s1, EmoticonResourceAuth emoticonResourceAuth0, int v, Object object0) {
        if((v & 1) != 0) {
            s = emoticonConfig0.host;
        }
        if((v & 2) != 0) {
            s1 = emoticonConfig0.base;
        }
        if((v & 4) != 0) {
            emoticonResourceAuth0 = emoticonConfig0.resourceAuth;
        }
        return emoticonConfig0.copy(s, s1, emoticonResourceAuth0);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof EmoticonConfig && A.areEqual(this.host, ((EmoticonConfig)object0).host) && A.areEqual(this.base, ((EmoticonConfig)object0).base) && A.areEqual(this.resourceAuth, ((EmoticonConfig)object0).resourceAuth);
    }

    public final String getBase() {
        return this.base;
    }

    public final String getEmotUrl(ItemSubType itemSubType0, String s, int v) {
        A.checkNotNullParameter(itemSubType0, "itemSubType");
        A.checkNotNullParameter(s, "itemId");
        String s1 = this.host;
        String s2 = this.base;
        int v1 = EmoticonConfig.WhenMappings.$EnumSwitchMapping$0[itemSubType0.ordinal()];
        if(v1 != 1 && v1 != 2) {
            if(v1 != 3) {
                switch(v1) {
                    case 4: {
                        break;
                    }
                    case 5: {
                        return j0.n(5, "%s://%s%s/%s/%s", "java.lang.String.format(format, *args)", new Object[]{"https", s1, s2, s, N.replace$default("emot_###", "###", j0.n(2, "%03d%s", "java.lang.String.format(format, *args)", new Object[]{v, ".png"}), false, 4, null)});
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            return j0.n(5, "%s://%s%s/%s/%s", "java.lang.String.format(format, *args)", new Object[]{"https", s1, s2, s, N.replace$default("emot_###", "###", j0.n(2, "%03d%s", "java.lang.String.format(format, *args)", new Object[]{v, ".webp"}), false, 4, null)});
        }
        return j0.n(5, "%s://%s%s/%s/%s", "java.lang.String.format(format, *args)", new Object[]{"https", s1, s2, s, N.replace$default("emot_###", "###", j0.n(2, "%03d%s", "java.lang.String.format(format, *args)", new Object[]{v, ".gif"}), false, 4, null)});
    }

    public final String getHost() {
        return this.host;
    }

    public final String getOffUrl(String s) {
        A.checkNotNullParameter(s, "itemId");
        return j0.n(4, "%s://%s%s/%s/icon_off.png", "java.lang.String.format(format, *args)", new Object[]{"https", this.host, this.base, s});
    }

    public final String getOnUrl(String s) {
        A.checkNotNullParameter(s, "itemId");
        return j0.n(4, "%s://%s%s/%s/icon_on.png", "java.lang.String.format(format, *args)", new Object[]{"https", this.host, this.base, s});
    }

    public final EmoticonResourceAuth getResourceAuth() {
        return this.resourceAuth;
    }

    public final String getSoundUrl(String s, int v) {
        A.checkNotNullParameter(s, "itemId");
        String s1 = N.replace$default("sound_###.mp3", "###", j0.n(1, "%03d", "java.lang.String.format(format, *args)", new Object[]{v}), false, 4, null);
        return j0.n(5, "%s://%s%s/%s/%s", "java.lang.String.format(format, *args)", new Object[]{"https", this.host, this.base, s, s1});
    }

    public final String getThumbUrl(String s, int v) {
        A.checkNotNullParameter(s, "itemId");
        String s1 = N.replace$default("thum_###.png", "###", j0.n(1, "%03d", "java.lang.String.format(format, *args)", new Object[]{v}), false, 4, null);
        return j0.n(5, "%s://%s%s/%s/%s", "java.lang.String.format(format, *args)", new Object[]{"https", this.host, this.base, s, s1});
    }

    public final String getTitleUrl(String s) {
        A.checkNotNullParameter(s, "itemId");
        return j0.n(4, "%s://%s%s/%s/title.png", "java.lang.String.format(format, *args)", new Object[]{"https", this.host, this.base, s});
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.host == null ? 0 : this.host.hashCode();
        int v2 = this.base == null ? 0 : this.base.hashCode();
        EmoticonResourceAuth emoticonResourceAuth0 = this.resourceAuth;
        if(emoticonResourceAuth0 != null) {
            v = emoticonResourceAuth0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "EmoticonConfig(host=" + this.host + ", base=" + this.base + ", resourceAuth=" + this.resourceAuth + ")";
    }
}

