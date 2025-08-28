package net.daum.android.cafe.v5.domain.model.request;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.b;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000BJ\u000B\u0010\u0015\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\u0011\u0010\u0017\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000B\u0010\u0018\u001A\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0019\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u0010\b\u0002\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001J\t\u0010 \u001A\u00020\u0003HÖ\u0001R\u001C\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\rR\u0019\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/CommentCreateRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "parentCommentId", "", "content", "images", "", "Lnet/daum/android/cafe/v5/domain/model/request/CommentImageAttachmentModel;", "emoticon", "Lnet/daum/android/cafe/v5/domain/model/request/CommentEmoticonAttachmentModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/daum/android/cafe/v5/domain/model/request/CommentEmoticonAttachmentModel;)V", "getParentCommentId", "()Ljava/lang/String;", "setParentCommentId", "(Ljava/lang/String;)V", "getContent", "getImages", "()Ljava/util/List;", "getEmoticon", "()Lnet/daum/android/cafe/v5/domain/model/request/CommentEmoticonAttachmentModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentCreateRequestModel implements b {
    public static final int $stable = 8;
    private final String content;
    private final CommentEmoticonAttachmentModel emoticon;
    private final List images;
    private String parentCommentId;

    public CommentCreateRequestModel(String s, String s1, List list0, CommentEmoticonAttachmentModel commentEmoticonAttachmentModel0) {
        A.checkNotNullParameter(s1, "content");
        super();
        this.parentCommentId = s;
        this.content = s1;
        this.images = list0;
        this.emoticon = commentEmoticonAttachmentModel0;
    }

    public CommentCreateRequestModel(String s, String s1, List list0, CommentEmoticonAttachmentModel commentEmoticonAttachmentModel0, int v, s s2) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 4) != 0) {
            list0 = null;
        }
        if((v & 8) != 0) {
            commentEmoticonAttachmentModel0 = null;
        }
        this(s, s1, list0, commentEmoticonAttachmentModel0);
    }

    public final String component1() {
        return this.parentCommentId;
    }

    public final String component2() {
        return this.content;
    }

    public final List component3() {
        return this.images;
    }

    public final CommentEmoticonAttachmentModel component4() {
        return this.emoticon;
    }

    public final CommentCreateRequestModel copy(String s, String s1, List list0, CommentEmoticonAttachmentModel commentEmoticonAttachmentModel0) {
        A.checkNotNullParameter(s1, "content");
        return new CommentCreateRequestModel(s, s1, list0, commentEmoticonAttachmentModel0);
    }

    public static CommentCreateRequestModel copy$default(CommentCreateRequestModel commentCreateRequestModel0, String s, String s1, List list0, CommentEmoticonAttachmentModel commentEmoticonAttachmentModel0, int v, Object object0) {
        if((v & 1) != 0) {
            s = commentCreateRequestModel0.parentCommentId;
        }
        if((v & 2) != 0) {
            s1 = commentCreateRequestModel0.content;
        }
        if((v & 4) != 0) {
            list0 = commentCreateRequestModel0.images;
        }
        if((v & 8) != 0) {
            commentEmoticonAttachmentModel0 = commentCreateRequestModel0.emoticon;
        }
        return commentCreateRequestModel0.copy(s, s1, list0, commentEmoticonAttachmentModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CommentCreateRequestModel)) {
            return false;
        }
        if(!A.areEqual(this.parentCommentId, ((CommentCreateRequestModel)object0).parentCommentId)) {
            return false;
        }
        if(!A.areEqual(this.content, ((CommentCreateRequestModel)object0).content)) {
            return false;
        }
        return A.areEqual(this.images, ((CommentCreateRequestModel)object0).images) ? A.areEqual(this.emoticon, ((CommentCreateRequestModel)object0).emoticon) : false;
    }

    public final String getContent() {
        return this.content;
    }

    public final CommentEmoticonAttachmentModel getEmoticon() {
        return this.emoticon;
    }

    public final List getImages() {
        return this.images;
    }

    public final String getParentCommentId() {
        return this.parentCommentId;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.e((this.parentCommentId == null ? 0 : this.parentCommentId.hashCode()) * 0x1F, 0x1F, this.content);
        int v2 = this.images == null ? 0 : this.images.hashCode();
        CommentEmoticonAttachmentModel commentEmoticonAttachmentModel0 = this.emoticon;
        if(commentEmoticonAttachmentModel0 != null) {
            v = commentEmoticonAttachmentModel0.hashCode();
        }
        return (v1 + v2) * 0x1F + v;
    }

    public final void setParentCommentId(String s) {
        this.parentCommentId = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("CommentCreateRequestModel(parentCommentId=", this.parentCommentId, ", content=", this.content, ", images=");
        stringBuilder0.append(this.images);
        stringBuilder0.append(", emoticon=");
        stringBuilder0.append(this.emoticon);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

