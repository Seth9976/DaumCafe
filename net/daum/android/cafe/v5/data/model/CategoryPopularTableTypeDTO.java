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
import net.daum.android.cafe.v5.domain.model.CategoryPopularTableType;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/CategoryPopularTableType;", "", "<init>", "(Ljava/lang/String;I)V", "Popular", "Category", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class CategoryPopularTableTypeDTO extends Enum implements a {
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO.Category", "Lnet/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CategoryPopularTableType;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class Category extends CategoryPopularTableTypeDTO {
        public Category(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CategoryPopularTableTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CategoryPopularTableType toModel() {
            return CategoryPopularTableType.Category;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)CategoryPopularTableTypeDTO.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO.Popular", "Lnet/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/CategoryPopularTableType;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class Popular extends CategoryPopularTableTypeDTO {
        public Popular(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.v5.data.model.CategoryPopularTableTypeDTO
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public CategoryPopularTableType toModel() {
            return CategoryPopularTableType.Popular;
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final CategoryPopularTableTypeDTO[] $VALUES;
    private static final l $cachedSerializer$delegate;
    public static final enum CategoryPopularTableTypeDTO Category;
    public static final Companion Companion;
    public static final enum CategoryPopularTableTypeDTO Popular;

    private static final CategoryPopularTableTypeDTO[] $values() [...] // Inlined contents

    static {
        l l0;
        CategoryPopularTableTypeDTO.Popular = new Popular("Popular", 0);
        CategoryPopularTableTypeDTO.Category = new Category("Category", 1);
        CategoryPopularTableTypeDTO[] arr_categoryPopularTableTypeDTO = {CategoryPopularTableTypeDTO.Popular, CategoryPopularTableTypeDTO.Category};
        CategoryPopularTableTypeDTO.$VALUES = arr_categoryPopularTableTypeDTO;
        CategoryPopularTableTypeDTO.$ENTRIES = new EnumEntriesList(arr_categoryPopularTableTypeDTO);
        CategoryPopularTableTypeDTO.Companion = new Companion(null);
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(10);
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
        CategoryPopularTableTypeDTO.$cachedSerializer$delegate = l0;
    }

    private CategoryPopularTableTypeDTO(String s, int v) {
        super(s, v);
    }

    public CategoryPopularTableTypeDTO(String s, int v, s s1) {
        this(s, v);
    }

    private static final b _init_$_anonymous_() {
        return C.createAnnotatedEnumSerializer("net.daum.android.cafe.v5.data.model.CategoryPopularTableTypeDTO", CategoryPopularTableTypeDTO.values(), new String[]{"POPULAR", "CATEGORY"}, new Annotation[][]{0, 0}, null);
    }

    public static b a() {
        return CategoryPopularTableTypeDTO._init_$_anonymous_();
    }

    public static kotlin.enums.a getEntries() {
        return CategoryPopularTableTypeDTO.$ENTRIES;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public abstract net.daum.android.cafe.v5.domain.base.a toModel();

    public static CategoryPopularTableTypeDTO valueOf(String s) {
        return (CategoryPopularTableTypeDTO)Enum.valueOf(CategoryPopularTableTypeDTO.class, s);
    }

    public static CategoryPopularTableTypeDTO[] values() {
        return (CategoryPopularTableTypeDTO[])CategoryPopularTableTypeDTO.$VALUES.clone();
    }
}

