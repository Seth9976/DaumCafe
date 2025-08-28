package net.daum.android.cafe.v5.data.model.home;

import J8.h;
import java.lang.annotation.Annotation;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import net.daum.android.cafe.v5.data.model.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u001A2\u00020\u0001:\u0001\u001AB\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0016\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000BJ\u001F\u0010\u0010\u001A\u00020\u00112\b\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0012J \u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u00002\u0006\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u0019H\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001B\u0080å\b\u0002\u0080å\b\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeItemType;", "", "type", "", "version", "", "<init>", "(Ljava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getVersion", "()I", "validate", "", "(Ljava/lang/String;Ljava/lang/Integer;)Z", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public abstract class HomeItemType {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeItemType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemType;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)HomeItemType.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    private static final l $cachedSerializer$delegate;
    public static final int $stable;
    public static final Companion Companion;
    private final String type;
    private final int version;

    static {
        HomeItemType.Companion = new Companion(null);
        d d0 = new d(26);
        HomeItemType.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, d0);
    }

    public HomeItemType(int v, String s, int v1, D0 d00) {
        super();
        this.type = s;
        this.version = v1;
    }

    public HomeItemType(String s, int v) {
        A.checkNotNullParameter(s, "type");
        super();
        this.type = s;
        this.version = v;
    }

    private static final b _init_$_anonymous_() {
        return new PolymorphicSerializer(G.getOrCreateKotlinClass(HomeItemType.class), new Annotation[0]);
    }

    public static b a() {
        return HomeItemType._init_$_anonymous_();
    }

    public final String getType() {
        return this.type;
    }

    public final int getVersion() {
        return this.version;
    }

    public final boolean validate(String s, Integer integer0) {
        return s != null && integer0 != null && A.areEqual(this.type, s) && this.version >= ((int)integer0);
    }

    public static final void write$Self(HomeItemType homeItemType0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, homeItemType0.type);
        h0.encodeIntElement(r0, 1, homeItemType0.version);
    }
}

