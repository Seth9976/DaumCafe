package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtablePopularPostsModel;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B%\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000BB;\b\u0010\u0012\u0006\u0010\f\u001A\u00020\u0006\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u000E\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\n\u0010\u000FJ\b\u0010\u0016\u001A\u00020\u0002H\u0016J\t\u0010\u0017\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0006HÆ\u0003J\u000F\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J-\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u00042\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\u0006HÖ\u0001J\t\u0010\u001F\u001A\u00020 HÖ\u0001J%\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u00002\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtablePopularPostsDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtablePopularPostsModel;", "hasMore", "", "totalCount", "", "posts", "", "Lnet/daum/android/cafe/v5/data/model/PostForListDTO;", "<init>", "(ZILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getHasMore", "()Z", "getTotalCount", "()I", "getPosts", "()Ljava/util/List;", "toModel", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtablePopularPostsDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtablePopularPostsDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtablePopularPostsDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otablePopularPostsDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otablePopularPostsDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtablePopularPostsDTO", otablePopularPostsDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("hasMore", false);
            pluginGeneratedSerialDescriptor0.addElement("totalCount", false);
            pluginGeneratedSerialDescriptor0.addElement("posts", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtablePopularPostsDTO.$childSerializers;
            return new b[]{i.INSTANCE, S.INSTANCE, arr_l[2].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtablePopularPostsDTO deserialize(j j0) {
            int v2;
            int v1;
            boolean z1;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtablePopularPostsDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                boolean z = f0.decodeBooleanElement(r0, 0);
                int v = f0.decodeIntElement(r0, 1);
                list0 = (List)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                z1 = z;
                v1 = 7;
                v2 = v;
            }
            else {
                boolean z2 = false;
                int v3 = 0;
                List list1 = null;
                int v4 = 0;
                boolean z3 = true;
                while(z3) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z3 = false;
                            break;
                        }
                        case 0: {
                            z2 = f0.decodeBooleanElement(r0, 0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            v3 = f0.decodeIntElement(r0, 1);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            list1 = (List)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), list1);
                            v4 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                z1 = z2;
                v1 = v4;
                v2 = v3;
                list0 = list1;
            }
            f0.endStructure(r0);
            return new OtablePopularPostsDTO(v1, z1, v2, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtablePopularPostsDTO)object0));
        }

        public final void serialize(J8.l l0, OtablePopularPostsDTO otablePopularPostsDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otablePopularPostsDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtablePopularPostsDTO.write$Self$app_prodRelease(otablePopularPostsDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtablePopularPostsDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtablePopularPostsDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final boolean hasMore;
    private final List posts;
    private final int totalCount;

    static {
        OtablePopularPostsDTO.Companion = new Companion(null);
        OtablePopularPostsDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(16);
        OtablePopularPostsDTO.$childSerializers = new l[]{null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, b0)};
    }

    public OtablePopularPostsDTO(int v, boolean z, int v1, List list0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.hasMore = z;
        this.totalCount = v1;
        this.posts = list0;
    }

    public OtablePopularPostsDTO(boolean z, int v, List list0) {
        A.checkNotNullParameter(list0, "posts");
        super();
        this.hasMore = z;
        this.totalCount = v;
        this.posts = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.PostForListDTO..serializer.INSTANCE);
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final int component2() {
        return this.totalCount;
    }

    public final List component3() {
        return this.posts;
    }

    public final OtablePopularPostsDTO copy(boolean z, int v, List list0) {
        A.checkNotNullParameter(list0, "posts");
        return new OtablePopularPostsDTO(z, v, list0);
    }

    public static OtablePopularPostsDTO copy$default(OtablePopularPostsDTO otablePopularPostsDTO0, boolean z, int v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            z = otablePopularPostsDTO0.hasMore;
        }
        if((v1 & 2) != 0) {
            v = otablePopularPostsDTO0.totalCount;
        }
        if((v1 & 4) != 0) {
            list0 = otablePopularPostsDTO0.posts;
        }
        return otablePopularPostsDTO0.copy(z, v, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtablePopularPostsDTO)) {
            return false;
        }
        if(this.hasMore != ((OtablePopularPostsDTO)object0).hasMore) {
            return false;
        }
        return this.totalCount == ((OtablePopularPostsDTO)object0).totalCount ? A.areEqual(this.posts, ((OtablePopularPostsDTO)object0).posts) : false;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List getPosts() {
        return this.posts;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        return this.posts.hashCode() + j0.c(this.totalCount, Boolean.hashCode(this.hasMore) * 0x1F, 0x1F);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtablePopularPostsModel toModel() {
        boolean z = this.hasMore;
        int v = this.totalCount;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.posts, 10));
        for(Object object0: this.posts) {
            arrayList0.add(((PostForListDTO)object0).toModel());
        }
        return new OtablePopularPostsModel(z, v, arrayList0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OtablePopularPostsDTO(hasMore=");
        stringBuilder0.append(this.hasMore);
        stringBuilder0.append(", totalCount=");
        stringBuilder0.append(this.totalCount);
        stringBuilder0.append(", posts=");
        return d.d(stringBuilder0, this.posts, ")");
    }

    public static final void write$Self$app_prodRelease(OtablePopularPostsDTO otablePopularPostsDTO0, h h0, r r0) {
        h0.encodeBooleanElement(r0, 0, otablePopularPostsDTO0.hasMore);
        h0.encodeIntElement(r0, 1, otablePopularPostsDTO0.totalCount);
        h0.encodeSerializableElement(r0, 2, ((kotlinx.serialization.h)OtablePopularPostsDTO.$childSerializers[2].getValue()), otablePopularPostsDTO0.posts);
    }
}

