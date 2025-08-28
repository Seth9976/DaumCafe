package net.daum.android.cafe.model.myfeed;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u0011\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0007HÆ\u0003J3\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/model/myfeed/Movie;", "", "movieKey", "", "movieType", "thumbnail", "playtime", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getMovieKey", "()Ljava/lang/String;", "getMovieType", "getThumbnail", "getPlaytime", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Movie {
    public static final int $stable;
    private final String movieKey;
    private final String movieType;
    private final int playtime;
    private final String thumbnail;

    public Movie(String s, String s1, String s2, int v) {
        A.checkNotNullParameter(s, "movieKey");
        A.checkNotNullParameter(s2, "thumbnail");
        super();
        this.movieKey = s;
        this.movieType = s1;
        this.thumbnail = s2;
        this.playtime = v;
    }

    public final String component1() {
        return this.movieKey;
    }

    public final String component2() {
        return this.movieType;
    }

    public final String component3() {
        return this.thumbnail;
    }

    public final int component4() {
        return this.playtime;
    }

    public final Movie copy(String s, String s1, String s2, int v) {
        A.checkNotNullParameter(s, "movieKey");
        A.checkNotNullParameter(s2, "thumbnail");
        return new Movie(s, s1, s2, v);
    }

    public static Movie copy$default(Movie movie0, String s, String s1, String s2, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = movie0.movieKey;
        }
        if((v1 & 2) != 0) {
            s1 = movie0.movieType;
        }
        if((v1 & 4) != 0) {
            s2 = movie0.thumbnail;
        }
        if((v1 & 8) != 0) {
            v = movie0.playtime;
        }
        return movie0.copy(s, s1, s2, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Movie)) {
            return false;
        }
        if(!A.areEqual(this.movieKey, ((Movie)object0).movieKey)) {
            return false;
        }
        if(!A.areEqual(this.movieType, ((Movie)object0).movieType)) {
            return false;
        }
        return A.areEqual(this.thumbnail, ((Movie)object0).thumbnail) ? this.playtime == ((Movie)object0).playtime : false;
    }

    public final String getMovieKey() {
        return this.movieKey;
    }

    public final String getMovieType() {
        return this.movieType;
    }

    public final int getPlaytime() {
        return this.playtime;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    @Override
    public int hashCode() {
        int v = this.movieKey.hashCode();
        return this.movieType == null ? this.playtime + j0.e(v * 961, 0x1F, this.thumbnail) : this.playtime + j0.e((v * 0x1F + this.movieType.hashCode()) * 0x1F, 0x1F, this.thumbnail);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("Movie(movieKey=", this.movieKey, ", movieType=", this.movieType, ", thumbnail=");
        stringBuilder0.append(this.thumbnail);
        stringBuilder0.append(", playtime=");
        stringBuilder0.append(this.playtime);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

