package androidx.compose.ui.text.style;

import U7.a;
import androidx.compose.ui.graphics.P;
import kotlin.jvm.internal.A;

public interface TextForegroundStyle {
    public static final D Companion;

    static {
        TextForegroundStyle.Companion = D.a;
    }

    float getAlpha();

    P getBrush();

    long getColor-0d7_KjU();

    default TextForegroundStyle merge(TextForegroundStyle textForegroundStyle0) {
        if(textForegroundStyle0 instanceof d && this instanceof d) {
            return new d(((d)textForegroundStyle0).getValue(), C.access$takeOrElse(textForegroundStyle0.getAlpha(), new a() {
                {
                    TextForegroundStyle.this = textForegroundStyle0;
                    super(0);
                }

                public final Float invoke() {
                    return TextForegroundStyle.this.getAlpha();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            }));
        }
        if(!(textForegroundStyle0 instanceof d) || this instanceof d) {
            return textForegroundStyle0 instanceof d || !(this instanceof d) ? textForegroundStyle0.takeOrElse(new a() {
                {
                    TextForegroundStyle.this = textForegroundStyle0;
                    super(0);
                }

                public final TextForegroundStyle invoke() {
                    return TextForegroundStyle.this;
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            }) : this;
        }
        return textForegroundStyle0;
    }

    default TextForegroundStyle takeOrElse(a a0) {
        return A.areEqual(this, E.INSTANCE) ? ((TextForegroundStyle)a0.invoke()) : this;
    }
}

