package net.daum.android.cafe.v5.data.model.request;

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
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.domain.model.request.OtableGrammarCheckRequestModel;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001C2\u00020\u0001:\u0002\u001C\u001DB\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001J%\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u00002\u0006\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u001AH\u0001¢\u0006\u0002\b\u001BR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/OtableGrammarCheckRequestDTO;", "", "query", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getQuery", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableGrammarCheckRequestDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/OtableGrammarCheckRequestDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/OtableGrammarCheckRequestDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableGrammarCheckRequestDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableGrammarCheckRequestDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.OtableGrammarCheckRequestDTO", otableGrammarCheckRequestDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("query", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableGrammarCheckRequestDTO deserialize(j j0) {
            String s;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                s = f0.decodeStringElement(r0, 0);
            }
            else {
                int v1 = 0;
                s = null;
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
                            v1 = 1;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
            }
            f0.endStructure(r0);
            return new OtableGrammarCheckRequestDTO(v, s, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableGrammarCheckRequestDTO)object0));
        }

        public final void serialize(l l0, OtableGrammarCheckRequestDTO otableGrammarCheckRequestDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableGrammarCheckRequestDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableGrammarCheckRequestDTO.write$Self$app_prodRelease(otableGrammarCheckRequestDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00030\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/OtableGrammarCheckRequestDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/request/OtableGrammarCheckRequestModel;", "Lnet/daum/android/cafe/v5/data/model/request/OtableGrammarCheckRequestDTO;", "<init>", "()V", "from", "requestModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(net.daum.android.cafe.v5.domain.base.b b0) {
            return this.from(((OtableGrammarCheckRequestModel)b0));
        }

        public OtableGrammarCheckRequestDTO from(OtableGrammarCheckRequestModel otableGrammarCheckRequestModel0) {
            A.checkNotNullParameter(otableGrammarCheckRequestModel0, "requestModel");
            return new OtableGrammarCheckRequestDTO(otableGrammarCheckRequestModel0.getQuery());
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String query;

    static {
        OtableGrammarCheckRequestDTO.Companion = new Companion(null);
    }

    public OtableGrammarCheckRequestDTO(int v, String s, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.query = s;
    }

    public OtableGrammarCheckRequestDTO(String s) {
        A.checkNotNullParameter(s, "query");
        super();
        this.query = s;
    }

    public final String component1() {
        return this.query;
    }

    public final OtableGrammarCheckRequestDTO copy(String s) {
        A.checkNotNullParameter(s, "query");
        return new OtableGrammarCheckRequestDTO(s);
    }

    public static OtableGrammarCheckRequestDTO copy$default(OtableGrammarCheckRequestDTO otableGrammarCheckRequestDTO0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = otableGrammarCheckRequestDTO0.query;
        }
        return otableGrammarCheckRequestDTO0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OtableGrammarCheckRequestDTO ? A.areEqual(this.query, ((OtableGrammarCheckRequestDTO)object0).query) : false;
    }

    public final String getQuery() {
        return this.query;
    }

    @Override
    public int hashCode() {
        return this.query.hashCode();
    }

    @Override
    public String toString() {
        return "OtableGrammarCheckRequestDTO(query=" + this.query + ")";
    }

    public static final void write$Self$app_prodRelease(OtableGrammarCheckRequestDTO otableGrammarCheckRequestDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, otableGrammarCheckRequestDTO0.query);
    }
}

