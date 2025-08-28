package com.kakao.kandinsky.selector;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.MultipleImageSelectorKt.lambda-1.1 extends Lambda implements p {
    public static final ComposableSingletons.MultipleImageSelectorKt.lambda-1.1 INSTANCE;

    static {
        ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.INSTANCE = new ComposableSingletons.MultipleImageSelectorKt.lambda-1.1();
    }

    public ComposableSingletons.MultipleImageSelectorKt.lambda-1.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 11) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        MultipleImageSelectorKt.MultipleImageSelector(h0.emptyList(), 0, "frame", com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.1.INSTANCE, com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.2.INSTANCE, o0, 28086, 0);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "it", "Lkotlin/L;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.1 INSTANCE;

            static {
                com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.1.INSTANCE = new com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.1();
            }

            public com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((List)object0));
                return L.INSTANCE;
            }

            public final void invoke(List list0) {
                A.checkNotNullParameter(list0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.2 extends Lambda implements a {
            public static final com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.2 INSTANCE;

            static {
                com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.2.INSTANCE = new com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.2();
            }

            public com.kakao.kandinsky.selector.ComposableSingletons.MultipleImageSelectorKt.lambda-1.1.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }
}

