package qa;

import java.util.Locale;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.ThumbnailType;
import net.daum.android.cafe.model.myfeed.Image;
import net.daum.android.cafe.model.myfeed.Movie;

public final class p {
    public p(s s0) {
        super();
    }

    public final ThumbnailType from(Image image0, Movie movie0) {
        if(image0 != null) {
            String s = image0.getFormat();
            if(s != null) {
                Locale locale0 = Locale.getDefault();
                A.checkNotNullExpressionValue(locale0, "getDefault(...)");
                String s1 = s.toLowerCase(locale0);
                A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
                return T.contains$default(s1, "gif", false, 2, null) ? ThumbnailType.GIF : ThumbnailType.IMAGE;
            }
            return ThumbnailType.IMAGE;
        }
        return movie0 == null ? ThumbnailType.NONE : ThumbnailType.VIDEO;
    }
}

