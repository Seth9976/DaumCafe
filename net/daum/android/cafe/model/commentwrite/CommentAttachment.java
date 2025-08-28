package net.daum.android.cafe.model.commentwrite;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001A\u00020\u000EJ\u0006\u0010\u000F\u001A\u00020\tR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u001A\u0010\b\u001A\u00020\tX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\n\"\u0004\b\u000B\u0010\f\u0082\u0001\u0003\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/model/commentwrite/CommentAttachment;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "isBlackImage", "", "()Z", "setBlackImage", "(Z)V", "toOcafeImage", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "isValidUrl", "Emoticon", "Image", "CafeImage", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment$CafeImage;", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment$Emoticon;", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment$Image;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class CommentAttachment {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/model/commentwrite/CommentAttachment$CafeImage;", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment;", "url", "", "<init>", "(Ljava/lang/String;)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CafeImage extends CommentAttachment {
        public static final int $stable = 8;

        public CafeImage(String s) {
            A.checkNotNullParameter(s, "url");
            super(s, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/model/commentwrite/CommentAttachment$Emoticon;", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment;", "url", "", "<init>", "(Ljava/lang/String;)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Emoticon extends CommentAttachment {
        public static final int $stable = 8;

        public Emoticon(String s) {
            A.checkNotNullParameter(s, "url");
            super(s, null);
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000B¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/model/commentwrite/CommentAttachment$Image;", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment;", "url", "", "name", "size", "", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getSize", "()J", "getMimeType", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Image extends CommentAttachment {
        public static final int $stable = 8;
        private final String mimeType;
        private final String name;
        private final long size;

        public Image(String s, String s1, long v, String s2) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(s1, "name");
            A.checkNotNullParameter(s2, "mimeType");
            super(s, null);
            this.name = s1;
            this.size = v;
            this.mimeType = s2;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final String getName() {
            return this.name;
        }

        public final long getSize() {
            return this.size;
        }
    }

    public static final int $stable = 8;
    private boolean isBlackImage;
    private final String url;

    private CommentAttachment(String s) {
        super();
        this.url = s;
    }

    public CommentAttachment(String s, s s1) {
        this(s);
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isBlackImage() {
        return this.isBlackImage;
    }

    public final boolean isValidUrl() {
        return !T.isBlank(this.url);
    }

    public final void setBlackImage(boolean z) {
        this.isBlackImage = z;
    }

    public final OcafeImage toOcafeImage() {
        return new OcafeImage(this.url);
    }
}

