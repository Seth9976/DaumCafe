package com.kakao.kandinsky.signature.contract;

import B.e;
import U7.a;
import U7.p;
import androidx.compose.animation.j0;
import com.kakao.kandinsky.core.kdphoto.TextData;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureState;", "", "Image", "None", "Text", "TextEditor", "Lcom/kakao/kandinsky/signature/contract/SignatureState$Image;", "Lcom/kakao/kandinsky/signature/contract/SignatureState$None;", "Lcom/kakao/kandinsky/signature/contract/SignatureState$Text;", "Lcom/kakao/kandinsky/signature/contract/SignatureState$TextEditor;", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface SignatureState {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureState$Image;", "Lcom/kakao/kandinsky/signature/contract/SignatureState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Image implements SignatureState {
        public static final int $stable;
        public static final Image INSTANCE;

        static {
            Image.INSTANCE = new Image();
        }

        private Image() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Image;
        }

        @Override
        public int hashCode() {
            return 0xBBE45096;
        }

        @Override
        public String toString() {
            return "Image";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureState$None;", "Lcom/kakao/kandinsky/signature/contract/SignatureState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class None implements SignatureState {
        public static final int $stable;
        public static final None INSTANCE;

        static {
            None.INSTANCE = new None();
        }

        private None() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof None;
        }

        @Override
        public int hashCode() {
            return 1764406429;
        }

        @Override
        public String toString() {
            return "None";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureState$Text;", "Lcom/kakao/kandinsky/signature/contract/SignatureState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Text implements SignatureState {
        public static final int $stable;
        public static final Text INSTANCE;

        static {
            Text.INSTANCE = new Text();
        }

        private Text() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Text;
        }

        @Override
        public int hashCode() {
            return 1764575890;
        }

        @Override
        public String toString() {
            return "Text";
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0018\u0010\n\u001A\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\t\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0016\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0013\u001A\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\tH\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0014JP\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\u000E\b\u0002\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u00062\u001A\b\u0002\u0010\n\u001A\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\tH\u00C6\u0001\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0017H\u00D6\u0001\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001B\u001A\u00020\u001AH\u00D6\u0001\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u001A\u0010\u001F\u001A\u00020\u00042\b\u0010\u001E\u001A\u0004\u0018\u00010\u001DH\u00D6\u0003\u00A2\u0006\u0004\b\u001F\u0010 R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010!\u001A\u0004\b\"\u0010\u000ER\u0017\u0010\u0005\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010#\u001A\u0004\b$\u0010\u0010R\u001D\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00A2\u0006\f\n\u0004\b\b\u0010%\u001A\u0004\b&\u0010\u0012R)\u0010\n\u001A\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\t8\u0006\u00A2\u0006\f\n\u0004\b\n\u0010\'\u001A\u0004\b(\u0010\u0014\u00A8\u0006)"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureState$TextEditor;", "Lcom/kakao/kandinsky/signature/contract/SignatureState;", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "textData", "", "waterMark", "Lkotlin/Function0;", "Lkotlin/L;", "onClose", "Lkotlin/Function2;", "onChange", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/TextData;ZLU7/a;LU7/p;)V", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/TextData;", "component2", "()Z", "component3", "()LU7/a;", "component4", "()LU7/p;", "copy", "(Lcom/kakao/kandinsky/core/kdphoto/TextData;ZLU7/a;LU7/p;)Lcom/kakao/kandinsky/signature/contract/SignatureState$TextEditor;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "getTextData", "Z", "getWaterMark", "LU7/a;", "getOnClose", "LU7/p;", "getOnChange", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class TextEditor implements SignatureState {
        public static final int $stable;
        private final p onChange;
        private final a onClose;
        private final TextData textData;
        private final boolean waterMark;

        public TextEditor(TextData textData0, boolean z, a a0, p p0) {
            A.checkNotNullParameter(textData0, "textData");
            A.checkNotNullParameter(a0, "onClose");
            A.checkNotNullParameter(p0, "onChange");
            super();
            this.textData = textData0;
            this.waterMark = z;
            this.onClose = a0;
            this.onChange = p0;
        }

        public final TextData component1() {
            return this.textData;
        }

        public final boolean component2() {
            return this.waterMark;
        }

        public final a component3() {
            return this.onClose;
        }

        public final p component4() {
            return this.onChange;
        }

        public final TextEditor copy(TextData textData0, boolean z, a a0, p p0) {
            A.checkNotNullParameter(textData0, "textData");
            A.checkNotNullParameter(a0, "onClose");
            A.checkNotNullParameter(p0, "onChange");
            return new TextEditor(textData0, z, a0, p0);
        }

        public static TextEditor copy$default(TextEditor signatureState$TextEditor0, TextData textData0, boolean z, a a0, p p0, int v, Object object0) {
            if((v & 1) != 0) {
                textData0 = signatureState$TextEditor0.textData;
            }
            if((v & 2) != 0) {
                z = signatureState$TextEditor0.waterMark;
            }
            if((v & 4) != 0) {
                a0 = signatureState$TextEditor0.onClose;
            }
            if((v & 8) != 0) {
                p0 = signatureState$TextEditor0.onChange;
            }
            return signatureState$TextEditor0.copy(textData0, z, a0, p0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof TextEditor)) {
                return false;
            }
            if(!A.areEqual(this.textData, ((TextEditor)object0).textData)) {
                return false;
            }
            if(this.waterMark != ((TextEditor)object0).waterMark) {
                return false;
            }
            return A.areEqual(this.onClose, ((TextEditor)object0).onClose) ? A.areEqual(this.onChange, ((TextEditor)object0).onChange) : false;
        }

        public final p getOnChange() {
            return this.onChange;
        }

        public final a getOnClose() {
            return this.onClose;
        }

        public final TextData getTextData() {
            return this.textData;
        }

        public final boolean getWaterMark() {
            return this.waterMark;
        }

        @Override
        public int hashCode() {
            return this.onChange.hashCode() + e.c(this.onClose, j0.f(this.textData.hashCode() * 0x1F, 0x1F, this.waterMark), 0x1F);
        }

        @Override
        public String toString() {
            return "TextEditor(textData=" + this.textData + ", waterMark=" + this.waterMark + ", onClose=" + this.onClose + ", onChange=" + this.onChange + ")";
        }
    }

}

