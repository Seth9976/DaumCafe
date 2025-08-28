package com.kakao.kandinsky.launcher;

import I8.a;
import J8.h;
import J8.j;
import J8.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.G0;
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
import kotlinx.serialization.internal.X;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002$#B\u001F\u0012\u0016\b\u0002\u0010\u0005\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B3\b\u0011\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0016\u0010\u0005\u001A\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0002\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ(\u0010\u0014\u001A\u00020\u00112\u0006\u0010\r\u001A\u00020\u00002\u0006\u0010\u0005\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u000FHÁ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001E\u0010\u0015\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0017\u001A\u00020\u00002\u0016\b\u0002\u0010\u0005\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\bHÖ\u0001¢\u0006\u0004\b\u001B\u0010\u001CJ\u001A\u0010\u001F\u001A\u00020\u001E2\b\u0010\u001D\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001F\u0010 R%\u0010\u0005\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001A\u0004\b\"\u0010\u0016¨\u0006%"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyOutput;", "", "", "", "Lcom/kakao/kandinsky/launcher/KandinskyOutputItem;", "output", "<init>", "(Ljava/util/Map;)V", "", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(ILjava/util/Map;Lkotlinx/serialization/internal/D0;)V", "self", "LJ8/h;", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kandinsky_release", "(Lcom/kakao/kandinsky/launcher/KandinskyOutput;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()Ljava/util/Map;", "copy", "(Ljava/util/Map;)Lcom/kakao/kandinsky/launcher/KandinskyOutput;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getOutput", "Companion", "$serializer", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class KandinskyOutput {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/launcher/KandinskyOutput.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/launcher/KandinskyOutput;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/launcher/KandinskyOutput;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/launcher/KandinskyOutput;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer kandinskyOutput$$serializer0 = new .serializer();
            .serializer.INSTANCE = kandinskyOutput$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.launcher.KandinskyOutput", kandinskyOutput$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("output", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            return new b[]{KandinskyOutput.$childSerializers[0]};
        }

        public KandinskyOutput deserialize(j j0) {
            Map map0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            b[] arr_b = KandinskyOutput.$childSerializers;
            int v = 1;
            if(f0.decodeSequentially()) {
                map0 = (Map)f0.decodeSerializableElement(r0, 0, arr_b[0], null);
            }
            else {
                int v1 = 0;
                Map map1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            map1 = (Map)f0.decodeSerializableElement(r0, 0, arr_b[0], map1);
                            v1 = 1;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                map0 = map1;
                v = v1;
            }
            f0.endStructure(r0);
            return new KandinskyOutput(v, map0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, KandinskyOutput kandinskyOutput0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(kandinskyOutput0, "value");
            r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            KandinskyOutput.write$Self$kandinsky_release(kandinskyOutput0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((KandinskyOutput)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyOutput$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/launcher/KandinskyOutput;", "serializer", "()Lkotlinx/serialization/b;", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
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

    private static final b[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final Map output;

    static {
        KandinskyOutput.Companion = new Companion(null);
        KandinskyOutput.$stable = 8;
        b b0 = a.getNullable(com.kakao.kandinsky.launcher.KandinskyOutputItem..serializer.INSTANCE);
        KandinskyOutput.$childSerializers = new b[]{new X(I0.INSTANCE, b0)};
    }

    public KandinskyOutput() {
        this(null, 1, null);
    }

    @f
    public KandinskyOutput(int v, Map map0, D0 d00) {
        super();
        if((v & 1) == 0) {
            this.output = G0.emptyMap();
            return;
        }
        this.output = map0;
    }

    public KandinskyOutput(Map map0) {
        A.checkNotNullParameter(map0, "output");
        super();
        this.output = map0;
    }

    public KandinskyOutput(Map map0, int v, s s0) {
        if((v & 1) != 0) {
            map0 = G0.emptyMap();
        }
        this(map0);
    }

    public final Map component1() {
        return this.output;
    }

    public final KandinskyOutput copy(Map map0) {
        A.checkNotNullParameter(map0, "output");
        return new KandinskyOutput(map0);
    }

    public static KandinskyOutput copy$default(KandinskyOutput kandinskyOutput0, Map map0, int v, Object object0) {
        if((v & 1) != 0) {
            map0 = kandinskyOutput0.output;
        }
        return kandinskyOutput0.copy(map0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof KandinskyOutput ? A.areEqual(this.output, ((KandinskyOutput)object0).output) : false;
    }

    public final Map getOutput() {
        return this.output;
    }

    @Override
    public int hashCode() {
        return this.output.hashCode();
    }

    @Override
    public String toString() {
        return "KandinskyOutput(output=" + this.output + ")";
    }

    public static final void write$Self$kandinsky_release(KandinskyOutput kandinskyOutput0, h h0, r r0) {
        b[] arr_b = KandinskyOutput.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0)) {
            h0.encodeSerializableElement(r0, 0, arr_b[0], kandinskyOutput0.output);
        }
        else {
            Map map0 = G0.emptyMap();
            if(!A.areEqual(kandinskyOutput0.output, map0)) {
                h0.encodeSerializableElement(r0, 0, arr_b[0], kandinskyOutput0.output);
            }
        }
    }
}

