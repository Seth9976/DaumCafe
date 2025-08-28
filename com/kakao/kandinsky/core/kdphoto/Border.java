package com.kakao.kandinsky.core.kdphoto;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000F\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;:B_\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001A\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001A\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001A\u00020\u0002\u0012\b\b\u0001\u0010\b\u001A\u00020\u0002\u0012\b\b\u0001\u0010\t\u001A\u00020\u0002\u0012\b\b\u0001\u0010\n\u001A\u00020\u0002\u0012\b\b\u0001\u0010\u000B\u001A\u00020\u0002\u00A2\u0006\u0004\b\f\u0010\rBc\b\u0011\u0012\u0006\u0010\u000E\u001A\u00020\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0002\u0012\u0006\u0010\b\u001A\u00020\u0002\u0012\u0006\u0010\t\u001A\u00020\u0002\u0012\u0006\u0010\n\u001A\u00020\u0002\u0012\u0006\u0010\u000B\u001A\u00020\u0002\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\f\u0010\u0011J(\u0010\u001A\u001A\u00020\u00172\u0006\u0010\u0012\u001A\u00020\u00002\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0016\u001A\u00020\u0015H\u00C1\u0001\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001B\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0010\u0010\u001D\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001D\u0010\u001CJ\u0010\u0010\u001E\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001CJ\u0010\u0010\u001F\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001F\u0010\u001CJ\u0010\u0010 \u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b \u0010\u001CJ\u0010\u0010!\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b!\u0010\u001CJ\u0010\u0010\"\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010\u001CJ\u0010\u0010#\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b#\u0010\u001CJ\u0010\u0010$\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b$\u0010\u001CJj\u0010%\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0003\u0010\u0004\u001A\u00020\u00022\b\b\u0003\u0010\u0005\u001A\u00020\u00022\b\b\u0003\u0010\u0006\u001A\u00020\u00022\b\b\u0003\u0010\u0007\u001A\u00020\u00022\b\b\u0003\u0010\b\u001A\u00020\u00022\b\b\u0003\u0010\t\u001A\u00020\u00022\b\b\u0003\u0010\n\u001A\u00020\u00022\b\b\u0003\u0010\u000B\u001A\u00020\u0002H\u00C6\u0001\u00A2\u0006\u0004\b%\u0010&J\u0010\u0010(\u001A\u00020\'H\u00D6\u0001\u00A2\u0006\u0004\b(\u0010)J\u0010\u0010*\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b*\u0010\u001CJ\u001A\u0010.\u001A\u00020-2\b\u0010,\u001A\u0004\u0018\u00010+H\u00D6\u0003\u00A2\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u00100\u001A\u0004\b1\u0010\u001CR\u0017\u0010\u0004\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u00100\u001A\u0004\b2\u0010\u001CR\u0017\u0010\u0005\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0005\u00100\u001A\u0004\b3\u0010\u001CR\u0017\u0010\u0006\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0006\u00100\u001A\u0004\b4\u0010\u001CR\u0017\u0010\u0007\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0007\u00100\u001A\u0004\b5\u0010\u001CR\u0017\u0010\b\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\b\u00100\u001A\u0004\b6\u0010\u001CR\u0017\u0010\t\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\t\u00100\u001A\u0004\b7\u0010\u001CR\u0017\u0010\n\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\n\u00100\u001A\u0004\b8\u0010\u001CR\u0017\u0010\u000B\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u000B\u00100\u001A\u0004\b9\u0010\u001C\u00A8\u0006<"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Border;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Relative;", "", "index", "iconLeftTop", "iconTop", "iconRightTop", "iconLeft", "iconRight", "iconLeftBottom", "iconBottom", "iconRightBottom", "<init>", "(IIIIIIIII)V", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(IIIIIIIIIILkotlinx/serialization/internal/D0;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/Border;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()I", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIIIIIIII)Lcom/kakao/kandinsky/core/kdphoto/Border;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getIndex", "getIconLeftTop", "getIconTop", "getIconRightTop", "getIconLeft", "getIconRight", "getIconLeftBottom", "getIconBottom", "getIconRightBottom", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class Border implements Relative {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/Border.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/Border;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/Border;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/Border;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer border$$serializer0 = new .serializer();
            .serializer.INSTANCE = border$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.Border", border$$serializer0, 9);
            pluginGeneratedSerialDescriptor0.addElement("index", false);
            pluginGeneratedSerialDescriptor0.addElement("iconLeftTop", false);
            pluginGeneratedSerialDescriptor0.addElement("iconTop", false);
            pluginGeneratedSerialDescriptor0.addElement("iconRightTop", false);
            pluginGeneratedSerialDescriptor0.addElement("iconLeft", false);
            pluginGeneratedSerialDescriptor0.addElement("iconRight", false);
            pluginGeneratedSerialDescriptor0.addElement("iconLeftBottom", false);
            pluginGeneratedSerialDescriptor0.addElement("iconBottom", false);
            pluginGeneratedSerialDescriptor0.addElement("iconRightBottom", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            return new b[]{S.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE, S.INSTANCE};
        }

        public Border deserialize(j j0) {
            int v17;
            int v16;
            int v15;
            int v14;
            int v13;
            int v12;
            int v11;
            int v10;
            int v9;
            int v8;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            int v = 0;
            if(f0.decodeSequentially()) {
                int v1 = f0.decodeIntElement(r0, 0);
                int v2 = f0.decodeIntElement(r0, 1);
                int v3 = f0.decodeIntElement(r0, 2);
                int v4 = f0.decodeIntElement(r0, 3);
                int v5 = f0.decodeIntElement(r0, 4);
                int v6 = f0.decodeIntElement(r0, 5);
                int v7 = f0.decodeIntElement(r0, 6);
                v8 = v1;
                v9 = f0.decodeIntElement(r0, 7);
                v10 = v7;
                v11 = v6;
                v12 = v4;
                v13 = f0.decodeIntElement(r0, 8);
                v14 = v5;
                v15 = v3;
                v16 = v2;
                v17 = 0x1FF;
            }
            else {
                int v18 = 0;
                int v19 = 0;
                int v20 = 0;
                int v21 = 0;
                int v22 = 0;
                int v23 = 0;
                int v24 = 0;
                int v25 = 0;
                int v26 = 0;
                boolean z = true;
                while(z) {
                    int v27 = f0.decodeElementIndex(r0);
                    switch(v27) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v |= 1;
                            v18 = f0.decodeIntElement(r0, 0);
                            break;
                        }
                        case 1: {
                            v26 = f0.decodeIntElement(r0, 1);
                            v |= 2;
                            break;
                        }
                        case 2: {
                            v25 = f0.decodeIntElement(r0, 2);
                            v |= 4;
                            break;
                        }
                        case 3: {
                            v22 = f0.decodeIntElement(r0, 3);
                            v |= 8;
                            break;
                        }
                        case 4: {
                            v24 = f0.decodeIntElement(r0, 4);
                            v |= 16;
                            break;
                        }
                        case 5: {
                            v21 = f0.decodeIntElement(r0, 5);
                            v |= 0x20;
                            break;
                        }
                        case 6: {
                            v20 = f0.decodeIntElement(r0, 6);
                            v |= 0x40;
                            break;
                        }
                        case 7: {
                            v19 = f0.decodeIntElement(r0, 7);
                            v |= 0x80;
                            break;
                        }
                        case 8: {
                            v23 = f0.decodeIntElement(r0, 8);
                            v |= 0x100;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v27);
                        }
                    }
                }
                v8 = v18;
                v17 = v;
                v9 = v19;
                v10 = v20;
                v11 = v21;
                v12 = v22;
                v13 = v23;
                v14 = v24;
                v15 = v25;
                v16 = v26;
            }
            f0.endStructure(r0);
            return new Border(v17, v8, v16, v15, v12, v14, v11, v10, v9, v13, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, Border border0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(border0, "value");
            r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            Border.write$Self$kdphoto_release(border0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((Border)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\n\u0010\u000BR\u0014\u0010\r\u001A\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Border$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Border;", "serializer", "()Lkotlinx/serialization/b;", "ORIGIN", "Lcom/kakao/kandinsky/core/kdphoto/Border;", "getORIGIN", "()Lcom/kakao/kandinsky/core/kdphoto/Border;", "", "PROPORTION", "F", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Border getORIGIN() {
            return Border.ORIGIN;
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    public static final int $stable = 0;
    public static final Companion Companion = null;
    private static final Border ORIGIN = null;
    public static final float PROPORTION = 5.0f;
    private final int iconBottom;
    private final int iconLeft;
    private final int iconLeftBottom;
    private final int iconLeftTop;
    private final int iconRight;
    private final int iconRightBottom;
    private final int iconRightTop;
    private final int iconTop;
    private final int index;

    static {
        Border.Companion = new Companion(null);
        Border.ORIGIN = new Border(0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    public Border(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8) {
        super();
        this.index = v;
        this.iconLeftTop = v1;
        this.iconTop = v2;
        this.iconRightTop = v3;
        this.iconLeft = v4;
        this.iconRight = v5;
        this.iconLeftBottom = v6;
        this.iconBottom = v7;
        this.iconRightBottom = v8;
    }

    @f
    public Border(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8, int v9, D0 d00) {
        if(0x1FF != (v & 0x1FF)) {
            t0.throwMissingFieldException(v, 0x1FF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.index = v1;
        this.iconLeftTop = v2;
        this.iconTop = v3;
        this.iconRightTop = v4;
        this.iconLeft = v5;
        this.iconRight = v6;
        this.iconLeftBottom = v7;
        this.iconBottom = v8;
        this.iconRightBottom = v9;
    }

    public final int component1() {
        return this.index;
    }

    public final int component2() {
        return this.iconLeftTop;
    }

    public final int component3() {
        return this.iconTop;
    }

    public final int component4() {
        return this.iconRightTop;
    }

    public final int component5() {
        return this.iconLeft;
    }

    public final int component6() {
        return this.iconRight;
    }

    public final int component7() {
        return this.iconLeftBottom;
    }

    public final int component8() {
        return this.iconBottom;
    }

    public final int component9() {
        return this.iconRightBottom;
    }

    public final Border copy(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8) {
        return new Border(v, v1, v2, v3, v4, v5, v6, v7, v8);
    }

    public static Border copy$default(Border border0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8, int v9, Object object0) {
        int v10 = (v9 & 1) == 0 ? v : border0.index;
        int v11 = (v9 & 2) == 0 ? v1 : border0.iconLeftTop;
        int v12 = (v9 & 4) == 0 ? v2 : border0.iconTop;
        int v13 = (v9 & 8) == 0 ? v3 : border0.iconRightTop;
        int v14 = (v9 & 16) == 0 ? v4 : border0.iconLeft;
        int v15 = (v9 & 0x20) == 0 ? v5 : border0.iconRight;
        int v16 = (v9 & 0x40) == 0 ? v6 : border0.iconLeftBottom;
        int v17 = (v9 & 0x80) == 0 ? v7 : border0.iconBottom;
        return (v9 & 0x100) == 0 ? border0.copy(v10, v11, v12, v13, v14, v15, v16, v17, v8) : border0.copy(v10, v11, v12, v13, v14, v15, v16, v17, border0.iconRightBottom);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Border)) {
            return false;
        }
        if(this.index != ((Border)object0).index) {
            return false;
        }
        if(this.iconLeftTop != ((Border)object0).iconLeftTop) {
            return false;
        }
        if(this.iconTop != ((Border)object0).iconTop) {
            return false;
        }
        if(this.iconRightTop != ((Border)object0).iconRightTop) {
            return false;
        }
        if(this.iconLeft != ((Border)object0).iconLeft) {
            return false;
        }
        if(this.iconRight != ((Border)object0).iconRight) {
            return false;
        }
        if(this.iconLeftBottom != ((Border)object0).iconLeftBottom) {
            return false;
        }
        return this.iconBottom == ((Border)object0).iconBottom ? this.iconRightBottom == ((Border)object0).iconRightBottom : false;
    }

    public final int getIconBottom() {
        return this.iconBottom;
    }

    public final int getIconLeft() {
        return this.iconLeft;
    }

    public final int getIconLeftBottom() {
        return this.iconLeftBottom;
    }

    public final int getIconLeftTop() {
        return this.iconLeftTop;
    }

    public final int getIconRight() {
        return this.iconRight;
    }

    public final int getIconRightBottom() {
        return this.iconRightBottom;
    }

    public final int getIconRightTop() {
        return this.iconRightTop;
    }

    public final int getIconTop() {
        return this.iconTop;
    }

    public final int getIndex() {
        return this.index;
    }

    @Override
    public int hashCode() {
        return this.iconRightBottom + j0.c(this.iconBottom, j0.c(this.iconLeftBottom, j0.c(this.iconRight, j0.c(this.iconLeft, j0.c(this.iconRightTop, j0.c(this.iconTop, j0.c(this.iconLeftTop, this.index * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.t(this.index, this.iconLeftTop, "Border(index=", ", iconLeftTop=", ", iconTop=");
        e.D(stringBuilder0, this.iconTop, ", iconRightTop=", this.iconRightTop, ", iconLeft=");
        e.D(stringBuilder0, this.iconLeft, ", iconRight=", this.iconRight, ", iconLeftBottom=");
        e.D(stringBuilder0, this.iconLeftBottom, ", iconBottom=", this.iconBottom, ", iconRightBottom=");
        return e.l(this.iconRightBottom, ")", stringBuilder0);
    }

    public static final void write$Self$kdphoto_release(Border border0, h h0, r r0) {
        h0.encodeIntElement(r0, 0, border0.index);
        h0.encodeIntElement(r0, 1, border0.iconLeftTop);
        h0.encodeIntElement(r0, 2, border0.iconTop);
        h0.encodeIntElement(r0, 3, border0.iconRightTop);
        h0.encodeIntElement(r0, 4, border0.iconLeft);
        h0.encodeIntElement(r0, 5, border0.iconRight);
        h0.encodeIntElement(r0, 6, border0.iconLeftBottom);
        h0.encodeIntElement(r0, 7, border0.iconBottom);
        h0.encodeIntElement(r0, 8, border0.iconRightBottom);
    }
}

