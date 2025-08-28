package com.kakao.kandinsky.core.kdphoto;

import D8.e;
import android.graphics.Matrix;
import com.kakao.kandinsky.utils.MatrixValues;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.g;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00032\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "", "Absolute", "Companion", "Relative", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Relative;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public interface Decoration {
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012R\u0014\u0010\u0005\u001A\u00020\u00028&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0003\u0010\u0004R\u001A\u0010\t\u001A\u00020\u00068&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001A\u0004\b\u0007\u0010\bR\u001A\u0010\r\u001A\u00020\n8&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001A\u0004\b\u000B\u0010\fR\u0014\u0010\u0011\u001A\u00020\u000E8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000F\u0010\u0010\u0082\u0001\u0004\u0013\u0014\u0015\u0016\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u0006\u0017"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "", "getNo", "()I", "no", "Lcom/kakao/kandinsky/utils/MatrixValues;", "getMatrixValues-pp_Gbr8", "()LD8/e;", "matrixValues", "LO/r;", "getSize-NH-jbRc", "()J", "size", "Landroid/graphics/Matrix;", "getMatrix", "()Landroid/graphics/Matrix;", "matrix", "Companion", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @g
    public interface Absolute extends Decoration {
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "serializer", "()Lkotlinx/serialization/b;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public static final class Companion {
            static final Companion $$INSTANCE;

            static {
                Companion.$$INSTANCE = new Companion();
            }

            private Companion() {
                super();
            }

            public final b serializer() {
                return new SealedClassSerializer("com.kakao.kandinsky.core.kdphoto.Decoration.Absolute", G.getOrCreateKotlinClass(Absolute.class), new d[]{G.getOrCreateKotlinClass(Blur.class), G.getOrCreateKotlinClass(Mosaic.class), G.getOrCreateKotlinClass(Sticker.class), G.getOrCreateKotlinClass(Text.class)}, new b[]{.serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Mosaic..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Sticker..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Text..serializer.INSTANCE}, new Annotation[0]);
            }
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        public static final class DefaultImpls {
            public static Matrix getMatrix(Absolute decoration$Absolute0) {
                return MatrixValues.toMatrix-impl(decoration$Absolute0.getMatrixValues-pp_Gbr8());
            }
        }

        public static final Companion Companion;

        static {
            Absolute.Companion = Companion.$$INSTANCE;
        }

        Matrix getMatrix();

        e getMatrixValues-pp_Gbr8();

        int getNo();

        long getSize-NH-jbRc();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001A\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Decoration$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "serializer", "()Lkotlinx/serialization/b;", "", "CORNER_RADIUS_PERCENT", "I", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class com.kakao.kandinsky.core.kdphoto.Decoration.Companion {
        static final com.kakao.kandinsky.core.kdphoto.Decoration.Companion $$INSTANCE = null;
        public static final int CORNER_RADIUS_PERCENT = 8;

        static {
            com.kakao.kandinsky.core.kdphoto.Decoration.Companion.$$INSTANCE = new com.kakao.kandinsky.core.kdphoto.Decoration.Companion();
        }

        private com.kakao.kandinsky.core.kdphoto.Decoration.Companion() {
            super();
        }

        public final b serializer() {
            return new SealedClassSerializer("com.kakao.kandinsky.core.kdphoto.Decoration", G.getOrCreateKotlinClass(Decoration.class), new d[]{G.getOrCreateKotlinClass(Blur.class), G.getOrCreateKotlinClass(Mosaic.class), G.getOrCreateKotlinClass(Sticker.class), G.getOrCreateKotlinClass(Text.class), G.getOrCreateKotlinClass(Border.class), G.getOrCreateKotlinClass(Image.class), G.getOrCreateKotlinClass(com.kakao.kandinsky.core.kdphoto.Signature.Text.class)}, new b[]{.serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Mosaic..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Sticker..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Text..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Border..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Signature.Image..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer.INSTANCE}, new Annotation[0]);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Decoration$Relative;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "Lcom/kakao/kandinsky/core/kdphoto/Border;", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public interface Relative extends Decoration {
    }

    public static final int CORNER_RADIUS_PERCENT = 8;
    public static final com.kakao.kandinsky.core.kdphoto.Decoration.Companion Companion;

    static {
        Decoration.Companion = com.kakao.kandinsky.core.kdphoto.Decoration.Companion.$$INSTANCE;
    }
}

