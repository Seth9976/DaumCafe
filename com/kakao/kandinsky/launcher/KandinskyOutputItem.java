package com.kakao.kandinsky.launcher;

import I8.a;
import J8.h;
import J8.j;
import J8.l;
import com.kakao.kandinsky.history.KPhotoKey;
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
import t7.o;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0002\b\u000B\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B+\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0011\u0012\u0006\u0010\n\u001A\u00020\u0006\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u000B¢\u0006\u0004\b\b\u0010\rJ(\u0010\u0016\u001A\u00020\u00132\u0006\u0010\u000E\u001A\u00020\u00002\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0012\u001A\u00020\u0011HÁ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001A\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001A\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001AJ\u0012\u0010\u001B\u001A\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001B\u0010\u001CJ4\u0010\u001D\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001D\u0010\u001EJ\u0010\u0010\u001F\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001F\u0010\u001AJ\u0010\u0010 \u001A\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010!J\u001A\u0010$\u001A\u00020#2\b\u0010\"\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001A\u0004\b\'\u0010\u0018R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001A\u0004\b)\u0010\u001AR\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001A\u0004\b+\u0010\u001C¨\u0006."}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyOutputItem;", "", "Lcom/kakao/kandinsky/history/KPhotoKey;", "key", "", "resultBitmap", "", "errorCode", "<init>", "(Lcom/kakao/kandinsky/history/KPhotoKey;Ljava/lang/String;Ljava/lang/Integer;)V", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(ILcom/kakao/kandinsky/history/KPhotoKey;Ljava/lang/String;Ljava/lang/Integer;Lkotlinx/serialization/internal/D0;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kandinsky_release", "(Lcom/kakao/kandinsky/launcher/KandinskyOutputItem;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()Lcom/kakao/kandinsky/history/KPhotoKey;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Integer;", "copy", "(Lcom/kakao/kandinsky/history/KPhotoKey;Ljava/lang/String;Ljava/lang/Integer;)Lcom/kakao/kandinsky/launcher/KandinskyOutputItem;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/history/KPhotoKey;", "getKey", "Ljava/lang/String;", "getResultBitmap", "Ljava/lang/Integer;", "getErrorCode", "Companion", "$serializer", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class KandinskyOutputItem {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/launcher/KandinskyOutputItem.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/launcher/KandinskyOutputItem;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/launcher/KandinskyOutputItem;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/launcher/KandinskyOutputItem;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer kandinskyOutputItem$$serializer0 = new .serializer();
            .serializer.INSTANCE = kandinskyOutputItem$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.launcher.KandinskyOutputItem", kandinskyOutputItem$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("key", true);
            pluginGeneratedSerialDescriptor0.addElement("resultBitmap", true);
            pluginGeneratedSerialDescriptor0.addElement("errorCode", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            return new b[]{a.getNullable(o.a), a.getNullable(I0.INSTANCE), a.getNullable(S.INSTANCE)};
        }

        public KandinskyOutputItem deserialize(j j0) {
            int v;
            String s1;
            Integer integer0;
            KPhotoKey kPhotoKey2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            KPhotoKey kPhotoKey0 = null;
            if(f0.decodeSequentially()) {
                KPhotoKey kPhotoKey1 = (KPhotoKey)f0.decodeNullableSerializableElement(r0, 0, o.a, null);
                String s = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, null);
                kPhotoKey2 = kPhotoKey1;
                integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 2, S.INSTANCE, null);
                s1 = s;
                v = 7;
            }
            else {
                int v1 = 0;
                String s2 = null;
                Integer integer1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            kPhotoKey0 = (KPhotoKey)f0.decodeNullableSerializableElement(r0, 0, o.a, kPhotoKey0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s2 = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, s2);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 2, S.INSTANCE, integer1);
                            v1 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                kPhotoKey2 = kPhotoKey0;
                s1 = s2;
                integer0 = integer1;
            }
            f0.endStructure(r0);
            return new KandinskyOutputItem(v, kPhotoKey2, s1, integer0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, KandinskyOutputItem kandinskyOutputItem0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(kandinskyOutputItem0, "value");
            r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            KandinskyOutputItem.write$Self$kandinsky_release(kandinskyOutputItem0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((KandinskyOutputItem)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001A\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyOutputItem$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/launcher/KandinskyOutputItem;", "serializer", "()Lkotlinx/serialization/b;", "", "BITMAP_GENERATE_FAILED_ERROR_CODE", "I", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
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

    public static final int $stable = 0;
    public static final int BITMAP_GENERATE_FAILED_ERROR_CODE = 500;
    public static final Companion Companion;
    private final Integer errorCode;
    private final KPhotoKey key;
    private final String resultBitmap;

    static {
        KandinskyOutputItem.Companion = new Companion(null);
    }

    public KandinskyOutputItem() {
        this(null, null, null, 7, null);
    }

    @f
    public KandinskyOutputItem(int v, KPhotoKey kPhotoKey0, String s, Integer integer0, D0 d00) {
        super();
        this.key = (v & 1) == 0 ? null : kPhotoKey0;
        this.resultBitmap = (v & 2) == 0 ? null : s;
        if((v & 4) == 0) {
            this.errorCode = null;
            return;
        }
        this.errorCode = integer0;
    }

    public KandinskyOutputItem(KPhotoKey kPhotoKey0, String s, Integer integer0) {
        super();
        this.key = kPhotoKey0;
        this.resultBitmap = s;
        this.errorCode = integer0;
    }

    public KandinskyOutputItem(KPhotoKey kPhotoKey0, String s, Integer integer0, int v, s s1) {
        if((v & 1) != 0) {
            kPhotoKey0 = null;
        }
        if((v & 2) != 0) {
            s = null;
        }
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(kPhotoKey0, s, integer0);
    }

    public final KPhotoKey component1() {
        return this.key;
    }

    public final String component2() {
        return this.resultBitmap;
    }

    public final Integer component3() {
        return this.errorCode;
    }

    public final KandinskyOutputItem copy(KPhotoKey kPhotoKey0, String s, Integer integer0) {
        return new KandinskyOutputItem(kPhotoKey0, s, integer0);
    }

    public static KandinskyOutputItem copy$default(KandinskyOutputItem kandinskyOutputItem0, KPhotoKey kPhotoKey0, String s, Integer integer0, int v, Object object0) {
        if((v & 1) != 0) {
            kPhotoKey0 = kandinskyOutputItem0.key;
        }
        if((v & 2) != 0) {
            s = kandinskyOutputItem0.resultBitmap;
        }
        if((v & 4) != 0) {
            integer0 = kandinskyOutputItem0.errorCode;
        }
        return kandinskyOutputItem0.copy(kPhotoKey0, s, integer0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof KandinskyOutputItem)) {
            return false;
        }
        if(!A.areEqual(this.key, ((KandinskyOutputItem)object0).key)) {
            return false;
        }
        return A.areEqual(this.resultBitmap, ((KandinskyOutputItem)object0).resultBitmap) ? A.areEqual(this.errorCode, ((KandinskyOutputItem)object0).errorCode) : false;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final KPhotoKey getKey() {
        return this.key;
    }

    public final String getResultBitmap() {
        return this.resultBitmap;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.key == null ? 0 : this.key.hashCode();
        int v2 = this.resultBitmap == null ? 0 : this.resultBitmap.hashCode();
        Integer integer0 = this.errorCode;
        if(integer0 != null) {
            v = integer0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "KandinskyOutputItem(key=" + this.key + ", resultBitmap=" + this.resultBitmap + ", errorCode=" + this.errorCode + ")";
    }

    public static final void write$Self$kandinsky_release(KandinskyOutputItem kandinskyOutputItem0, h h0, r r0) {
        if(h0.shouldEncodeElementDefault(r0, 0) || kandinskyOutputItem0.key != null) {
            h0.encodeNullableSerializableElement(r0, 0, o.a, kandinskyOutputItem0.key);
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || kandinskyOutputItem0.resultBitmap != null) {
            h0.encodeNullableSerializableElement(r0, 1, I0.INSTANCE, kandinskyOutputItem0.resultBitmap);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || kandinskyOutputItem0.errorCode != null) {
            h0.encodeNullableSerializableElement(r0, 2, S.INSTANCE, kandinskyOutputItem0.errorCode);
        }
    }
}

