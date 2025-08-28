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
import kotlinx.serialization.g;
import kotlinx.serialization.internal.C;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.domain.base.b;
import net.daum.android.cafe.v5.domain.model.PostImageSizeConfigModel;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;", "", "<init>", "(Ljava/lang/String;I)V", "STANDARD", "ORIGIN", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class PostImageSizeConfigDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00030\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;", "Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;", "<init>", "()V", "from", "requestModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[PostImageSizeConfigModel.values().length];
                try {
                    arr_v[PostImageSizeConfigModel.STANDARD.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[PostImageSizeConfigModel.ORIGIN.ordinal()] = 2;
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

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(b b0) {
            return this.from(((PostImageSizeConfigModel)b0));
        }

        public PostImageSizeConfigDTO from(PostImageSizeConfigModel postImageSizeConfigModel0) {
            A.checkNotNullParameter(postImageSizeConfigModel0, "requestModel");
            switch(WhenMappings.$EnumSwitchMapping$0[postImageSizeConfigModel0.ordinal()]) {
                case 1: {
                    return PostImageSizeConfigDTO.STANDARD;
                }
                case 2: {
                    return PostImageSizeConfigDTO.ORIGIN;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }

        private final kotlinx.serialization.b get$cachedSerializer() {
            return (kotlinx.serialization.b)PostImageSizeConfigDTO.$cachedSerializer$delegate.getValue();
        }

        public final kotlinx.serialization.b serializer() {
            return this.get$cachedSerializer();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO.ORIGIN", "Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ORIGIN extends PostImageSizeConfigDTO {
        public ORIGIN(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.PostImageSizeConfigDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public PostImageSizeConfigModel toModel() {
            return PostImageSizeConfigModel.ORIGIN;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO.STANDARD", "Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class STANDARD extends PostImageSizeConfigDTO {
        public STANDARD(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.PostImageSizeConfigDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public PostImageSizeConfigModel toModel() {
            return PostImageSizeConfigModel.STANDARD;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final PostImageSizeConfigDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final enum PostImageSizeConfigDTO ORIGIN;
    public static final enum PostImageSizeConfigDTO STANDARD;

    private static final PostImageSizeConfigDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        PostImageSizeConfigDTO.STANDARD = new STANDARD("STANDARD", 0);
        PostImageSizeConfigDTO.ORIGIN = new ORIGIN("ORIGIN", 1);
        PostImageSizeConfigDTO[] arr_postImageSizeConfigDTO = {PostImageSizeConfigDTO.STANDARD, PostImageSizeConfigDTO.ORIGIN};
        PostImageSizeConfigDTO.$VALUES = arr_postImageSizeConfigDTO;
        PostImageSizeConfigDTO.$ENTRIES = new EnumEntriesList(arr_postImageSizeConfigDTO);
        PostImageSizeConfigDTO.Companion = new Companion(null);
        c c0 = new c(9);
        if(LazyThreadSafetyMode.PUBLICATION == null) {
            NullPointerException nullPointerException0 = new NullPointerException(A.a("mode"));
            A.b(A.class.getName(), nullPointerException0);
            throw nullPointerException0;
        }
        int v = m.$EnumSwitchMapping$0[LazyThreadSafetyMode.PUBLICATION.ordinal()];
        switch(v) {
            case 1: {
                l0 = new SynchronizedLazyImpl(c0, null, 2, null);
                break;
            }
            case 2: {
                l0 = new SafePublicationLazyImpl(c0);
                break;
            }
            default: {
                if(v != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 = new UnsafeLazyImpl(c0);
                break;
            }
        }
        PostImageSizeConfigDTO.$cachedSerializer$delegate = l0;
    }

    private PostImageSizeConfigDTO(String s, int v) {
        super(s, v);
    }

    public PostImageSizeConfigDTO(String s, int v, s s1) {
        this(s, v);
    }

    private static final kotlinx.serialization.b _init_$_anonymous_() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.PostImageSizeConfigDTO", PostImageSizeConfigDTO.values());
    }

    public static kotlin.enums.a getEntries() {
        return PostImageSizeConfigDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static PostImageSizeConfigDTO valueOf(String s) {
        return (PostImageSizeConfigDTO)Enum.valueOf(PostImageSizeConfigDTO.class, s);
    }

    public static PostImageSizeConfigDTO[] values() {
        return (PostImageSizeConfigDTO[])PostImageSizeConfigDTO.$VALUES.clone();
    }
}

