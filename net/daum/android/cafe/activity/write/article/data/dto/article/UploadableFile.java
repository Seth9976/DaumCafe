package net.daum.android.cafe.activity.write.article.data.dto.article;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.kakao.keditor.plugin.itemspec.file.FileItem;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.write.AttachableFile;
import net.daum.android.cafe.util.Z;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001D2\u00020\u0001:\u0001\u001DB\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\'\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u0005HÖ\u0001J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\t\u0010\n\"\u0004\b\u000B\u0010\fR\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001A\u0010\u0006\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableFile;", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/CafeAttachUploadable;", "src", "", "size", "", "mimeType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSrc", "()Ljava/lang/String;", "setSrc", "(Ljava/lang/String;)V", "getSize", "()I", "setSize", "(I)V", "getMimeType", "setMimeType", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UploadableFile implements CafeAttachUploadable {
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007J\u0016\u0010\b\u001A\u00020\u00052\u0006\u0010\t\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\fJ\u000E\u0010\b\u001A\u00020\u00052\u0006\u0010\r\u001A\u00020\u000EJ\u000E\u0010\b\u001A\u00020\u00052\u0006\u0010\u000F\u001A\u00020\u0010¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableFile$Companion;", "", "<init>", "()V", "convert", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableFile;", "item", "Lcom/kakao/keditor/plugin/itemspec/file/FileItem;", "convertFrom", "url", "", "addfile", "Lnet/daum/android/cafe/model/Addfiles$Addfile;", "draftFile", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/AttachFileFromDraft;", "attachableFile", "Lnet/daum/android/cafe/model/write/AttachableFile;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final UploadableFile convert(FileItem fileItem0) {
            A.checkNotNullParameter(fileItem0, "item");
            return new UploadableFile(N.replace$default(fileItem0.getSrc(), "?download", "", false, 4, null), ((int)fileItem0.getSize()), (fileItem0.getMimeType() == null ? "" : fileItem0.getMimeType()));
        }

        public final UploadableFile convertFrom(String s, Addfile addfiles$Addfile0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(addfiles$Addfile0, "addfile");
            String s1 = addfiles$Addfile0.getMimetype();
            A.checkNotNullExpressionValue(s1, "getMimetype(...)");
            return new UploadableFile(s, addfiles$Addfile0.getFilesize(), s1);
        }

        public final UploadableFile convertFrom(AttachFileFromDraft attachFileFromDraft0) {
            A.checkNotNullParameter(attachFileFromDraft0, "draftFile");
            return new UploadableFile(attachFileFromDraft0.getDownloadUrl(), attachFileFromDraft0.getFileSize(), attachFileFromDraft0.getMimeType());
        }

        public final UploadableFile convertFrom(AttachableFile attachableFile0) {
            A.checkNotNullParameter(attachableFile0, "attachableFile");
            String s = attachableFile0.getOriginalUri();
            A.checkNotNullExpressionValue(s, "getOriginalUri(...)");
            String s1 = Z.getMimeTypeOfImage(attachableFile0.getOriginalUri());
            A.checkNotNullExpressionValue(s1, "getMimeTypeOfImage(...)");
            return new UploadableFile(s, ((int)attachableFile0.getFileSize()), s1);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private String mimeType;
    private int size;
    private String src;

    static {
        UploadableFile.Companion = new Companion(null);
        UploadableFile.$stable = 8;
    }

    public UploadableFile(String s, int v, String s1) {
        A.checkNotNullParameter(s, "src");
        A.checkNotNullParameter(s1, "mimeType");
        super();
        this.src = s;
        this.size = v;
        this.mimeType = s1;
    }

    public final String component1() {
        return this.src;
    }

    public final int component2() {
        return this.size;
    }

    public final String component3() {
        return this.mimeType;
    }

    public final UploadableFile copy(String s, int v, String s1) {
        A.checkNotNullParameter(s, "src");
        A.checkNotNullParameter(s1, "mimeType");
        return new UploadableFile(s, v, s1);
    }

    public static UploadableFile copy$default(UploadableFile uploadableFile0, String s, int v, String s1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = uploadableFile0.src;
        }
        if((v1 & 2) != 0) {
            v = uploadableFile0.size;
        }
        if((v1 & 4) != 0) {
            s1 = uploadableFile0.mimeType;
        }
        return uploadableFile0.copy(s, v, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UploadableFile)) {
            return false;
        }
        if(!A.areEqual(this.src, ((UploadableFile)object0).src)) {
            return false;
        }
        return this.size == ((UploadableFile)object0).size ? A.areEqual(this.mimeType, ((UploadableFile)object0).mimeType) : false;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final int getSize() {
        return this.size;
    }

    public final String getSrc() {
        return this.src;
    }

    @Override
    public int hashCode() {
        return this.mimeType.hashCode() + j0.c(this.size, this.src.hashCode() * 0x1F, 0x1F);
    }

    public final void setMimeType(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.mimeType = s;
    }

    public final void setSize(int v) {
        this.size = v;
    }

    public final void setSrc(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.src = s;
    }

    @Override
    public String toString() {
        String s = this.mimeType;
        return j0.r(a.v("UploadableFile(src=", this.size, this.src, ", size=", ", mimeType="), s, ")");
    }
}

