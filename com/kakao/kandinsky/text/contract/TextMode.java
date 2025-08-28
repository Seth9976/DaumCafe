package com.kakao.kandinsky.text.contract;

import com.kakao.kandinsky.core.kdphoto.TextData;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextMode;", "", "Control", "Input", "Lcom/kakao/kandinsky/text/contract/TextMode$Control;", "Lcom/kakao/kandinsky/text/contract/TextMode$Input;", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface TextMode {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextMode$Control;", "Lcom/kakao/kandinsky/text/contract/TextMode;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Control implements TextMode {
        public static final int $stable;
        public static final Control INSTANCE;

        static {
            Control.INSTANCE = new Control();
        }

        private Control() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Control;
        }

        @Override
        public int hashCode() {
            return -18394000;
        }

        @Override
        public String toString() {
            return "Control";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextMode$Input;", "Lcom/kakao/kandinsky/text/contract/TextMode;", "textData", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "(Lcom/kakao/kandinsky/core/kdphoto/TextData;)V", "getTextData", "()Lcom/kakao/kandinsky/core/kdphoto/TextData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Input implements TextMode {
        public static final int $stable;
        private final TextData textData;

        public Input(TextData textData0) {
            A.checkNotNullParameter(textData0, "textData");
            super();
            this.textData = textData0;
        }

        public final TextData component1() {
            return this.textData;
        }

        public final Input copy(TextData textData0) {
            A.checkNotNullParameter(textData0, "textData");
            return new Input(textData0);
        }

        public static Input copy$default(Input textMode$Input0, TextData textData0, int v, Object object0) {
            if((v & 1) != 0) {
                textData0 = textMode$Input0.textData;
            }
            return textMode$Input0.copy(textData0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Input ? A.areEqual(this.textData, ((Input)object0).textData) : false;
        }

        public final TextData getTextData() {
            return this.textData;
        }

        @Override
        public int hashCode() {
            return this.textData.hashCode();
        }

        @Override
        public String toString() {
            return "Input(textData=" + this.textData + ")";
        }
    }

}

