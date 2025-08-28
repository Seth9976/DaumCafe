package net.daum.android.cafe.v5.data.model.home;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import com.google.common.base.z;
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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryModel;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryTypeModel;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nB7\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\t\u0010\u000FJ\b\u0010\u0016\u001A\u00020\u0002H\u0016J\t\u0010\u0017\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001A\u00020\bHÆ\u0003J\'\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\fHÖ\u0001J\t\u0010 \u001A\u00020\u0006HÖ\u0001J%\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u00002\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeArticleCategoryDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryModel;", "id", "", "name", "", "type", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO;", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getType", "()Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO;", "toModel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeArticleCategoryDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeArticleCategoryDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeArticleCategoryDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeArticleCategoryDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeArticleCategoryDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeArticleCategoryDTO", homeArticleCategoryDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("id", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{d0.INSTANCE, I0.INSTANCE, HomeCategoryTypeDTO.Companion};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeArticleCategoryDTO deserialize(j j0) {
            long v2;
            int v1;
            HomeCategoryTypeDTO homeCategoryTypeDTO0;
            String s1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                s1 = f0.decodeStringElement(r0, 1);
                homeCategoryTypeDTO0 = (HomeCategoryTypeDTO)f0.decodeSerializableElement(r0, 2, HomeCategoryTypeDTO.Companion, null);
                v1 = 7;
                v2 = v;
            }
            else {
                int v3 = 0;
                long v4 = 0L;
                HomeCategoryTypeDTO homeCategoryTypeDTO1 = null;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v4 = f0.decodeLongElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            s = f0.decodeStringElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            homeCategoryTypeDTO1 = (HomeCategoryTypeDTO)f0.decodeSerializableElement(r0, 2, HomeCategoryTypeDTO.Companion, homeCategoryTypeDTO1);
                            v3 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                s1 = s;
                homeCategoryTypeDTO0 = homeCategoryTypeDTO1;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new HomeArticleCategoryDTO(v1, v2, s1, homeCategoryTypeDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeArticleCategoryDTO)object0));
        }

        public final void serialize(l l0, HomeArticleCategoryDTO homeArticleCategoryDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeArticleCategoryDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeArticleCategoryDTO.write$Self$app_prodRelease(homeArticleCategoryDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeArticleCategoryDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeArticleCategoryDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final long id;
    private final String name;
    private final HomeCategoryTypeDTO type;

    static {
        HomeArticleCategoryDTO.Companion = new Companion(null);
    }

    public HomeArticleCategoryDTO(int v, long v1, String s, HomeCategoryTypeDTO homeCategoryTypeDTO0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.id = v1;
        this.name = s;
        this.type = homeCategoryTypeDTO0;
    }

    public HomeArticleCategoryDTO(long v, String s, HomeCategoryTypeDTO homeCategoryTypeDTO0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(homeCategoryTypeDTO0, "type");
        super();
        this.id = v;
        this.name = s;
        this.type = homeCategoryTypeDTO0;
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final HomeCategoryTypeDTO component3() {
        return this.type;
    }

    public final HomeArticleCategoryDTO copy(long v, String s, HomeCategoryTypeDTO homeCategoryTypeDTO0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(homeCategoryTypeDTO0, "type");
        return new HomeArticleCategoryDTO(v, s, homeCategoryTypeDTO0);
    }

    public static HomeArticleCategoryDTO copy$default(HomeArticleCategoryDTO homeArticleCategoryDTO0, long v, String s, HomeCategoryTypeDTO homeCategoryTypeDTO0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = homeArticleCategoryDTO0.id;
        }
        if((v1 & 2) != 0) {
            s = homeArticleCategoryDTO0.name;
        }
        if((v1 & 4) != 0) {
            homeCategoryTypeDTO0 = homeArticleCategoryDTO0.type;
        }
        return homeArticleCategoryDTO0.copy(v, s, homeCategoryTypeDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeArticleCategoryDTO)) {
            return false;
        }
        if(this.id != ((HomeArticleCategoryDTO)object0).id) {
            return false;
        }
        return A.areEqual(this.name, ((HomeArticleCategoryDTO)object0).name) ? this.type == ((HomeArticleCategoryDTO)object0).type : false;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final HomeCategoryTypeDTO getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.type.hashCode() + j0.e(Long.hashCode(this.id) * 0x1F, 0x1F, this.name);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeCategoryModel toModel() {
        HomeCategoryTypeModel homeCategoryTypeModel0 = (HomeCategoryTypeModel)this.type.toModel();
        return new HomeCategoryModel(this.id, this.name, homeCategoryTypeModel0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("HomeArticleCategoryDTO(id=", this.id, ", name=", this.name);
        stringBuilder0.append(", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(HomeArticleCategoryDTO homeArticleCategoryDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, homeArticleCategoryDTO0.id);
        h0.encodeStringElement(r0, 1, homeArticleCategoryDTO0.name);
        h0.encodeSerializableElement(r0, 2, HomeCategoryTypeDTO.Companion, homeArticleCategoryDTO0.type);
    }
}

