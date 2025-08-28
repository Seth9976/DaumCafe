package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import androidx.compose.animation.j0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtableGrammarErrorModel;
import net.daum.android.cafe.v5.domain.model.OtableGrammarErrorTypeModel;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \'2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002&\'B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\b\u0010\u0014\u001A\u00020\u0002H\u0016J\t\u0010\u0015\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CHÖ\u0003J\t\u0010\u001D\u001A\u00020\u000BHÖ\u0001J\t\u0010\u001E\u001A\u00020\u0004HÖ\u0001J%\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\u00002\u0006\u0010\u0005\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableGrammarErrorModel;", "input", "", "output", "etype", "Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInput", "()Ljava/lang/String;", "getOutput", "getEtype", "()Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorTypeDTO;", "toModel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableGrammarErrorDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableGrammarErrorDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableGrammarErrorDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableGrammarErrorDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableGrammarErrorDTO", otableGrammarErrorDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("input", false);
            pluginGeneratedSerialDescriptor0.addElement("output", false);
            pluginGeneratedSerialDescriptor0.addElement("etype", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtableGrammarErrorDTO.$childSerializers;
            return new b[]{I0.INSTANCE, I0.INSTANCE, arr_l[2].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableGrammarErrorDTO deserialize(j j0) {
            String s4;
            int v;
            String s3;
            OtableGrammarErrorTypeDTO otableGrammarErrorTypeDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtableGrammarErrorDTO.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                String s1 = f0.decodeStringElement(r0, 0);
                String s2 = f0.decodeStringElement(r0, 1);
                otableGrammarErrorTypeDTO0 = (OtableGrammarErrorTypeDTO)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                s3 = s1;
                v = 7;
                s4 = s2;
            }
            else {
                int v1 = 0;
                String s5 = null;
                OtableGrammarErrorTypeDTO otableGrammarErrorTypeDTO1 = null;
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
                            s5 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            otableGrammarErrorTypeDTO1 = (OtableGrammarErrorTypeDTO)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), otableGrammarErrorTypeDTO1);
                            v1 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                s3 = s;
                s4 = s5;
                otableGrammarErrorTypeDTO0 = otableGrammarErrorTypeDTO1;
            }
            f0.endStructure(r0);
            return new OtableGrammarErrorDTO(v, s3, s4, otableGrammarErrorTypeDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtableGrammarErrorDTO)object0));
        }

        public final void serialize(J8.l l0, OtableGrammarErrorDTO otableGrammarErrorDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableGrammarErrorDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableGrammarErrorDTO.write$Self$app_prodRelease(otableGrammarErrorDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableGrammarErrorDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final OtableGrammarErrorTypeDTO etype;
    private final String input;
    private final String output;

    static {
        OtableGrammarErrorDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(12);
        OtableGrammarErrorDTO.$childSerializers = new l[]{null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, b0)};
    }

    public OtableGrammarErrorDTO(int v, String s, String s1, OtableGrammarErrorTypeDTO otableGrammarErrorTypeDTO0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.input = s;
        this.output = s1;
        this.etype = otableGrammarErrorTypeDTO0;
    }

    public OtableGrammarErrorDTO(String s, String s1, OtableGrammarErrorTypeDTO otableGrammarErrorTypeDTO0) {
        A.checkNotNullParameter(s, "input");
        A.checkNotNullParameter(s1, "output");
        A.checkNotNullParameter(otableGrammarErrorTypeDTO0, "etype");
        super();
        this.input = s;
        this.output = s1;
        this.etype = otableGrammarErrorTypeDTO0;
    }

    private static final b _childSerializers$_anonymous_() {
        return OtableGrammarErrorTypeDTO.Companion.serializer();
    }

    public final String component1() {
        return this.input;
    }

    public final String component2() {
        return this.output;
    }

    public final OtableGrammarErrorTypeDTO component3() {
        return this.etype;
    }

    public final OtableGrammarErrorDTO copy(String s, String s1, OtableGrammarErrorTypeDTO otableGrammarErrorTypeDTO0) {
        A.checkNotNullParameter(s, "input");
        A.checkNotNullParameter(s1, "output");
        A.checkNotNullParameter(otableGrammarErrorTypeDTO0, "etype");
        return new OtableGrammarErrorDTO(s, s1, otableGrammarErrorTypeDTO0);
    }

    public static OtableGrammarErrorDTO copy$default(OtableGrammarErrorDTO otableGrammarErrorDTO0, String s, String s1, OtableGrammarErrorTypeDTO otableGrammarErrorTypeDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            s = otableGrammarErrorDTO0.input;
        }
        if((v & 2) != 0) {
            s1 = otableGrammarErrorDTO0.output;
        }
        if((v & 4) != 0) {
            otableGrammarErrorTypeDTO0 = otableGrammarErrorDTO0.etype;
        }
        return otableGrammarErrorDTO0.copy(s, s1, otableGrammarErrorTypeDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableGrammarErrorDTO)) {
            return false;
        }
        if(!A.areEqual(this.input, ((OtableGrammarErrorDTO)object0).input)) {
            return false;
        }
        return A.areEqual(this.output, ((OtableGrammarErrorDTO)object0).output) ? this.etype == ((OtableGrammarErrorDTO)object0).etype : false;
    }

    public final OtableGrammarErrorTypeDTO getEtype() {
        return this.etype;
    }

    public final String getInput() {
        return this.input;
    }

    public final String getOutput() {
        return this.output;
    }

    @Override
    public int hashCode() {
        return this.etype.hashCode() + j0.e(this.input.hashCode() * 0x1F, 0x1F, this.output);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableGrammarErrorModel toModel() {
        OtableGrammarErrorTypeModel otableGrammarErrorTypeModel0 = (OtableGrammarErrorTypeModel)this.etype.toModel();
        return new OtableGrammarErrorModel(this.input, this.output, otableGrammarErrorTypeModel0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OtableGrammarErrorDTO(input=", this.input, ", output=", this.output, ", etype=");
        stringBuilder0.append(this.etype);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(OtableGrammarErrorDTO otableGrammarErrorDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, otableGrammarErrorDTO0.input);
        h0.encodeStringElement(r0, 1, otableGrammarErrorDTO0.output);
        h0.encodeSerializableElement(r0, 2, ((kotlinx.serialization.h)OtableGrammarErrorDTO.$childSerializers[2].getValue()), otableGrammarErrorDTO0.etype);
    }
}

