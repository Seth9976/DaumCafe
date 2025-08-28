package com.kakao.kandinsky.core.kdphoto;

import B.e;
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
import kotlinx.serialization.internal.F;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u000B\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B9\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0002\u00A2\u0006\u0004\b\b\u0010\tBC\b\u0011\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0002\u0012\b\u0010\r\u001A\u0004\u0018\u00010\f\u00A2\u0006\u0004\b\b\u0010\u000EJ(\u0010\u0017\u001A\u00020\u00142\u0006\u0010\u000F\u001A\u00020\u00002\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0012H\u00C1\u0001\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001A\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u0019J\u0010\u0010\u001B\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u0019J\u0010\u0010\u001C\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u0019J\u0010\u0010\u001D\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001D\u0010\u0019JB\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00022\b\b\u0002\u0010\u0007\u001A\u00020\u0002H\u00C6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010!\u001A\u00020 H\u00D6\u0001\u00A2\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001A\u00020\nH\u00D6\u0001\u00A2\u0006\u0004\b#\u0010$J\u001A\u0010\'\u001A\u00020&2\b\u0010%\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\b\'\u0010(R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010)\u001A\u0004\b*\u0010\u0019R\u0017\u0010\u0004\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010)\u001A\u0004\b+\u0010\u0019R\u0017\u0010\u0005\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010)\u001A\u0004\b,\u0010\u0019R\u0017\u0010\u0006\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010)\u001A\u0004\b-\u0010\u0019R\u0017\u0010\u0007\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010)\u001A\u0004\b.\u0010\u0019\u00A8\u00061"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Effect;", "", "", "brightness", "contrast", "saturation", "temperature", "vignette", "<init>", "(FFFFF)V", "", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(IFFFFFLkotlinx/serialization/internal/D0;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/Effect;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()F", "component2", "component3", "component4", "component5", "copy", "(FFFFF)Lcom/kakao/kandinsky/core/kdphoto/Effect;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getBrightness", "getContrast", "getSaturation", "getTemperature", "getVignette", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class Effect {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/Effect.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/Effect;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/Effect;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/Effect;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer effect$$serializer0 = new .serializer();
            .serializer.INSTANCE = effect$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.Effect", effect$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("brightness", true);
            pluginGeneratedSerialDescriptor0.addElement("contrast", true);
            pluginGeneratedSerialDescriptor0.addElement("saturation", true);
            pluginGeneratedSerialDescriptor0.addElement("temperature", true);
            pluginGeneratedSerialDescriptor0.addElement("vignette", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            return new b[]{F.INSTANCE, F.INSTANCE, F.INSTANCE, F.INSTANCE, F.INSTANCE};
        }

        public Effect deserialize(j j0) {
            int v;
            float f8;
            float f7;
            float f6;
            float f5;
            float f4;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                float f1 = f0.decodeFloatElement(r0, 0);
                float f2 = f0.decodeFloatElement(r0, 1);
                float f3 = f0.decodeFloatElement(r0, 2);
                f4 = f1;
                f5 = f0.decodeFloatElement(r0, 3);
                f6 = f0.decodeFloatElement(r0, 4);
                f7 = f3;
                f8 = f2;
                v = 0x1F;
            }
            else {
                float f9 = 0.0f;
                float f10 = 0.0f;
                float f11 = 0.0f;
                float f12 = 0.0f;
                float f13 = 0.0f;
                int v1 = 0;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            f9 = f0.decodeFloatElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            f13 = f0.decodeFloatElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            f12 = f0.decodeFloatElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            f10 = f0.decodeFloatElement(r0, 3);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            f11 = f0.decodeFloatElement(r0, 4);
                            v1 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                f4 = f9;
                f5 = f10;
                f6 = f11;
                f7 = f12;
                f8 = f13;
                v = v1;
            }
            f0.endStructure(r0);
            return new Effect(v, f4, f8, f7, f5, f6, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, Effect effect0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(effect0, "value");
            r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            Effect.write$Self$kdphoto_release(effect0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((Effect)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Effect$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Effect;", "serializer", "()Lkotlinx/serialization/b;", "default", "Lcom/kakao/kandinsky/core/kdphoto/Effect;", "getDefault", "()Lcom/kakao/kandinsky/core/kdphoto/Effect;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Effect getDefault() {
            return Effect.default;
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final float brightness;
    private final float contrast;
    private static final Effect default;
    private final float saturation;
    private final float temperature;
    private final float vignette;

    static {
        Effect.Companion = new Companion(null);
        Effect.default = new Effect(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null);
    }

    public Effect() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null);
    }

    public Effect(float f, float f1, float f2, float f3, float f4) {
        super();
        this.brightness = f;
        this.contrast = f1;
        this.saturation = f2;
        this.temperature = f3;
        this.vignette = f4;
    }

    public Effect(float f, float f1, float f2, float f3, float f4, int v, s s0) {
        this(((v & 1) == 0 ? f : 0.0f), ((v & 2) == 0 ? f1 : 0.0f), ((v & 4) == 0 ? f2 : 0.0f), ((v & 8) == 0 ? f3 : 0.0f), ((v & 16) == 0 ? f4 : 0.0f));
    }

    @f
    public Effect(int v, float f, float f1, float f2, float f3, float f4, D0 d00) {
        super();
        this.brightness = (v & 1) == 0 ? 0.0f : f;
        this.contrast = (v & 2) == 0 ? 0.0f : f1;
        this.saturation = (v & 4) == 0 ? 0.0f : f2;
        this.temperature = (v & 8) == 0 ? 0.0f : f3;
        if((v & 16) == 0) {
            this.vignette = 0.0f;
            return;
        }
        this.vignette = f4;
    }

    public final float component1() {
        return this.brightness;
    }

    public final float component2() {
        return this.contrast;
    }

    public final float component3() {
        return this.saturation;
    }

    public final float component4() {
        return this.temperature;
    }

    public final float component5() {
        return this.vignette;
    }

    public final Effect copy(float f, float f1, float f2, float f3, float f4) {
        return new Effect(f, f1, f2, f3, f4);
    }

    public static Effect copy$default(Effect effect0, float f, float f1, float f2, float f3, float f4, int v, Object object0) {
        if((v & 1) != 0) {
            f = effect0.brightness;
        }
        if((v & 2) != 0) {
            f1 = effect0.contrast;
        }
        if((v & 4) != 0) {
            f2 = effect0.saturation;
        }
        if((v & 8) != 0) {
            f3 = effect0.temperature;
        }
        if((v & 16) != 0) {
            f4 = effect0.vignette;
        }
        return effect0.copy(f, f1, f2, f3, f4);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Effect)) {
            return false;
        }
        if(Float.compare(this.brightness, ((Effect)object0).brightness) != 0) {
            return false;
        }
        if(Float.compare(this.contrast, ((Effect)object0).contrast) != 0) {
            return false;
        }
        if(Float.compare(this.saturation, ((Effect)object0).saturation) != 0) {
            return false;
        }
        return Float.compare(this.temperature, ((Effect)object0).temperature) == 0 ? Float.compare(this.vignette, ((Effect)object0).vignette) == 0 : false;
    }

    public final float getBrightness() {
        return this.brightness;
    }

    public final float getContrast() {
        return this.contrast;
    }

    public final float getSaturation() {
        return this.saturation;
    }

    public final float getTemperature() {
        return this.temperature;
    }

    public final float getVignette() {
        return this.vignette;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.vignette) + e.a(this.temperature, e.a(this.saturation, e.a(this.contrast, Float.hashCode(this.brightness) * 0x1F, 0x1F), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Effect(brightness=");
        stringBuilder0.append(this.brightness);
        stringBuilder0.append(", contrast=");
        stringBuilder0.append(this.contrast);
        stringBuilder0.append(", saturation=");
        stringBuilder0.append(this.saturation);
        stringBuilder0.append(", temperature=");
        stringBuilder0.append(this.temperature);
        stringBuilder0.append(", vignette=");
        return e.h(this.vignette, ")", stringBuilder0);
    }

    public static final void write$Self$kdphoto_release(Effect effect0, h h0, r r0) {
        if(h0.shouldEncodeElementDefault(r0, 0) || Float.compare(effect0.brightness, 0.0f) != 0) {
            h0.encodeFloatElement(r0, 0, effect0.brightness);
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || Float.compare(effect0.contrast, 0.0f) != 0) {
            h0.encodeFloatElement(r0, 1, effect0.contrast);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || Float.compare(effect0.saturation, 0.0f) != 0) {
            h0.encodeFloatElement(r0, 2, effect0.saturation);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || Float.compare(effect0.temperature, 0.0f) != 0) {
            h0.encodeFloatElement(r0, 3, effect0.temperature);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || Float.compare(effect0.vignette, 0.0f) != 0) {
            h0.encodeFloatElement(r0, 4, effect0.vignette);
        }
    }
}

