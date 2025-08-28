package com.kakao.kandinsky.core.kdphoto;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.collections.f0;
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
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0002\b\f\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B%\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u00A2\u0006\u0004\b\b\u0010\tB?\b\u0011\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0002\u0012\u000E\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\r\u001A\u0004\u0018\u00010\f\u00A2\u0006\u0004\b\b\u0010\u000EJ(\u0010\u0017\u001A\u00020\u00142\u0006\u0010\u000F\u001A\u00020\u00002\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0012H\u00C1\u0001\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001A\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u0019J\u0016\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u001CJ4\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00C6\u0001\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0010\u0010\u001F\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u001F\u0010\u0019J\u0010\u0010 \u001A\u00020\nH\u00D6\u0001\u00A2\u0006\u0004\b \u0010!J\u001A\u0010$\u001A\u00020#2\b\u0010\"\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010&\u001A\u0004\b\'\u0010\u0019R\u0017\u0010\u0004\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010&\u001A\u0004\b(\u0010\u0019R\u001D\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010)\u001A\u0004\b*\u0010\u001CR\u0011\u0010+\u001A\u00020#8F\u00A2\u0006\u0006\u001A\u0004\b+\u0010,\u00A8\u0006/"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Filter;", "", "", "alias", "filterId", "", "Lcom/kakao/kandinsky/core/kdphoto/FilterAdjustment;", "adjustments", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/D0;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/Filter;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/kakao/kandinsky/core/kdphoto/Filter;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAlias", "getFilterId", "Ljava/util/List;", "getAdjustments", "isOriginalFilter", "()Z", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class Filter {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/Filter.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/Filter;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/Filter;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer filter$$serializer0 = new .serializer();
            .serializer.INSTANCE = filter$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.Filter", filter$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("alias", false);
            pluginGeneratedSerialDescriptor0.addElement("filterId", false);
            pluginGeneratedSerialDescriptor0.addElement("adjustments", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            b b0 = Filter.$childSerializers[2];
            return new b[]{I0.INSTANCE, I0.INSTANCE, b0};
        }

        public Filter deserialize(j j0) {
            String s4;
            int v;
            String s3;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            b[] arr_b = Filter.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                String s1 = f0.decodeStringElement(r0, 0);
                String s2 = f0.decodeStringElement(r0, 1);
                list0 = (List)f0.decodeSerializableElement(r0, 2, arr_b[2], null);
                s3 = s1;
                v = 7;
                s4 = s2;
            }
            else {
                int v1 = 0;
                String s5 = null;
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
                            list1 = (List)f0.decodeSerializableElement(r0, 2, arr_b[2], list1);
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
                list0 = list1;
            }
            f0.endStructure(r0);
            return new Filter(v, s3, s4, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, Filter filter0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(filter0, "value");
            r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            Filter.write$Self$kdphoto_release(filter0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((Filter)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\n\u0010\u000BR\u0014\u0010\r\u001A\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Filter$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "serializer", "()Lkotlinx/serialization/b;", "default", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "getDefault", "()Lcom/kakao/kandinsky/core/kdphoto/Filter;", "", "ORIGINAL_FILTER_ID", "Ljava/lang/String;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Filter getDefault() {
            return Filter.default;
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final b[] $childSerializers = null;
    public static final int $stable = 0;
    public static final Companion Companion = null;
    private static final String ORIGINAL_FILTER_ID = "original";
    private final List adjustments;
    private final String alias;
    private static final Filter default;
    private final String filterId;

    static {
        Filter.Companion = new Companion(null);
        Filter.$childSerializers = new b[]{null, null, new kotlinx.serialization.internal.f(com.kakao.kandinsky.core.kdphoto.FilterAdjustment..serializer.INSTANCE)};
        Filter.default = new Filter("원본", "original", f0.listOf(new FilterAdjustment(G0.emptyMap(), "1", "basic")));
    }

    @f
    public Filter(int v, String s, String s1, List list0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.alias = s;
        this.filterId = s1;
        this.adjustments = list0;
    }

    public Filter(String s, String s1, List list0) {
        A.checkNotNullParameter(s, "alias");
        A.checkNotNullParameter(s1, "filterId");
        A.checkNotNullParameter(list0, "adjustments");
        super();
        this.alias = s;
        this.filterId = s1;
        this.adjustments = list0;
    }

    public final String component1() {
        return this.alias;
    }

    public final String component2() {
        return this.filterId;
    }

    public final List component3() {
        return this.adjustments;
    }

    public final Filter copy(String s, String s1, List list0) {
        A.checkNotNullParameter(s, "alias");
        A.checkNotNullParameter(s1, "filterId");
        A.checkNotNullParameter(list0, "adjustments");
        return new Filter(s, s1, list0);
    }

    public static Filter copy$default(Filter filter0, String s, String s1, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = filter0.alias;
        }
        if((v & 2) != 0) {
            s1 = filter0.filterId;
        }
        if((v & 4) != 0) {
            list0 = filter0.adjustments;
        }
        return filter0.copy(s, s1, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Filter)) {
            return false;
        }
        if(!A.areEqual(this.alias, ((Filter)object0).alias)) {
            return false;
        }
        return A.areEqual(this.filterId, ((Filter)object0).filterId) ? A.areEqual(this.adjustments, ((Filter)object0).adjustments) : false;
    }

    public final List getAdjustments() {
        return this.adjustments;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getFilterId() {
        return this.filterId;
    }

    @Override
    public int hashCode() {
        return this.adjustments.hashCode() + j0.e(this.alias.hashCode() * 0x1F, 0x1F, this.filterId);
    }

    public final boolean isOriginalFilter() {
        return A.areEqual(this.filterId, "original");
    }

    @Override
    public String toString() {
        return d.d(a.w("Filter(alias=", this.alias, ", filterId=", this.filterId, ", adjustments="), this.adjustments, ")");
    }

    public static final void write$Self$kdphoto_release(Filter filter0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, filter0.alias);
        h0.encodeStringElement(r0, 1, filter0.filterId);
        h0.encodeSerializableElement(r0, 2, Filter.$childSerializers[2], filter0.adjustments);
    }
}

