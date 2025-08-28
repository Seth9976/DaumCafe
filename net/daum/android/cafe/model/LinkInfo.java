package net.daum.android.cafe.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.domain.model.AttachLinkInfoModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001B2\u00020\u0001:\u0001\u001BBM\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0003\u0012\b\b\u0002\u0010\b\u001A\u00020\u0003\u0012\b\b\u0002\u0010\t\u001A\u00020\u0003¢\u0006\u0004\b\n\u0010\u000BR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\rR\u001A\u0010\u0006\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\rR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\rR\u0011\u0010\t\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001A\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0018R\u0011\u0010\u0019\u001A\u00020\u00038F¢\u0006\u0006\u001A\u0004\b\u001A\u0010\r¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/model/LinkInfo;", "Ljava/io/Serializable;", "url", "", "title", "description", "imageUrl", "videoUrl", "siteName", "host", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getDescription", "getImageUrl", "setImageUrl", "(Ljava/lang/String;)V", "getVideoUrl", "getSiteName", "getHost", "isVideoLink", "", "()Z", "thumbUrl", "getThumbUrl", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LinkInfo implements Serializable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/model/LinkInfo$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/AttachLinkInfoModel;", "Lnet/daum/android/cafe/model/LinkInfo;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((AttachLinkInfoModel)a0));
        }

        public LinkInfo from(AttachLinkInfoModel attachLinkInfoModel0) {
            A.checkNotNullParameter(attachLinkInfoModel0, "model");
            String s = attachLinkInfoModel0.getUrl();
            String s1 = attachLinkInfoModel0.getTitle();
            String s2 = attachLinkInfoModel0.getDescription();
            String s3 = attachLinkInfoModel0.getImageUrl();
            String s4 = s3 == null ? "" : s3;
            String s5 = attachLinkInfoModel0.getVideoUrl();
            return s5 == null ? new LinkInfo(s, s1, s2, s4, "", attachLinkInfoModel0.getSiteName(), attachLinkInfoModel0.getHost()) : new LinkInfo(s, s1, s2, s4, s5, attachLinkInfoModel0.getSiteName(), attachLinkInfoModel0.getHost());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String description;
    private final String host;
    private String imageUrl;
    private final String siteName;
    private final String title;
    private final String url;
    private final String videoUrl;

    static {
        LinkInfo.Companion = new Companion(null);
        LinkInfo.$stable = 8;
    }

    public LinkInfo() {
        this(null, null, null, null, null, null, null, 0x7F, null);
    }

    public LinkInfo(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "description");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(s4, "videoUrl");
        A.checkNotNullParameter(s5, "siteName");
        A.checkNotNullParameter(s6, "host");
        super();
        this.url = s;
        this.title = s1;
        this.description = s2;
        this.imageUrl = s3;
        this.videoUrl = s4;
        this.siteName = s5;
        this.host = s6;
    }

    public LinkInfo(String s, String s1, String s2, String s3, String s4, String s5, String s6, int v, s s7) {
        this(((v & 1) == 0 ? s : ""), ((v & 2) == 0 ? s1 : ""), ((v & 4) == 0 ? s2 : ""), ((v & 8) == 0 ? s3 : ""), ((v & 16) == 0 ? s4 : ""), ((v & 0x20) == 0 ? s5 : ""), ((v & 0x40) == 0 ? s6 : ""));
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSiteName() {
        return this.siteName;
    }

    public final String getThumbUrl() {
        int v = this.isVideoLink() ? 300 : 80;
        g g0 = new g(v, v);
        return c.makeThumbImage$default(this.imageUrl, g0, null, null, 12, null);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    private final boolean isVideoLink() {
        return z.isNotEmpty(this.videoUrl);
    }

    public final void setImageUrl(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.imageUrl = s;
    }
}

