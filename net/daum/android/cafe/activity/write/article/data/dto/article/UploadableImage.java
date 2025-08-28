package net.daum.android.cafe.activity.write.article.data.dto.article;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.kakao.keditor.plugin.pluginspec.image.ImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.Regex;
import kotlin.text.T;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.util.Z;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÆ\u0003J1\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\u0006HÖ\u0001J\t\u0010 \u001A\u00020\u0003HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u000B\"\u0004\b\f\u0010\rR\u001A\u0010\u0004\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000B\"\u0004\b\u000F\u0010\rR\u001A\u0010\u0005\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001A\u0010\u0007\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\u000B\"\u0004\b\u0015\u0010\r¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableImage;", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/CafeAttachUploadable;", "fileName", "", "imgUrl", "imgSize", "", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getFileName", "()Ljava/lang/String;", "setFileName", "(Ljava/lang/String;)V", "getImgUrl", "setImgUrl", "getImgSize", "()I", "setImgSize", "(I)V", "getMimeType", "setMimeType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UploadableImage implements CafeAttachUploadable {
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007J\u0016\u0010\b\u001A\u00020\u00052\u0006\u0010\t\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\fJ\u000E\u0010\b\u001A\u00020\u00052\u0006\u0010\r\u001A\u00020\u000EJ\u000E\u0010\b\u001A\u00020\u00052\u0006\u0010\u000F\u001A\u00020\u0010¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableImage$Companion;", "", "<init>", "()V", "convert", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableImage;", "item", "Lcom/kakao/keditor/plugin/pluginspec/image/ImageItem;", "convertFrom", "url", "", "addfile", "Lnet/daum/android/cafe/model/Addfiles$Addfile;", "draftImage", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/ImageFileFromDraft;", "attachableImage", "Lnet/daum/android/cafe/model/write/AttachableImage;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final UploadableImage convert(ImageItem imageItem0) {
            String s1;
            A.checkNotNullParameter(imageItem0, "item");
            String s = "";
            if(new Regex("http(s)://").containsMatchIn(imageItem0.getSrc())) {
                s1 = "";
            }
            else {
                List list0 = T.split$default(imageItem0.getSrc(), new String[]{"/"}, false, 0, 6, null);
                int v = list0.size();
                s1 = v > 0 ? ((String)list0.get(v - 1)) : "";
            }
            String s2 = imageItem0.getSrc();
            String s3 = imageItem0.getMimeType();
            if(s3 != null) {
                s = s3;
            }
            return new UploadableImage(s1, s2, 0, s);
        }

        public final UploadableImage convertFrom(String s, Addfile addfiles$Addfile0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(addfiles$Addfile0, "addfile");
            String s1 = addfiles$Addfile0.getName();
            A.checkNotNullExpressionValue(s1, "getName(...)");
            String s2 = addfiles$Addfile0.getMimetype();
            A.checkNotNullExpressionValue(s2, "getMimetype(...)");
            return new UploadableImage(s1, s, addfiles$Addfile0.getFilesize(), s2);
        }

        public final UploadableImage convertFrom(ImageFileFromDraft imageFileFromDraft0) {
            A.checkNotNullParameter(imageFileFromDraft0, "draftImage");
            return new UploadableImage(imageFileFromDraft0.getName(), imageFileFromDraft0.getImageUrl(), imageFileFromDraft0.getFileSize(), imageFileFromDraft0.getMimeType());
        }

        public final UploadableImage convertFrom(AttachableImage attachableImage0) {
            A.checkNotNullParameter(attachableImage0, "attachableImage");
            String s = attachableImage0.getOriginalUri();
            A.checkNotNullExpressionValue(s, "getOriginalUri(...)");
            String s1 = (String)s0.lastOrNull(T.split$default(s, new String[]{"/"}, false, 0, 6, null));
            if(s1 == null) {
                s1 = "";
            }
            String s2 = attachableImage0.getOriginalUri();
            A.checkNotNullExpressionValue(s2, "getOriginalUri(...)");
            String s3 = Z.getMimeTypeOfImage(attachableImage0.getOriginalUri());
            A.checkNotNullExpressionValue(s3, "getMimeTypeOfImage(...)");
            return new UploadableImage(s1, s2, ((int)attachableImage0.getImageSize()), s3);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private String fileName;
    private int imgSize;
    private String imgUrl;
    private String mimeType;

    static {
        UploadableImage.Companion = new Companion(null);
        UploadableImage.$stable = 8;
    }

    public UploadableImage(String s, String s1, int v, String s2) {
        A.checkNotNullParameter(s, "fileName");
        A.checkNotNullParameter(s1, "imgUrl");
        A.checkNotNullParameter(s2, "mimeType");
        super();
        this.fileName = s;
        this.imgUrl = s1;
        this.imgSize = v;
        this.mimeType = s2;
    }

    public final String component1() {
        return this.fileName;
    }

    public final String component2() {
        return this.imgUrl;
    }

    public final int component3() {
        return this.imgSize;
    }

    public final String component4() {
        return this.mimeType;
    }

    public final UploadableImage copy(String s, String s1, int v, String s2) {
        A.checkNotNullParameter(s, "fileName");
        A.checkNotNullParameter(s1, "imgUrl");
        A.checkNotNullParameter(s2, "mimeType");
        return new UploadableImage(s, s1, v, s2);
    }

    public static UploadableImage copy$default(UploadableImage uploadableImage0, String s, String s1, int v, String s2, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = uploadableImage0.fileName;
        }
        if((v1 & 2) != 0) {
            s1 = uploadableImage0.imgUrl;
        }
        if((v1 & 4) != 0) {
            v = uploadableImage0.imgSize;
        }
        if((v1 & 8) != 0) {
            s2 = uploadableImage0.mimeType;
        }
        return uploadableImage0.copy(s, s1, v, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UploadableImage)) {
            return false;
        }
        if(!A.areEqual(this.fileName, ((UploadableImage)object0).fileName)) {
            return false;
        }
        if(!A.areEqual(this.imgUrl, ((UploadableImage)object0).imgUrl)) {
            return false;
        }
        return this.imgSize == ((UploadableImage)object0).imgSize ? A.areEqual(this.mimeType, ((UploadableImage)object0).mimeType) : false;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final int getImgSize() {
        return this.imgSize;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    @Override
    public int hashCode() {
        return this.mimeType.hashCode() + j0.c(this.imgSize, j0.e(this.fileName.hashCode() * 0x1F, 0x1F, this.imgUrl), 0x1F);
    }

    public final void setFileName(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.fileName = s;
    }

    public final void setImgSize(int v) {
        this.imgSize = v;
    }

    public final void setImgUrl(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.imgUrl = s;
    }

    public final void setMimeType(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.mimeType = s;
    }

    @Override
    public String toString() {
        int v = this.imgSize;
        String s = this.mimeType;
        StringBuilder stringBuilder0 = a.w("UploadableImage(fileName=", this.fileName, ", imgUrl=", this.imgUrl, ", imgSize=");
        stringBuilder0.append(v);
        stringBuilder0.append(", mimeType=");
        stringBuilder0.append(s);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

