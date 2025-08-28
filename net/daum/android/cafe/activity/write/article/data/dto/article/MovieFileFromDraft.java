package net.daum.android.cafe.activity.write.article.data.dto.article;

import B.e;
import androidx.compose.animation.j0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J1\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001J\t\u0010\u001A\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000B¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/MovieFileFromDraft;", "Ljava/io/Serializable;", "seq", "", "movieKey", "", "thumbnailUrl", "playtime", "<init>", "(ILjava/lang/String;Ljava/lang/String;I)V", "getSeq", "()I", "getMovieKey", "()Ljava/lang/String;", "getThumbnailUrl", "getPlaytime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MovieFileFromDraft implements Serializable {
    public static final int $stable;
    private final String movieKey;
    private final int playtime;
    private final int seq;
    private final String thumbnailUrl;

    public MovieFileFromDraft(int v, String s, String s1, int v1) {
        A.checkNotNullParameter(s, "movieKey");
        A.checkNotNullParameter(s1, "thumbnailUrl");
        super();
        this.seq = v;
        this.movieKey = s;
        this.thumbnailUrl = s1;
        this.playtime = v1;
    }

    public MovieFileFromDraft(int v, String s, String s1, int v1, int v2, s s2) {
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        this(v, s, s1, v1);
    }

    public final int component1() {
        return this.seq;
    }

    public final String component2() {
        return this.movieKey;
    }

    public final String component3() {
        return this.thumbnailUrl;
    }

    public final int component4() {
        return this.playtime;
    }

    public final MovieFileFromDraft copy(int v, String s, String s1, int v1) {
        A.checkNotNullParameter(s, "movieKey");
        A.checkNotNullParameter(s1, "thumbnailUrl");
        return new MovieFileFromDraft(v, s, s1, v1);
    }

    public static MovieFileFromDraft copy$default(MovieFileFromDraft movieFileFromDraft0, int v, String s, String s1, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = movieFileFromDraft0.seq;
        }
        if((v2 & 2) != 0) {
            s = movieFileFromDraft0.movieKey;
        }
        if((v2 & 4) != 0) {
            s1 = movieFileFromDraft0.thumbnailUrl;
        }
        if((v2 & 8) != 0) {
            v1 = movieFileFromDraft0.playtime;
        }
        return movieFileFromDraft0.copy(v, s, s1, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof MovieFileFromDraft)) {
            return false;
        }
        if(this.seq != ((MovieFileFromDraft)object0).seq) {
            return false;
        }
        if(!A.areEqual(this.movieKey, ((MovieFileFromDraft)object0).movieKey)) {
            return false;
        }
        return A.areEqual(this.thumbnailUrl, ((MovieFileFromDraft)object0).thumbnailUrl) ? this.playtime == ((MovieFileFromDraft)object0).playtime : false;
    }

    public final String getMovieKey() {
        return this.movieKey;
    }

    public final int getPlaytime() {
        return this.playtime;
    }

    public final int getSeq() {
        return this.seq;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    @Override
    public int hashCode() {
        return this.playtime + j0.e(j0.e(this.seq * 0x1F, 0x1F, this.movieKey), 0x1F, this.thumbnailUrl);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("MovieFileFromDraft(seq=", this.seq, ", movieKey=", this.movieKey, ", thumbnailUrl=");
        stringBuilder0.append(this.thumbnailUrl);
        stringBuilder0.append(", playtime=");
        stringBuilder0.append(this.playtime);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

