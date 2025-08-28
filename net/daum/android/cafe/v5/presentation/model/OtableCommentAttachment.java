package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtableCommentAttachmentModel;
import net.daum.android.cafe.v5.domain.model.OtableCommentAttachmentTypeModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u000E2\u00020\u0001:\u0003\f\r\u000EB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B\u0082\u0001\u0002\u000F\u0010¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment;", "", "seq", "", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "<init>", "(JLnet/daum/android/cafe/v5/presentation/model/OcafeImage;)V", "getSeq", "()J", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "Image", "Emoticon", "Companion", "Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment$Emoticon;", "Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment$Image;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OtableCommentAttachment {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[OtableCommentAttachmentTypeModel.values().length];
                try {
                    arr_v[OtableCommentAttachmentTypeModel.IMAGE.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[OtableCommentAttachmentTypeModel.EMOTICON.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                WhenMappings.$EnumSwitchMapping$0 = arr_v;
            }
        }

        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableCommentAttachmentModel)a0));
        }

        public OtableCommentAttachment from(OtableCommentAttachmentModel otableCommentAttachmentModel0) {
            A.checkNotNullParameter(otableCommentAttachmentModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[otableCommentAttachmentModel0.getType().ordinal()]) {
                case 1: {
                    long v = otableCommentAttachmentModel0.getSeq();
                    String s = otableCommentAttachmentModel0.getName();
                    String s1 = s == null ? "" : s;
                    String s2 = otableCommentAttachmentModel0.getSrc();
                    String s3 = otableCommentAttachmentModel0.getMimeType();
                    return s3 == null ? new Image(v, s1, s2, "", otableCommentAttachmentModel0.getSize()) : new Image(v, s1, s2, s3, otableCommentAttachmentModel0.getSize());
                }
                case 2: {
                    return new Emoticon(otableCommentAttachmentModel0.getSeq(), otableCommentAttachmentModel0.getUrl());
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment$Emoticon;", "Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment;", "seq", "", "url", "", "<init>", "(JLjava/lang/String;)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Emoticon extends OtableCommentAttachment {
        public static final int $stable = 8;

        public Emoticon(long v, String s) {
            A.checkNotNullParameter(s, "url");
            super(v, new OcafeImage(s), null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000B\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment$Image;", "Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment;", "seq", "", "name", "", "url", "mimeType", "size", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getName", "()Ljava/lang/String;", "getMimeType", "getSize", "()J", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Image extends OtableCommentAttachment {
        public static final int $stable = 8;
        private final String mimeType;
        private final String name;
        private final long size;

        public Image(long v, String s, String s1, String s2, long v1) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "url");
            A.checkNotNullParameter(s2, "mimeType");
            super(v, new OcafeImage(s1), null);
            this.name = s;
            this.mimeType = s2;
            this.size = v1;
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

    public static final int $stable;
    public static final Companion Companion;
    private final OcafeImage image;
    private final long seq;

    static {
        OtableCommentAttachment.Companion = new Companion(null);
        OtableCommentAttachment.$stable = 8;
    }

    private OtableCommentAttachment(long v, OcafeImage ocafeImage0) {
        super();
        this.seq = v;
        this.image = ocafeImage0;
    }

    public OtableCommentAttachment(long v, OcafeImage ocafeImage0, s s0) {
        this(v, ocafeImage0);
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    public final long getSeq() {
        return this.seq;
    }
}

