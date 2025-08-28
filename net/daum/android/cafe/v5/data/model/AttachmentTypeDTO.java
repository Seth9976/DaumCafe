package net.daum.android.cafe.v5.data.model;

import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SafePublicationLazyImpl;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsafeLazyImpl;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.m;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.C;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.AttachmentTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u000B2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u000BB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/AttachmentTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/AttachmentTypeModel;", "", "<init>", "(Ljava/lang/String;I)V", "IMAGE", "EMOTICON", "VIDEO", "FILE", "POLL", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class AttachmentTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/AttachmentTypeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/AttachmentTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)AttachmentTypeDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/AttachmentTypeDTO.EMOTICON", "Lnet/daum/android/cafe/v5/data/model/AttachmentTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/AttachmentTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMOTICON extends AttachmentTypeDTO {
        public EMOTICON(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.AttachmentTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public AttachmentTypeModel toModel() {
            return AttachmentTypeModel.EMOTICON;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/AttachmentTypeDTO.FILE", "Lnet/daum/android/cafe/v5/data/model/AttachmentTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/AttachmentTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class FILE extends AttachmentTypeDTO {
        public FILE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.AttachmentTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public AttachmentTypeModel toModel() {
            return AttachmentTypeModel.FILE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/AttachmentTypeDTO.IMAGE", "Lnet/daum/android/cafe/v5/data/model/AttachmentTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/AttachmentTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class IMAGE extends AttachmentTypeDTO {
        public IMAGE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.AttachmentTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public AttachmentTypeModel toModel() {
            return AttachmentTypeModel.IMAGE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/AttachmentTypeDTO.POLL", "Lnet/daum/android/cafe/v5/data/model/AttachmentTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/AttachmentTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class POLL extends AttachmentTypeDTO {
        public POLL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.AttachmentTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public AttachmentTypeModel toModel() {
            return AttachmentTypeModel.POLL;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/AttachmentTypeDTO.VIDEO", "Lnet/daum/android/cafe/v5/data/model/AttachmentTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/AttachmentTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class VIDEO extends AttachmentTypeDTO {
        public VIDEO(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.AttachmentTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public AttachmentTypeModel toModel() {
            return AttachmentTypeModel.VIDEO;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final AttachmentTypeDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final enum AttachmentTypeDTO EMOTICON;
    public static final enum AttachmentTypeDTO FILE;
    public static final enum AttachmentTypeDTO IMAGE;
    public static final enum AttachmentTypeDTO POLL;
    public static final enum AttachmentTypeDTO VIDEO;

    private static final AttachmentTypeDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        AttachmentTypeDTO.IMAGE = new IMAGE("IMAGE", 0);
        AttachmentTypeDTO.EMOTICON = new EMOTICON("EMOTICON", 1);
        AttachmentTypeDTO.VIDEO = new VIDEO("VIDEO", 2);
        AttachmentTypeDTO.FILE = new FILE("FILE", 3);
        AttachmentTypeDTO.POLL = new POLL("POLL", 4);
        AttachmentTypeDTO[] arr_attachmentTypeDTO = {AttachmentTypeDTO.IMAGE, AttachmentTypeDTO.EMOTICON, AttachmentTypeDTO.VIDEO, AttachmentTypeDTO.FILE, AttachmentTypeDTO.POLL};
        AttachmentTypeDTO.$VALUES = arr_attachmentTypeDTO;
        AttachmentTypeDTO.$ENTRIES = new EnumEntriesList(arr_attachmentTypeDTO);
        AttachmentTypeDTO.Companion = new Companion(null);
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(8);
        if(LazyThreadSafetyMode.PUBLICATION == null) {
            NullPointerException nullPointerException0 = new NullPointerException(A.a("mode"));
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        int v = m.$EnumSwitchMapping$0[LazyThreadSafetyMode.PUBLICATION.ordinal()];
        switch(v) {
            case 1: {
                l0 = new SynchronizedLazyImpl(g0, null, 2, null);
                break;
            }
            case 2: {
                l0 = new SafePublicationLazyImpl(g0);
                break;
            }
            default: {
                if(v != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 = new UnsafeLazyImpl(g0);
                break;
            }
        }
        AttachmentTypeDTO.$cachedSerializer$delegate = l0;
    }

    private AttachmentTypeDTO(String s, int v) {
        super(s, v);
    }

    public AttachmentTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    private static final b _init_$_anonymous_() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.AttachmentTypeDTO", AttachmentTypeDTO.values());
    }

    public static b a() {
        return AttachmentTypeDTO._init_$_anonymous_();
    }

    public static kotlin.enums.a getEntries() {
        return AttachmentTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static AttachmentTypeDTO valueOf(String s) {
        return (AttachmentTypeDTO)Enum.valueOf(AttachmentTypeDTO.class, s);
    }

    public static AttachmentTypeDTO[] values() {
        return (AttachmentTypeDTO[])AttachmentTypeDTO.$VALUES.clone();
    }
}

