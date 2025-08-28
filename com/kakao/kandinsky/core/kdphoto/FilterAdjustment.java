package com.kakao.kandinsky.core.kdphoto;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import java.util.Map;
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
import kotlinx.serialization.internal.X;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0002\b\n\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B+\u0012\u0012\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0007\u0010\bBE\b\u0011\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0014\u0010\u0004\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\u0004\b\u0007\u0010\rJ(\u0010\u0016\u001A\u00020\u00132\u0006\u0010\u000E\u001A\u00020\u00002\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0012\u001A\u00020\u0011H\u00C1\u0001\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u001C\u0010\u0017\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u001AJ:\u0010\u001C\u001A\u00020\u00002\u0014\b\u0002\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0003H\u00C6\u0001\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0010\u0010\u001E\u001A\u00020\u0003H\u00D6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001AJ\u0010\u0010\u001F\u001A\u00020\tH\u00D6\u0001\u00A2\u0006\u0004\b\u001F\u0010 J\u001A\u0010#\u001A\u00020\"2\b\u0010!\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\b#\u0010$R#\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010%\u001A\u0004\b&\u0010\u0018R\u0017\u0010\u0005\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010\'\u001A\u0004\b(\u0010\u001AR\u0017\u0010\u0006\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010\'\u001A\u0004\b)\u0010\u001A\u00A8\u0006,"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/FilterAdjustment;", "", "", "", "params", "adjustmentId", "module", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(ILjava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/D0;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/FilterAdjustment;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()Ljava/util/Map;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/kandinsky/core/kdphoto/FilterAdjustment;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getParams", "Ljava/lang/String;", "getAdjustmentId", "getModule", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class FilterAdjustment {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/FilterAdjustment.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/FilterAdjustment;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/FilterAdjustment;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/FilterAdjustment;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer filterAdjustment$$serializer0 = new .serializer();
            .serializer.INSTANCE = filterAdjustment$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.FilterAdjustment", filterAdjustment$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("params", false);
            pluginGeneratedSerialDescriptor0.addElement("adjustmentId", false);
            pluginGeneratedSerialDescriptor0.addElement("module", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            return new b[]{FilterAdjustment.$childSerializers[0], I0.INSTANCE, I0.INSTANCE};
        }

        public FilterAdjustment deserialize(j j0) {
            int v;
            String s1;
            String s;
            Map map1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            b[] arr_b = FilterAdjustment.$childSerializers;
            Map map0 = null;
            if(f0.decodeSequentially()) {
                map1 = (Map)f0.decodeSerializableElement(r0, 0, arr_b[0], null);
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
                            map0 = (Map)f0.decodeSerializableElement(r0, 0, arr_b[0], map0);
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
                map1 = map0;
                s = s2;
                s1 = s3;
            }
            f0.endStructure(r0);
            return new FilterAdjustment(v, map1, s, s1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, FilterAdjustment filterAdjustment0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(filterAdjustment0, "value");
            r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            FilterAdjustment.write$Self$kdphoto_release(filterAdjustment0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((FilterAdjustment)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/FilterAdjustment$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/FilterAdjustment;", "serializer", "()Lkotlinx/serialization/b;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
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
    private final String adjustmentId;
    private final String module;
    private final Map params;

    static {
        FilterAdjustment.Companion = new Companion(null);
        FilterAdjustment.$stable = 8;
        FilterAdjustment.$childSerializers = new b[]{new X(I0.INSTANCE, I0.INSTANCE), null, null};
    }

    @f
    public FilterAdjustment(int v, Map map0, String s, String s1, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.params = map0;
        this.adjustmentId = s;
        this.module = s1;
    }

    public FilterAdjustment(Map map0, String s, String s1) {
        A.checkNotNullParameter(map0, "params");
        A.checkNotNullParameter(s, "adjustmentId");
        A.checkNotNullParameter(s1, "module");
        super();
        this.params = map0;
        this.adjustmentId = s;
        this.module = s1;
    }

    public final Map component1() {
        return this.params;
    }

    public final String component2() {
        return this.adjustmentId;
    }

    public final String component3() {
        return this.module;
    }

    public final FilterAdjustment copy(Map map0, String s, String s1) {
        A.checkNotNullParameter(map0, "params");
        A.checkNotNullParameter(s, "adjustmentId");
        A.checkNotNullParameter(s1, "module");
        return new FilterAdjustment(map0, s, s1);
    }

    public static FilterAdjustment copy$default(FilterAdjustment filterAdjustment0, Map map0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            map0 = filterAdjustment0.params;
        }
        if((v & 2) != 0) {
            s = filterAdjustment0.adjustmentId;
        }
        if((v & 4) != 0) {
            s1 = filterAdjustment0.module;
        }
        return filterAdjustment0.copy(map0, s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FilterAdjustment)) {
            return false;
        }
        if(!A.areEqual(this.params, ((FilterAdjustment)object0).params)) {
            return false;
        }
        return A.areEqual(this.adjustmentId, ((FilterAdjustment)object0).adjustmentId) ? A.areEqual(this.module, ((FilterAdjustment)object0).module) : false;
    }

    public final String getAdjustmentId() {
        return this.adjustmentId;
    }

    public final String getModule() {
        return this.module;
    }

    public final Map getParams() {
        return this.params;
    }

    @Override
    public int hashCode() {
        return this.module.hashCode() + j0.e(this.params.hashCode() * 0x1F, 0x1F, this.adjustmentId);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("FilterAdjustment(params=");
        stringBuilder0.append(this.params);
        stringBuilder0.append(", adjustmentId=");
        stringBuilder0.append(this.adjustmentId);
        stringBuilder0.append(", module=");
        return j0.r(stringBuilder0, this.module, ")");
    }

    public static final void write$Self$kdphoto_release(FilterAdjustment filterAdjustment0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, FilterAdjustment.$childSerializers[0], filterAdjustment0.params);
        h0.encodeStringElement(r0, 1, filterAdjustment0.adjustmentId);
        h0.encodeStringElement(r0, 2, filterAdjustment0.module);
    }
}

