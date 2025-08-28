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
import net.daum.android.cafe.v5.domain.model.home.HomeAllCafePopularArticleItemModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002!\"B\u0015\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B¢\u0006\u0004\b\u0006\u0010\fJ\b\u0010\u000F\u001A\u00020\u0002H\u0016J\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\u0019\u0010\u0011\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\tHÖ\u0001J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J%\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u001FH\u0001¢\u0006\u0002\b R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemContentDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeAllCafePopularArticleItemModel;", "articles", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleDTO;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getArticles", "()Ljava/util/List;", "toModel", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeAllCafePopularArticleItemContentDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemContentDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemContentDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeAllCafePopularArticleItemContentDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeAllCafePopularArticleItemContentDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleItemContentDTO", homeAllCafePopularArticleItemContentDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("articles", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{HomeAllCafePopularArticleItemContentDTO.$childSerializers[0].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeAllCafePopularArticleItemContentDTO deserialize(j j0) {
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = HomeAllCafePopularArticleItemContentDTO.$childSerializers;
            int v = 1;
            if(f0.decodeSequentially()) {
                list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
            }
            else {
                int v1 = 0;
                List list1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            list1 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list1);
                            v1 = 1;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                list0 = list1;
                v = v1;
            }
            f0.endStructure(r0);
            return new HomeAllCafePopularArticleItemContentDTO(v, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((HomeAllCafePopularArticleItemContentDTO)object0));
        }

        public final void serialize(J8.l l0, HomeAllCafePopularArticleItemContentDTO homeAllCafePopularArticleItemContentDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeAllCafePopularArticleItemContentDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeAllCafePopularArticleItemContentDTO.write$Self$app_prodRelease(homeAllCafePopularArticleItemContentDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemContentDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeAllCafePopularArticleItemContentDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List articles;

    static {
        HomeAllCafePopularArticleItemContentDTO.Companion = new Companion(null);
        HomeAllCafePopularArticleItemContentDTO.$stable = 8;
        d d0 = new d(20);
        HomeAllCafePopularArticleItemContentDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, d0)};
    }

    public HomeAllCafePopularArticleItemContentDTO(int v, List list0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.articles = list0;
    }

    public HomeAllCafePopularArticleItemContentDTO(List list0) {
        A.checkNotNullParameter(list0, "articles");
        super();
        this.articles = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleDTO..serializer.INSTANCE);
    }

    public static b a() {
        return HomeAllCafePopularArticleItemContentDTO._childSerializers$_anonymous_();
    }

    public final List component1() {
        return this.articles;
    }

    public final HomeAllCafePopularArticleItemContentDTO copy(List list0) {
        A.checkNotNullParameter(list0, "articles");
        return new HomeAllCafePopularArticleItemContentDTO(list0);
    }

    public static HomeAllCafePopularArticleItemContentDTO copy$default(HomeAllCafePopularArticleItemContentDTO homeAllCafePopularArticleItemContentDTO0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeAllCafePopularArticleItemContentDTO0.articles;
        }
        return homeAllCafePopularArticleItemContentDTO0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeAllCafePopularArticleItemContentDTO ? A.areEqual(this.articles, ((HomeAllCafePopularArticleItemContentDTO)object0).articles) : false;
    }

    public final List getArticles() {
        return this.articles;
    }

    @Override
    public int hashCode() {
        return this.articles.hashCode();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeAllCafePopularArticleItemModel toModel() {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.articles, 10));
        for(Object object0: this.articles) {
            arrayList0.add(((HomeAllCafePopularArticleDTO)object0).toModel());
        }
        return new HomeAllCafePopularArticleItemModel(arrayList0);
    }

    @Override
    public String toString() {
        return "HomeAllCafePopularArticleItemContentDTO(articles=" + this.articles + ")";
    }

    public static final void write$Self$app_prodRelease(HomeAllCafePopularArticleItemContentDTO homeAllCafePopularArticleItemContentDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)HomeAllCafePopularArticleItemContentDTO.$childSerializers[0].getValue()), homeAllCafePopularArticleItemContentDTO0.articles);
    }
}

