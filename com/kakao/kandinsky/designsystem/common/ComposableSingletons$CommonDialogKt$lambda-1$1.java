package com.kakao.kandinsky.designsystem.common;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.CommonDialogKt.lambda-1.1 extends Lambda implements p {
    public static final ComposableSingletons.CommonDialogKt.lambda-1.1 INSTANCE;

    static {
        ComposableSingletons.CommonDialogKt.lambda-1.1.INSTANCE = new ComposableSingletons.CommonDialogKt.lambda-1.1();
    }

    public ComposableSingletons.CommonDialogKt.lambda-1.1() {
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
        CommonDialogKt.CommonDialog("편집 중인 이미지가 있습니다.", "편집을 종료하면 변경한 내용이 저장되지 않습니다. 편집을 취소하시겠습니까?", null, null, o0, 54, 12);
    }
}

