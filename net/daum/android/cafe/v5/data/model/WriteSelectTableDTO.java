package net.daum.android.cafe.v5.data.model;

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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.WriteSelectTableModel;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001E\u001FB%\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\t\u0010\u000FJ\b\u0010\u0015\u001A\u00020\u0002H\u0016J%\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0001¢\u0006\u0002\b\u001DR\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/data/model/WriteSelectTableDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/WriteSelectTableModel;", "places", "", "Lnet/daum/android/cafe/v5/data/model/WriteSelectTableItemInfoDTO;", "title", "", "parsedContent", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPlaces", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getParsedContent", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class WriteSelectTableDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/WriteSelectTableDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/WriteSelectTableDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer writeSelectTableDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = writeSelectTableDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.WriteSelectTableDTO", writeSelectTableDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("places", false);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("parsedContent", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{WriteSelectTableDTO.$childSerializers[0].getValue(), I0.INSTANCE, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final WriteSelectTableDTO deserialize(j j0) {
            int v;
            String s1;
            String s;
            List list1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = WriteSelectTableDTO.$childSerializers;
            List list0 = null;
            if(f0.decodeSequentially()) {
                list1 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                s = f0.decodeStringElement(r0, 1);
                s1 = f0.decodeStringElement(r0, 2);
                v = 7;
            }
            else {
                int v1 = 0;
                String s2 = null;
                String s3 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s2 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s3 = f0.decodeStringElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                list1 = list0;
                s = s2;
                s1 = s3;
            }
            f0.endStructure(r0);
            return new WriteSelectTableDTO(v, list1, s, s1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((WriteSelectTableDTO)object0));
        }

        public final void serialize(J8.l l0, WriteSelectTableDTO writeSelectTableDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(writeSelectTableDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            WriteSelectTableDTO.write$Self$app_prodRelease(writeSelectTableDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/WriteSelectTableDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/WriteSelectTableDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String parsedContent;
    private final List places;
    private final String title;

    static {
        WriteSelectTableDTO.Companion = new Companion(null);
        WriteSelectTableDTO.$stable = 8;
        d d0 = new d(17);
        WriteSelectTableDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, d0), null, null};
    }

    public WriteSelectTableDTO(int v, List list0, String s, String s1, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.places = list0;
        this.title = s;
        this.parsedContent = s1;
    }

    public WriteSelectTableDTO(List list0, String s, String s1) {
        A.checkNotNullParameter(list0, "places");
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "parsedContent");
        super();
        this.places = list0;
        this.title = s;
        this.parsedContent = s1;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.WriteSelectTableItemInfoDTO..serializer.INSTANCE);
    }

    public final String getParsedContent() {
        return this.parsedContent;
    }

    public final List getPlaces() {
        return this.places;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public WriteSelectTableModel toModel() {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.places, 10));
        for(Object object0: this.places) {
            arrayList0.add(((WriteSelectTableItemInfoDTO)object0).toModel());
        }
        return new WriteSelectTableModel(arrayList0, this.title, this.parsedContent);
    }

    public static final void write$Self$app_prodRelease(WriteSelectTableDTO writeSelectTableDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)WriteSelectTableDTO.$childSerializers[0].getValue()), writeSelectTableDTO0.places);
        h0.encodeStringElement(r0, 1, writeSelectTableDTO0.title);
        h0.encodeStringElement(r0, 2, writeSelectTableDTO0.parsedContent);
    }
}

