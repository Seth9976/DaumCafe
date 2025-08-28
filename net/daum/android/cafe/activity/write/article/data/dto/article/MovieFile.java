package net.daum.android.cafe.activity.write.article.data.dto.article;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/MovieFile;", "", "movieKey", "", "movieImgUrl", "playtime", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getMovieKey", "()Ljava/lang/String;", "getMovieImgUrl", "getPlaytime", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MovieFile {
    public static final int $stable;
    private final String movieImgUrl;
    private final String movieKey;
    private final int playtime;

    public MovieFile(String s, String s1, int v) {
        A.checkNotNullParameter(s, "movieKey");
        A.checkNotNullParameter(s1, "movieImgUrl");
        super();
        this.movieKey = s;
        this.movieImgUrl = s1;
        this.playtime = v;
    }

    public MovieFile(String s, String s1, int v, int v1, s s2) {
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(s, s1, v);
    }

    public final String component1() {
        return this.movieKey;
    }

    public final String component2() {
        return this.movieImgUrl;
    }

    public final int component3() {
        return this.playtime;
    }

    public final MovieFile copy(String s, String s1, int v) {
        A.checkNotNullParameter(s, "movieKey");
        A.checkNotNullParameter(s1, "movieImgUrl");
        return new MovieFile(s, s1, v);
    }

    public static MovieFile copy$default(MovieFile movieFile0, String s, String s1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = movieFile0.movieKey;
        }
        if((v1 & 2) != 0) {
            s1 = movieFile0.movieImgUrl;
        }
        if((v1 & 4) != 0) {
            v = movieFile0.playtime;
        }
        return movieFile0.copy(s, s1, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof MovieFile)) {
            return false;
        }
        if(!A.areEqual(this.movieKey, ((MovieFile)object0).movieKey)) {
            return false;
        }
        return A.areEqual(this.movieImgUrl, ((MovieFile)object0).movieImgUrl) ? this.playtime == ((MovieFile)object0).playtime : false;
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

    @Override
    public int hashCode() {
        return this.playtime + j0.e(this.movieKey.hashCode() * 0x1F, 0x1F, this.movieImgUrl);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("MovieFile(movieKey=", this.movieKey, ", movieImgUrl=", this.movieImgUrl, ", playtime=");
        return e.l(this.playtime, ")", stringBuilder0);
    }
}

