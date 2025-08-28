package net.daum.android.cafe.v5.presentation.model;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.ContentSummaryModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B+\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0010\u001A\u00020\u0011R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000BR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000B¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/ContentSummary;", "", "content", "", "imageCount", "", "representationImage", "video", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getImageCount", "()I", "getRepresentationImage", "getVideo", "context", "Landroid/content/Context;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ContentSummary {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/ContentSummary$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "Lnet/daum/android/cafe/v5/presentation/model/ContentSummary;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((ContentSummaryModel)a0));
        }

        public ContentSummary from(ContentSummaryModel contentSummaryModel0) {
            A.checkNotNullParameter(contentSummaryModel0, "model");
            return new ContentSummary(contentSummaryModel0.getContent(), contentSummaryModel0.getImageCount(), contentSummaryModel0.getRepresentationImage(), contentSummaryModel0.getVideo());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String content;
    private final int imageCount;
    private final String representationImage;
    private final String video;

    static {
        ContentSummary.Companion = new Companion(null);
    }

    public ContentSummary(String s, int v, String s1, String s2) {
        A.checkNotNullParameter(s, "content");
        super();
        this.content = s;
        this.imageCount = v;
        this.representationImage = s1;
        this.video = s2;
    }

    public final String content(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = this.representationImage != null && this.representationImage.length() != 0 || !T.isBlank(this.content) ? this.content : context0.getString(Z0.subscribe_content_default);
        A.checkNotNull(s);
        return T.trim(s).toString();
    }

    public final String getContent() {
        return this.content;
    }

    public final int getImageCount() {
        return this.imageCount;
    }

    public final String getRepresentationImage() {
        return this.representationImage;
    }

    public final String getVideo() {
        return this.video;
    }
}

