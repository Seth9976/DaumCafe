package net.daum.android.cafe.v5.domain.model;

import B.e;
import Z7.B;
import androidx.compose.animation.j0;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0018\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0012\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u00A2\u0006\u0004\b\r\u0010\u000EJ\t\u0010\u001C\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0005H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0005H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0005H\u00C6\u0003J\t\u0010 \u001A\u00020\u0005H\u00C6\u0003J\t\u0010!\u001A\u00020\nH\u00C6\u0003J\u0015\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fH\u00C6\u0003J[\u0010#\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\n2\u0014\b\u0002\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fH\u00C6\u0001J\u0013\u0010$\u001A\u00020%2\b\u0010&\u001A\u0004\u0018\u00010\'H\u00D6\u0003J\t\u0010(\u001A\u00020\u0005H\u00D6\u0001J\t\u0010)\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u001D\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001A\u001A\u00020\u00038F\u00A2\u0006\u0006\u001A\u0004\b\u001B\u0010\u0010\u00A8\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/VideoInfoResultModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "vid", "", "durationSec", "", "width", "height", "rotate", "fileSize", "", "thumbnailUrlMap", "", "<init>", "(Ljava/lang/String;IIIIJLjava/util/Map;)V", "getVid", "()Ljava/lang/String;", "getDurationSec", "()I", "getWidth", "getHeight", "getRotate", "getFileSize", "()J", "getThumbnailUrlMap", "()Ljava/util/Map;", "representThumbnail", "getRepresentThumbnail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class VideoInfoResultModel implements a {
    public static final int $stable = 8;
    private final int durationSec;
    private final long fileSize;
    private final int height;
    private final int rotate;
    private final Map thumbnailUrlMap;
    private final String vid;
    private final int width;

    public VideoInfoResultModel(String s, int v, int v1, int v2, int v3, long v4, Map map0) {
        A.checkNotNullParameter(s, "vid");
        A.checkNotNullParameter(map0, "thumbnailUrlMap");
        super();
        this.vid = s;
        this.durationSec = v;
        this.width = v1;
        this.height = v2;
        this.rotate = v3;
        this.fileSize = v4;
        this.thumbnailUrlMap = map0;
    }

    public final String component1() {
        return this.vid;
    }

    public final int component2() {
        return this.durationSec;
    }

    public final int component3() {
        return this.width;
    }

    public final int component4() {
        return this.height;
    }

    public final int component5() {
        return this.rotate;
    }

    public final long component6() {
        return this.fileSize;
    }

    public final Map component7() {
        return this.thumbnailUrlMap;
    }

    public final VideoInfoResultModel copy(String s, int v, int v1, int v2, int v3, long v4, Map map0) {
        A.checkNotNullParameter(s, "vid");
        A.checkNotNullParameter(map0, "thumbnailUrlMap");
        return new VideoInfoResultModel(s, v, v1, v2, v3, v4, map0);
    }

    public static VideoInfoResultModel copy$default(VideoInfoResultModel videoInfoResultModel0, String s, int v, int v1, int v2, int v3, long v4, Map map0, int v5, Object object0) {
        String s1 = (v5 & 1) == 0 ? s : videoInfoResultModel0.vid;
        int v6 = (v5 & 2) == 0 ? v : videoInfoResultModel0.durationSec;
        int v7 = (v5 & 4) == 0 ? v1 : videoInfoResultModel0.width;
        int v8 = (v5 & 8) == 0 ? v2 : videoInfoResultModel0.height;
        int v9 = (v5 & 16) == 0 ? v3 : videoInfoResultModel0.rotate;
        long v10 = (v5 & 0x20) == 0 ? v4 : videoInfoResultModel0.fileSize;
        return (v5 & 0x40) == 0 ? videoInfoResultModel0.copy(s1, v6, v7, v8, v9, v10, map0) : videoInfoResultModel0.copy(s1, v6, v7, v8, v9, v10, videoInfoResultModel0.thumbnailUrlMap);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof VideoInfoResultModel)) {
            return false;
        }
        if(!A.areEqual(this.vid, ((VideoInfoResultModel)object0).vid)) {
            return false;
        }
        if(this.durationSec != ((VideoInfoResultModel)object0).durationSec) {
            return false;
        }
        if(this.width != ((VideoInfoResultModel)object0).width) {
            return false;
        }
        if(this.height != ((VideoInfoResultModel)object0).height) {
            return false;
        }
        if(this.rotate != ((VideoInfoResultModel)object0).rotate) {
            return false;
        }
        return this.fileSize == ((VideoInfoResultModel)object0).fileSize ? A.areEqual(this.thumbnailUrlMap, ((VideoInfoResultModel)object0).thumbnailUrlMap) : false;
    }

    public final int getDurationSec() {
        return this.durationSec;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getRepresentThumbnail() {
        Iterator iterator0 = this.thumbnailUrlMap.keySet().iterator();
        if(!iterator0.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can\'t be reduced.");
        }
        Object object0 = iterator0.next();
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            String s = (String)object1;
            object0 = (String)object0;
            if(((CharSequence)object0).length() == 0) {
                object0 = s;
            }
            else if(s.length() != 0) {
                object0 = (String)B.coerceAtMost(((Comparable)object0), s);
            }
        }
        String s1 = (String)this.thumbnailUrlMap.get(((String)object0));
        return s1 == null ? "" : s1;
    }

    public final int getRotate() {
        return this.rotate;
    }

    public final Map getThumbnailUrlMap() {
        return this.thumbnailUrlMap;
    }

    public final String getVid() {
        return this.vid;
    }

    public final int getWidth() {
        return this.width;
    }

    @Override
    public int hashCode() {
        return this.thumbnailUrlMap.hashCode() + androidx.compose.ui.contentcapture.a.c(j0.c(this.rotate, j0.c(this.height, j0.c(this.width, j0.c(this.durationSec, this.vid.hashCode() * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F), 0x1F, this.fileSize);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.v("VideoInfoResultModel(vid=", this.durationSec, this.vid, ", durationSec=", ", width=");
        e.D(stringBuilder0, this.width, ", height=", this.height, ", rotate=");
        stringBuilder0.append(this.rotate);
        stringBuilder0.append(", fileSize=");
        stringBuilder0.append(this.fileSize);
        stringBuilder0.append(", thumbnailUrlMap=");
        stringBuilder0.append(this.thumbnailUrlMap);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

