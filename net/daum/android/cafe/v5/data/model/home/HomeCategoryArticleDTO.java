package net.daum.android.cafe.v5.data.model.home;

import J8.h;
import J8.j;
import J8.l;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryArticleModel;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryContentModel;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB/\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\b\u0010\u0012\u001A\u00020\u0002H\u0016J\t\u0010\u0013\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0006HÆ\u0003J\u001D\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\nHÖ\u0001J\t\u0010\u001B\u001A\u00020\u0004HÖ\u0001J%\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u00002\u0006\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryArticleDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryArticleModel;", "cafeName", "", "content", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryContentDTO;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryContentDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryContentDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCafeName", "()Ljava/lang/String;", "getContent", "()Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryContentDTO;", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeCategoryArticleDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeCategoryArticleDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryArticleDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeCategoryArticleDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeCategoryArticleDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeCategoryArticleDTO", homeCategoryArticleDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("cafeName", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, net.daum.android.cafe.v5.data.model.home.HomeCategoryContentDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeCategoryArticleDTO deserialize(j j0) {
            int v;
            HomeCategoryContentDTO homeCategoryContentDTO0;
            String s;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                s = f0.decodeStringElement(r0, 0);
                homeCategoryContentDTO0 = (HomeCategoryContentDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.home.HomeCategoryContentDTO..serializer.INSTANCE, null);
                v = 3;
            }
            else {
                int v1 = 0;
                s = null;
                HomeCategoryContentDTO homeCategoryContentDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            s = f0.decodeStringElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            homeCategoryContentDTO1 = (HomeCategoryContentDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.home.HomeCategoryContentDTO..serializer.INSTANCE, homeCategoryContentDTO1);
                            v1 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                homeCategoryContentDTO0 = homeCategoryContentDTO1;
                v = v1;
            }
            f0.endStructure(r0);
            return new HomeCategoryArticleDTO(v, s, homeCategoryContentDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeCategoryArticleDTO)object0));
        }

        public final void serialize(l l0, HomeCategoryArticleDTO homeCategoryArticleDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeCategoryArticleDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeCategoryArticleDTO.write$Self$app_prodRelease(homeCategoryArticleDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryArticleDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryArticleDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    public static final int $stable;
    public static final Companion Companion;
    private final String cafeName;
    private final HomeCategoryContentDTO content;

    static {
        HomeCategoryArticleDTO.Companion = new Companion(null);
    }

    public HomeCategoryArticleDTO(int v, String s, HomeCategoryContentDTO homeCategoryContentDTO0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.cafeName = s;
        this.content = homeCategoryContentDTO0;
    }

    public HomeCategoryArticleDTO(String s, HomeCategoryContentDTO homeCategoryContentDTO0) {
        A.checkNotNullParameter(s, "cafeName");
        A.checkNotNullParameter(homeCategoryContentDTO0, "content");
        super();
        this.cafeName = s;
        this.content = homeCategoryContentDTO0;
    }

    public final String component1() {
        return this.cafeName;
    }

    public final HomeCategoryContentDTO component2() {
        return this.content;
    }

    public final HomeCategoryArticleDTO copy(String s, HomeCategoryContentDTO homeCategoryContentDTO0) {
        A.checkNotNullParameter(s, "cafeName");
        A.checkNotNullParameter(homeCategoryContentDTO0, "content");
        return new HomeCategoryArticleDTO(s, homeCategoryContentDTO0);
    }

    public static HomeCategoryArticleDTO copy$default(HomeCategoryArticleDTO homeCategoryArticleDTO0, String s, HomeCategoryContentDTO homeCategoryContentDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeCategoryArticleDTO0.cafeName;
        }
        if((v & 2) != 0) {
            homeCategoryContentDTO0 = homeCategoryArticleDTO0.content;
        }
        return homeCategoryArticleDTO0.copy(s, homeCategoryContentDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeCategoryArticleDTO)) {
            return false;
        }
        return A.areEqual(this.cafeName, ((HomeCategoryArticleDTO)object0).cafeName) ? A.areEqual(this.content, ((HomeCategoryArticleDTO)object0).content) : false;
    }

    public final String getCafeName() {
        return this.cafeName;
    }

    public final HomeCategoryContentDTO getContent() {
        return this.content;
    }

    @Override
    public int hashCode() {
        return this.content.hashCode() + this.cafeName.hashCode() * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeCategoryArticleModel toModel() {
        HomeCategoryContentModel homeCategoryContentModel0 = this.content.toModel();
        return new HomeCategoryArticleModel(this.cafeName, homeCategoryContentModel0);
    }

    @Override
    public String toString() {
        return "HomeCategoryArticleDTO(cafeName=" + this.cafeName + ", content=" + this.content + ")";
    }

    public static final void write$Self$app_prodRelease(HomeCategoryArticleDTO homeCategoryArticleDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, homeCategoryArticleDTO0.cafeName);
        h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.home.HomeCategoryContentDTO..serializer.INSTANCE, homeCategoryArticleDTO0.content);
    }
}

