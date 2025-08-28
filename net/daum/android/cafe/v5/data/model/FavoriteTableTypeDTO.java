package net.daum.android.cafe.v5.data.model;

import java.lang.annotation.Annotation;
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
import net.daum.android.cafe.v5.domain.model.FavoriteTableTypeModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/FavoriteTableTypeModel;", "", "<init>", "(Ljava/lang/String;I)V", "FavoriteTable", "SubscribeTable", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class FavoriteTableTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)FavoriteTableTypeDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO.FavoriteTable", "Lnet/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/FavoriteTableTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class FavoriteTable extends FavoriteTableTypeDTO {
        public FavoriteTable(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.FavoriteTableTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public FavoriteTableTypeModel toModel() {
            return FavoriteTableTypeModel.FavoriteTable;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO.SubscribeTable", "Lnet/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/FavoriteTableTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SubscribeTable extends FavoriteTableTypeDTO {
        public SubscribeTable(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.FavoriteTableTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public FavoriteTableTypeModel toModel() {
            return FavoriteTableTypeModel.SubscribeTable;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final FavoriteTableTypeDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final enum FavoriteTableTypeDTO FavoriteTable;
    public static final enum FavoriteTableTypeDTO SubscribeTable;

    private static final FavoriteTableTypeDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        FavoriteTableTypeDTO.FavoriteTable = new FavoriteTable("FavoriteTable", 0);
        FavoriteTableTypeDTO.SubscribeTable = new SubscribeTable("SubscribeTable", 1);
        FavoriteTableTypeDTO[] arr_favoriteTableTypeDTO = {FavoriteTableTypeDTO.FavoriteTable, FavoriteTableTypeDTO.SubscribeTable};
        FavoriteTableTypeDTO.$VALUES = arr_favoriteTableTypeDTO;
        FavoriteTableTypeDTO.$ENTRIES = new EnumEntriesList(arr_favoriteTableTypeDTO);
        FavoriteTableTypeDTO.Companion = new Companion(null);
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(26);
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
        FavoriteTableTypeDTO.$cachedSerializer$delegate = l0;
    }

    private FavoriteTableTypeDTO(String s, int v) {
        super(s, v);
    }

    public FavoriteTableTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    private static final b _init_$_anonymous_() {
        return C.createAnnotatedEnumSerializer("net.daum.android.cafe.v5.data.model.FavoriteTableTypeDTO", FavoriteTableTypeDTO.values(), new String[]{"FAVORITE_TABLE", "SUBSCRIBE_TABLE"}, new Annotation[][]{0, 0}, null);
    }

    public static b a() {
        return FavoriteTableTypeDTO._init_$_anonymous_();
    }

    public static kotlin.enums.a getEntries() {
        return FavoriteTableTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static FavoriteTableTypeDTO valueOf(String s) {
        return (FavoriteTableTypeDTO)Enum.valueOf(FavoriteTableTypeDTO.class, s);
    }

    public static FavoriteTableTypeDTO[] values() {
        return (FavoriteTableTypeDTO[])FavoriteTableTypeDTO.$VALUES.clone();
    }
}

