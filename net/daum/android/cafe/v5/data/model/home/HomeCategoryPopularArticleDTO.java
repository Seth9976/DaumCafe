package net.daum.android.cafe.v5.data.model.home;

import J8.h;
import J8.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.data.model.d;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryModel;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryPopularArticleModel;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \'2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002&\'B\u001D\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tB5\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u000E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\b\u0010\u0013\u001A\u00020\u0002H\u0016J\t\u0010\u0014\u001A\u00020\u0004HÆ\u0003J\u000F\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J#\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u000BHÖ\u0001J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J%\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u00002\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryPopularArticleModel;", "category", "Lnet/daum/android/cafe/v5/data/model/home/HomeArticleCategoryDTO;", "article", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryArticleDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/home/HomeArticleCategoryDTO;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/home/HomeArticleCategoryDTO;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCategory", "()Lnet/daum/android/cafe/v5/data/model/home/HomeArticleCategoryDTO;", "getArticle", "()Ljava/util/List;", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeCategoryPopularArticleDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeCategoryPopularArticleDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeCategoryPopularArticleDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeCategoryPopularArticleDTO", homeCategoryPopularArticleDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("category", false);
            pluginGeneratedSerialDescriptor0.addElement("article", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = HomeCategoryPopularArticleDTO.$childSerializers;
            return new b[]{net.daum.android.cafe.v5.data.model.home.HomeArticleCategoryDTO..serializer.INSTANCE, arr_l[1].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeCategoryPopularArticleDTO deserialize(j j0) {
            int v;
            List list0;
            HomeArticleCategoryDTO homeArticleCategoryDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = HomeCategoryPopularArticleDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                homeArticleCategoryDTO0 = (HomeArticleCategoryDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeArticleCategoryDTO..serializer.INSTANCE, null);
                list0 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                v = 3;
            }
            else {
                int v1 = 0;
                List list1 = null;
                HomeArticleCategoryDTO homeArticleCategoryDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            homeArticleCategoryDTO1 = (HomeArticleCategoryDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeArticleCategoryDTO..serializer.INSTANCE, homeArticleCategoryDTO1);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            list1 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list1);
                            v1 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                list0 = list1;
                homeArticleCategoryDTO0 = homeArticleCategoryDTO1;
                v = v1;
            }
            f0.endStructure(r0);
            return new HomeCategoryPopularArticleDTO(v, homeArticleCategoryDTO0, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((HomeCategoryPopularArticleDTO)object0));
        }

        public final void serialize(J8.l l0, HomeCategoryPopularArticleDTO homeCategoryPopularArticleDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeCategoryPopularArticleDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeCategoryPopularArticleDTO.write$Self$app_prodRelease(homeCategoryPopularArticleDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final l[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final List article;
    private final HomeArticleCategoryDTO category;

    static {
        HomeCategoryPopularArticleDTO.Companion = new Companion(null);
        HomeCategoryPopularArticleDTO.$stable = 8;
        d d0 = new d(23);
        HomeCategoryPopularArticleDTO.$childSerializers = new l[]{null, n.lazy(LazyThreadSafetyMode.PUBLICATION, d0)};
    }

    public HomeCategoryPopularArticleDTO(int v, HomeArticleCategoryDTO homeArticleCategoryDTO0, List list0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.category = homeArticleCategoryDTO0;
        this.article = list0;
    }

    public HomeCategoryPopularArticleDTO(HomeArticleCategoryDTO homeArticleCategoryDTO0, List list0) {
        A.checkNotNullParameter(homeArticleCategoryDTO0, "category");
        A.checkNotNullParameter(list0, "article");
        super();
        this.category = homeArticleCategoryDTO0;
        this.article = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeCategoryArticleDTO..serializer.INSTANCE);
    }

    public static b a() {
        return HomeCategoryPopularArticleDTO._childSerializers$_anonymous_();
    }

    public final HomeArticleCategoryDTO component1() {
        return this.category;
    }

    public final List component2() {
        return this.article;
    }

    public final HomeCategoryPopularArticleDTO copy(HomeArticleCategoryDTO homeArticleCategoryDTO0, List list0) {
        A.checkNotNullParameter(homeArticleCategoryDTO0, "category");
        A.checkNotNullParameter(list0, "article");
        return new HomeCategoryPopularArticleDTO(homeArticleCategoryDTO0, list0);
    }

    public static HomeCategoryPopularArticleDTO copy$default(HomeCategoryPopularArticleDTO homeCategoryPopularArticleDTO0, HomeArticleCategoryDTO homeArticleCategoryDTO0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            homeArticleCategoryDTO0 = homeCategoryPopularArticleDTO0.category;
        }
        if((v & 2) != 0) {
            list0 = homeCategoryPopularArticleDTO0.article;
        }
        return homeCategoryPopularArticleDTO0.copy(homeArticleCategoryDTO0, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeCategoryPopularArticleDTO)) {
            return false;
        }
        return A.areEqual(this.category, ((HomeCategoryPopularArticleDTO)object0).category) ? A.areEqual(this.article, ((HomeCategoryPopularArticleDTO)object0).article) : false;
    }

    public final List getArticle() {
        return this.article;
    }

    public final HomeArticleCategoryDTO getCategory() {
        return this.category;
    }

    @Override
    public int hashCode() {
        return this.article.hashCode() + this.category.hashCode() * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeCategoryPopularArticleModel toModel() {
        HomeCategoryModel homeCategoryModel0 = this.category.toModel();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.article, 10));
        for(Object object0: this.article) {
            arrayList0.add(((HomeCategoryArticleDTO)object0).toModel());
        }
        return new HomeCategoryPopularArticleModel(homeCategoryModel0, arrayList0);
    }

    @Override
    public String toString() {
        return "HomeCategoryPopularArticleDTO(category=" + this.category + ", article=" + this.article + ")";
    }

    public static final void write$Self$app_prodRelease(HomeCategoryPopularArticleDTO homeCategoryPopularArticleDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.home.HomeArticleCategoryDTO..serializer.INSTANCE, homeCategoryPopularArticleDTO0.category);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)HomeCategoryPopularArticleDTO.$childSerializers[1].getValue()), homeCategoryPopularArticleDTO0.article);
    }
}

