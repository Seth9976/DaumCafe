package net.daum.android.cafe.v5.presentation.model.request;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.commentwrite.CommentAttachment.Emoticon;
import net.daum.android.cafe.model.commentwrite.CommentAttachment.Image;
import net.daum.android.cafe.v5.domain.model.request.CommentCreateRequestModel;
import net.daum.android.cafe.v5.domain.model.request.CommentEmoticonAttachmentModel;
import net.daum.android.cafe.v5.domain.model.request.CommentImageAttachmentModel;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u001AB\'\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0016\u001A\u00020\u0017H\u0016R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER \u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001A\u0010\u0007\u001A\u00020\bX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u0082\u0001\u0003\u001B\u001C\u001D¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest;", "", "content", "", "attachObjects", "", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment;", "isBest", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getAttachObjects", "()Ljava/util/List;", "setAttachObjects", "(Ljava/util/List;)V", "()Z", "setBest", "(Z)V", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/CommentCreateRequestModel;", "Create", "Modify", "Reply", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest$Create;", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest$Modify;", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest$Reply;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class CommentRequest {
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest$Create;", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest;", "content", "", "attachObjects", "", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment;", "isBest", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Create extends CommentRequest {
        public static final int $stable = 8;

        public Create(String s, List list0, boolean z) {
            A.checkNotNullParameter(s, "content");
            A.checkNotNullParameter(list0, "attachObjects");
            super(s, list0, z, null);
        }

        public Create(String s, List list0, boolean z, int v, s s1) {
            if((v & 4) != 0) {
                z = false;
            }
            this(s, list0, z);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fJ\b\u0010\u0013\u001A\u00020\u0014H\u0016R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001C\u0010\b\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u000E\"\u0004\b\u0012\u0010\u0010¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest$Modify;", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest;", "originCommentId", "", "content", "attachObjects", "", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment;", "parentCommentId", "isBest", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V", "getOriginCommentId", "()Ljava/lang/String;", "setOriginCommentId", "(Ljava/lang/String;)V", "getParentCommentId", "setParentCommentId", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/CommentCreateRequestModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Modify extends CommentRequest {
        public static final int $stable = 8;
        private String originCommentId;
        private String parentCommentId;

        public Modify(String s, String s1, List list0, String s2, boolean z) {
            A.checkNotNullParameter(s, "originCommentId");
            A.checkNotNullParameter(s1, "content");
            A.checkNotNullParameter(list0, "attachObjects");
            super(s1, list0, z, null);
            this.originCommentId = s;
            this.parentCommentId = s2;
        }

        public Modify(String s, String s1, List list0, String s2, boolean z, int v, s s3) {
            if((v & 8) != 0) {
                s2 = null;
            }
            if((v & 16) != 0) {
                z = false;
            }
            this(s, s1, list0, s2, z);
        }

        public final String getOriginCommentId() {
            return this.originCommentId;
        }

        public final String getParentCommentId() {
            return this.parentCommentId;
        }

        public final void setOriginCommentId(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.originCommentId = s;
        }

        public final void setParentCommentId(String s) {
            this.parentCommentId = s;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.request.CommentRequest
        public CommentCreateRequestModel toRequestModel() {
            CommentCreateRequestModel commentCreateRequestModel0 = super.toRequestModel();
            commentCreateRequestModel0.setParentCommentId(this.parentCommentId);
            return commentCreateRequestModel0;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\b\u0010\u0010\u001A\u00020\u0011H\u0016R\u001C\u0010\u0007\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000F¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest$Reply;", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest;", "content", "", "attachObjects", "", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment;", "parentCommentId", "isBest", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V", "getParentCommentId", "()Ljava/lang/String;", "setParentCommentId", "(Ljava/lang/String;)V", "toRequestModel", "Lnet/daum/android/cafe/v5/domain/model/request/CommentCreateRequestModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Reply extends CommentRequest {
        public static final int $stable = 8;
        private String parentCommentId;

        public Reply(String s, List list0, String s1, boolean z) {
            A.checkNotNullParameter(s, "content");
            A.checkNotNullParameter(list0, "attachObjects");
            super(s, list0, z, null);
            this.parentCommentId = s1;
        }

        public Reply(String s, List list0, String s1, boolean z, int v, s s2) {
            if((v & 4) != 0) {
                s1 = null;
            }
            if((v & 8) != 0) {
                z = false;
            }
            this(s, list0, s1, z);
        }

        public final String getParentCommentId() {
            return this.parentCommentId;
        }

        public final void setParentCommentId(String s) {
            this.parentCommentId = s;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.request.CommentRequest
        public CommentCreateRequestModel toRequestModel() {
            CommentCreateRequestModel commentCreateRequestModel0 = super.toRequestModel();
            commentCreateRequestModel0.setParentCommentId(this.parentCommentId);
            return commentCreateRequestModel0;
        }
    }

    public static final int $stable = 8;
    private List attachObjects;
    private String content;
    private boolean isBest;

    private CommentRequest(String s, List list0, boolean z) {
        super();
        this.content = s;
        this.attachObjects = list0;
        this.isBest = z;
    }

    public CommentRequest(String s, List list0, boolean z, s s1) {
        this(s, list0, z);
    }

    public final List getAttachObjects() {
        return this.attachObjects;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean isBest() {
        return this.isBest;
    }

    public final void setAttachObjects(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.attachObjects = list0;
    }

    public final void setBest(boolean z) {
        this.isBest = z;
    }

    public final void setContent(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.content = s;
    }

    public CommentCreateRequestModel toRequestModel() {
        String s = this.content;
        Iterable iterable0 = this.attachObjects;
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(object0 instanceof Image) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            arrayList1.add(new CommentImageAttachmentModel(((Image)object1).getName(), ((Image)object1).getUrl(), ((Image)object1).getMimeType(), ((Image)object1).getSize()));
        }
        if(arrayList1.isEmpty()) {
            arrayList1 = null;
        }
        Iterable iterable1 = this.attachObjects;
        ArrayList arrayList2 = new ArrayList();
        for(Object object2: iterable1) {
            if(object2 instanceof Emoticon) {
                arrayList2.add(object2);
            }
        }
        ArrayList arrayList3 = new ArrayList(i0.collectionSizeOrDefault(arrayList2, 10));
        for(Object object3: arrayList2) {
            arrayList3.add(new CommentEmoticonAttachmentModel(((Emoticon)object3).getUrl()));
        }
        return new CommentCreateRequestModel(null, s, arrayList1, ((CommentEmoticonAttachmentModel)s0.firstOrNull(arrayList3)), 1, null);
    }
}

