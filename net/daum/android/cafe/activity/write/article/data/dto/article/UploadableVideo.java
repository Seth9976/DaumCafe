package net.daum.android.cafe.activity.write.article.data.dto.article;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.kakao.keditor.plugin.itemspec.video.VideoItem;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.Addfiles.Moviedata;
import net.daum.android.cafe.model.write.AttachableVideo;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B+\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0007HÆ\u0003J1\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\u0007HÖ\u0001J\t\u0010 \u001A\u00020\u0003HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u000B\"\u0004\b\f\u0010\rR\u001A\u0010\u0004\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000B\"\u0004\b\u000F\u0010\rR\u001A\u0010\u0005\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u000B\"\u0004\b\u0011\u0010\rR\u001A\u0010\u0006\u001A\u00020\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableVideo;", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/CafeAttachUploadable;", "movieKey", "", "movieImgUrl", "source", "playtime", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getMovieKey", "()Ljava/lang/String;", "setMovieKey", "(Ljava/lang/String;)V", "getMovieImgUrl", "setMovieImgUrl", "getSource", "setSource", "getPlaytime", "()I", "setPlaytime", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UploadableVideo implements CafeAttachUploadable {
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007J\u000E\u0010\b\u001A\u00020\u00052\u0006\u0010\t\u001A\u00020\nJ\u000E\u0010\b\u001A\u00020\u00052\u0006\u0010\u000B\u001A\u00020\fJ\u000E\u0010\b\u001A\u00020\u00052\u0006\u0010\r\u001A\u00020\u000E¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableVideo$Companion;", "", "<init>", "()V", "convert", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableVideo;", "item", "Lcom/kakao/keditor/plugin/itemspec/video/VideoItem;", "convertFrom", "addfile", "Lnet/daum/android/cafe/model/Addfiles$Moviedata;", "draftVideo", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/MovieFileFromDraft;", "attachableVideo", "Lnet/daum/android/cafe/model/write/AttachableVideo;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final UploadableVideo convert(VideoItem videoItem0) {
            A.checkNotNullParameter(videoItem0, "item");
            return new UploadableVideo("", videoItem0.getThumbnail(), videoItem0.getUrl(), 0, 8, null);
        }

        public final UploadableVideo convertFrom(MovieFileFromDraft movieFileFromDraft0) {
            A.checkNotNullParameter(movieFileFromDraft0, "draftVideo");
            return new UploadableVideo(movieFileFromDraft0.getMovieKey(), movieFileFromDraft0.getThumbnailUrl(), e.o("https://kakaotv.daum.net/embed/player/cliplink/", movieFileFromDraft0.getMovieKey(), "@my?service=daum_cafe"), movieFileFromDraft0.getPlaytime());
        }

        public final UploadableVideo convertFrom(Moviedata addfiles$Moviedata0) {
            A.checkNotNullParameter(addfiles$Moviedata0, "addfile");
            String s = addfiles$Moviedata0.getMoviekey();
            A.checkNotNullExpressionValue(s, "getMoviekey(...)");
            String s1 = addfiles$Moviedata0.getImgurl();
            A.checkNotNullExpressionValue(s1, "getImgurl(...)");
            String s2 = addfiles$Moviedata0.getPlaytime();
            A.checkNotNullExpressionValue(s2, "getPlaytime(...)");
            return new UploadableVideo(s, s1, "https://kakaotv.daum.net/embed/player/cliplink/" + addfiles$Moviedata0.getMoviekey() + "@my?service=daum_cafe", Integer.parseInt(s2));
        }

        public final UploadableVideo convertFrom(AttachableVideo attachableVideo0) {
            A.checkNotNullParameter(attachableVideo0, "attachableVideo");
            String s = attachableVideo0.getVid();
            if(s == null) {
                s = "";
            }
            String s1 = attachableVideo0.getOriginalUri();
            A.checkNotNullExpressionValue(s1, "getOriginalUri(...)");
            return new UploadableVideo(s, "file://" + attachableVideo0.getOriginalUri(), s1, 0, 8, null);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private String movieImgUrl;
    private String movieKey;
    private int playtime;
    private String source;

    static {
        UploadableVideo.Companion = new Companion(null);
        UploadableVideo.$stable = 8;
    }

    public UploadableVideo(String s, String s1, String s2, int v) {
        A.checkNotNullParameter(s, "movieKey");
        A.checkNotNullParameter(s1, "movieImgUrl");
        A.checkNotNullParameter(s2, "source");
        super();
        this.movieKey = s;
        this.movieImgUrl = s1;
        this.source = s2;
        this.playtime = v;
    }

    public UploadableVideo(String s, String s1, String s2, int v, int v1, s s3) {
        if((v1 & 4) != 0) {
            s2 = "";
        }
        if((v1 & 8) != 0) {
            v = 0;
        }
        this(s, s1, s2, v);
    }

    public final String component1() {
        return this.movieKey;
    }

    public final String component2() {
        return this.movieImgUrl;
    }

    public final String component3() {
        return this.source;
    }

    public final int component4() {
        return this.playtime;
    }

    public final UploadableVideo copy(String s, String s1, String s2, int v) {
        A.checkNotNullParameter(s, "movieKey");
        A.checkNotNullParameter(s1, "movieImgUrl");
        A.checkNotNullParameter(s2, "source");
        return new UploadableVideo(s, s1, s2, v);
    }

    public static UploadableVideo copy$default(UploadableVideo uploadableVideo0, String s, String s1, String s2, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = uploadableVideo0.movieKey;
        }
        if((v1 & 2) != 0) {
            s1 = uploadableVideo0.movieImgUrl;
        }
        if((v1 & 4) != 0) {
            s2 = uploadableVideo0.source;
        }
        if((v1 & 8) != 0) {
            v = uploadableVideo0.playtime;
        }
        return uploadableVideo0.copy(s, s1, s2, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UploadableVideo)) {
            return false;
        }
        if(!A.areEqual(this.movieKey, ((UploadableVideo)object0).movieKey)) {
            return false;
        }
        if(!A.areEqual(this.movieImgUrl, ((UploadableVideo)object0).movieImgUrl)) {
            return false;
        }
        return A.areEqual(this.source, ((UploadableVideo)object0).source) ? this.playtime == ((UploadableVideo)object0).playtime : false;
    }

    public final String getMovieImgUrl() {
        return this.movieImgUrl;
    }

    public final String getMovieKey() {
        return this.movieKey;
    }

    public final int getPlaytime() {
        return this.playtime;
    }

    public final String getSource() {
        return this.source;
    }

    @Override
    public int hashCode() {
        return this.playtime + j0.e(j0.e(this.movieKey.hashCode() * 0x1F, 0x1F, this.movieImgUrl), 0x1F, this.source);
    }

    public final void setMovieImgUrl(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.movieImgUrl = s;
    }

    public final void setMovieKey(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.movieKey = s;
    }

    public final void setPlaytime(int v) {
        this.playtime = v;
    }

    public final void setSource(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.source = s;
    }

    @Override
    public String toString() {
        String s = this.source;
        int v = this.playtime;
        StringBuilder stringBuilder0 = a.w("UploadableVideo(movieKey=", this.movieKey, ", movieImgUrl=", this.movieImgUrl, ", source=");
        stringBuilder0.append(s);
        stringBuilder0.append(", playtime=");
        stringBuilder0.append(v);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

