package net.daum.android.cafe.v5.data.model;

import Tb.f;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.CommentStatusModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "TEMPORARY_RESTRICTED", "ADMIN_DELETED", "DELETED", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g(with = Companion.class)
public abstract class CommentStatusDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CommentStatusDTO.ADMIN_DELETED", "Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ADMIN_DELETED extends CommentStatusDTO {
        public ADMIN_DELETED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CommentStatusDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CommentStatusModel toModel() {
            return CommentStatusModel.ADMIN_DELETED;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00020\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO$Companion;", "Lnet/daum/android/cafe/external/retrofit/converter/serialization/DefaultEnumSerializer;", "Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion extends f {
        private Companion() {
            super(CommentStatusDTO.class, CommentStatusDTO.NORMAL);
        }

        public Companion(s s0) {
            this();
        }

        public final b serializer() {
            return CommentStatusDTO.Companion;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CommentStatusDTO.DELETED", "Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class DELETED extends CommentStatusDTO {
        public DELETED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CommentStatusDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CommentStatusModel toModel() {
            return CommentStatusModel.DELETED;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CommentStatusDTO.NORMAL", "Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NORMAL extends CommentStatusDTO {
        public NORMAL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CommentStatusDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CommentStatusModel toModel() {
            return CommentStatusModel.NORMAL;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CommentStatusDTO.TEMPORARY_RESTRICTED", "Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class TEMPORARY_RESTRICTED extends CommentStatusDTO {
        public TEMPORARY_RESTRICTED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CommentStatusDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CommentStatusModel toModel() {
            return CommentStatusModel.TEMPORARY_RESTRICTED;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final CommentStatusDTO[] $VALUES;
    public static final enum CommentStatusDTO ADMIN_DELETED;
    public static final Companion Companion;
    public static final enum CommentStatusDTO DELETED;
    public static final enum CommentStatusDTO NORMAL;
    public static final enum CommentStatusDTO TEMPORARY_RESTRICTED;

    private static final CommentStatusDTO[] $values() [...] // Inlined contents

    static {
        CommentStatusDTO.NORMAL = new NORMAL("NORMAL", 0);
        CommentStatusDTO.TEMPORARY_RESTRICTED = new TEMPORARY_RESTRICTED("TEMPORARY_RESTRICTED", 1);
        CommentStatusDTO.ADMIN_DELETED = new ADMIN_DELETED("ADMIN_DELETED", 2);
        CommentStatusDTO.DELETED = new DELETED("DELETED", 3);
        CommentStatusDTO[] arr_commentStatusDTO = {CommentStatusDTO.NORMAL, CommentStatusDTO.TEMPORARY_RESTRICTED, CommentStatusDTO.ADMIN_DELETED, CommentStatusDTO.DELETED};
        CommentStatusDTO.$VALUES = arr_commentStatusDTO;
        A.checkNotNullParameter(arr_commentStatusDTO, "entries");
        CommentStatusDTO.$ENTRIES = new EnumEntriesList(arr_commentStatusDTO);
        CommentStatusDTO.Companion = new Companion(null);
    }

    private CommentStatusDTO(String s, int v) {
        super(s, v);
    }

    public CommentStatusDTO(String s, int v, s s1) {
        this(s, v);
    }

    public static kotlin.enums.a getEntries() {
        return CommentStatusDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static CommentStatusDTO valueOf(String s) {
        return (CommentStatusDTO)Enum.valueOf(CommentStatusDTO.class, s);
    }

    public static CommentStatusDTO[] values() {
        return (CommentStatusDTO[])CommentStatusDTO.$VALUES.clone();
    }
}

