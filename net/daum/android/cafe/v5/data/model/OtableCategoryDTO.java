package net.daum.android.cafe.v5.data.model;

import B.e;
import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.CategoryTypeModel;
import net.daum.android.cafe.v5.domain.model.OtableCategoryModel;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()B!\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nB7\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000EJ\b\u0010\u0015\u001A\u00020\u0002H\u0016J\t\u0010\u0016\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0006HÆ\u0003J\u000B\u0010\u0018\u001A\u0004\u0018\u00010\bHÆ\u0003J)\u0010\u0019\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\u0004HÖ\u0001J\t\u0010\u001F\u001A\u00020\u0006HÖ\u0001J%\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020\u00002\u0006\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&H\u0001¢\u0006\u0002\b\'R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableCategoryDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableCategoryModel;", "id", "", "name", "", "categoryType", "Lnet/daum/android/cafe/v5/data/model/CategoryTypeDTO;", "<init>", "(ILjava/lang/String;Lnet/daum/android/cafe/v5/data/model/CategoryTypeDTO;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Lnet/daum/android/cafe/v5/data/model/CategoryTypeDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getCategoryType", "()Lnet/daum/android/cafe/v5/data/model/CategoryTypeDTO;", "toModel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableCategoryDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableCategoryDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableCategoryDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableCategoryDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableCategoryDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableCategoryDTO", otableCategoryDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("id", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("categoryType", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(CategoryTypeDTO.Companion);
            return new b[]{S.INSTANCE, I0.INSTANCE, b0};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableCategoryDTO deserialize(j j0) {
            int v2;
            String s1;
            CategoryTypeDTO categoryTypeDTO0;
            int v1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                int v = f0.decodeIntElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                v1 = v;
                categoryTypeDTO0 = (CategoryTypeDTO)f0.decodeNullableSerializableElement(r0, 2, CategoryTypeDTO.Companion, null);
                s1 = s;
                v2 = 7;
            }
            else {
                int v3 = 0;
                String s2 = null;
                CategoryTypeDTO categoryTypeDTO1 = null;
                int v4 = 0;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v3 = f0.decodeIntElement(r0, 0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            s2 = f0.decodeStringElement(r0, 1);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            categoryTypeDTO1 = (CategoryTypeDTO)f0.decodeNullableSerializableElement(r0, 2, CategoryTypeDTO.Companion, categoryTypeDTO1);
                            v4 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                v2 = v4;
                s1 = s2;
                categoryTypeDTO0 = categoryTypeDTO1;
            }
            f0.endStructure(r0);
            return new OtableCategoryDTO(v2, v1, s1, categoryTypeDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableCategoryDTO)object0));
        }

        public final void serialize(l l0, OtableCategoryDTO otableCategoryDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableCategoryDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableCategoryDTO.write$Self$app_prodRelease(otableCategoryDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableCategoryDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableCategoryDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final CategoryTypeDTO categoryType;
    private final int id;
    private final String name;

    static {
        OtableCategoryDTO.Companion = new Companion(null);
    }

    public OtableCategoryDTO(int v, int v1, String s, CategoryTypeDTO categoryTypeDTO0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.id = v1;
        this.name = s;
        this.categoryType = categoryTypeDTO0;
    }

    public OtableCategoryDTO(int v, String s, CategoryTypeDTO categoryTypeDTO0) {
        A.checkNotNullParameter(s, "name");
        super();
        this.id = v;
        this.name = s;
        this.categoryType = categoryTypeDTO0;
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final CategoryTypeDTO component3() {
        return this.categoryType;
    }

    public final OtableCategoryDTO copy(int v, String s, CategoryTypeDTO categoryTypeDTO0) {
        A.checkNotNullParameter(s, "name");
        return new OtableCategoryDTO(v, s, categoryTypeDTO0);
    }

    public static OtableCategoryDTO copy$default(OtableCategoryDTO otableCategoryDTO0, int v, String s, CategoryTypeDTO categoryTypeDTO0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = otableCategoryDTO0.id;
        }
        if((v1 & 2) != 0) {
            s = otableCategoryDTO0.name;
        }
        if((v1 & 4) != 0) {
            categoryTypeDTO0 = otableCategoryDTO0.categoryType;
        }
        return otableCategoryDTO0.copy(v, s, categoryTypeDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableCategoryDTO)) {
            return false;
        }
        if(this.id != ((OtableCategoryDTO)object0).id) {
            return false;
        }
        return A.areEqual(this.name, ((OtableCategoryDTO)object0).name) ? this.categoryType == ((OtableCategoryDTO)object0).categoryType : false;
    }

    public final CategoryTypeDTO getCategoryType() {
        return this.categoryType;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    @Override
    public int hashCode() {
        int v = j0.e(this.id * 0x1F, 0x1F, this.name);
        return this.categoryType == null ? v : v + this.categoryType.hashCode();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableCategoryModel toModel() {
        return this.categoryType == null ? new OtableCategoryModel(this.id, this.name, null) : new OtableCategoryModel(this.id, this.name, ((CategoryTypeModel)this.categoryType.toModel()));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("OtableCategoryDTO(id=", this.id, ", name=", this.name, ", categoryType=");
        stringBuilder0.append(this.categoryType);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(OtableCategoryDTO otableCategoryDTO0, h h0, r r0) {
        h0.encodeIntElement(r0, 0, otableCategoryDTO0.id);
        h0.encodeStringElement(r0, 1, otableCategoryDTO0.name);
        h0.encodeNullableSerializableElement(r0, 2, CategoryTypeDTO.Companion, otableCategoryDTO0.categoryType);
    }
}

