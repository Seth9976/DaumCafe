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
import net.daum.android.cafe.v5.domain.model.TableRestrictedTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "TEMPORARY_RESTRICTED", "ADMIN_DELETED", "DELETED", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class TableRestrictedTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO.ADMIN_DELETED", "Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ADMIN_DELETED extends TableRestrictedTypeDTO {
        public ADMIN_DELETED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.TableRestrictedTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public TableRestrictedTypeModel toModel() {
            return TableRestrictedTypeModel.ADMIN_DELETED;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)TableRestrictedTypeDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO.DELETED", "Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class DELETED extends TableRestrictedTypeDTO {
        public DELETED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.TableRestrictedTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public TableRestrictedTypeModel toModel() {
            return TableRestrictedTypeModel.DELETED;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO.NORMAL", "Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NORMAL extends TableRestrictedTypeDTO {
        public NORMAL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.TableRestrictedTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public TableRestrictedTypeModel toModel() {
            return TableRestrictedTypeModel.NORMAL;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO.TEMPORARY_RESTRICTED", "Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictedTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class TEMPORARY_RESTRICTED extends TableRestrictedTypeDTO {
        public TEMPORARY_RESTRICTED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.TableRestrictedTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public TableRestrictedTypeModel toModel() {
            return TableRestrictedTypeModel.TEMPORARY_RESTRICTED;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final TableRestrictedTypeDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final enum TableRestrictedTypeDTO ADMIN_DELETED;
    public static final Companion Companion;
    public static final enum TableRestrictedTypeDTO DELETED;
    public static final enum TableRestrictedTypeDTO NORMAL;
    public static final enum TableRestrictedTypeDTO TEMPORARY_RESTRICTED;

    private static final TableRestrictedTypeDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        TableRestrictedTypeDTO.NORMAL = new NORMAL("NORMAL", 0);
        TableRestrictedTypeDTO.TEMPORARY_RESTRICTED = new TEMPORARY_RESTRICTED("TEMPORARY_RESTRICTED", 1);
        TableRestrictedTypeDTO.ADMIN_DELETED = new ADMIN_DELETED("ADMIN_DELETED", 2);
        TableRestrictedTypeDTO.DELETED = new DELETED("DELETED", 3);
        TableRestrictedTypeDTO[] arr_tableRestrictedTypeDTO = {TableRestrictedTypeDTO.NORMAL, TableRestrictedTypeDTO.TEMPORARY_RESTRICTED, TableRestrictedTypeDTO.ADMIN_DELETED, TableRestrictedTypeDTO.DELETED};
        TableRestrictedTypeDTO.$VALUES = arr_tableRestrictedTypeDTO;
        TableRestrictedTypeDTO.$ENTRIES = new EnumEntriesList(arr_tableRestrictedTypeDTO);
        TableRestrictedTypeDTO.Companion = new Companion(null);
        d d0 = new d(1);
        if(LazyThreadSafetyMode.PUBLICATION == null) {
            NullPointerException nullPointerException0 = new NullPointerException(A.a("mode"));
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        int v = m.$EnumSwitchMapping$0[LazyThreadSafetyMode.PUBLICATION.ordinal()];
        switch(v) {
            case 1: {
                l0 = new SynchronizedLazyImpl(d0, null, 2, null);
                break;
            }
            case 2: {
                l0 = new SafePublicationLazyImpl(d0);
                break;
            }
            default: {
                if(v != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 = new UnsafeLazyImpl(d0);
                break;
            }
        }
        TableRestrictedTypeDTO.$cachedSerializer$delegate = l0;
    }

    private TableRestrictedTypeDTO(String s, int v) {
        super(s, v);
    }

    public TableRestrictedTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    private static final b _init_$_anonymous_() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.TableRestrictedTypeDTO", TableRestrictedTypeDTO.values());
    }

    public static kotlin.enums.a getEntries() {
        return TableRestrictedTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static TableRestrictedTypeDTO valueOf(String s) {
        return (TableRestrictedTypeDTO)Enum.valueOf(TableRestrictedTypeDTO.class, s);
    }

    public static TableRestrictedTypeDTO[] values() {
        return (TableRestrictedTypeDTO[])TableRestrictedTypeDTO.$VALUES.clone();
    }
}

