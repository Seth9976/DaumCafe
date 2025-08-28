package net.daum.android.cafe.activity.popular.read;

import androidx.compose.runtime.o;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.extension.FlowKt;

public abstract class c {
    public static final boolean rememberReadCommentState(b b0, Object object0, String s, o o0, int v) {
        A.checkNotNullParameter(b0, "<this>");
        A.checkNotNullParameter(s, "latestCommentId");
        return ((Boolean)FlowKt.collectAsStateWithLifecycle(b0.commentRead(object0, s), Boolean.TRUE, null, null, o0, 0x30, 6).getValue()).booleanValue();
    }

    public static final boolean rememberReadState(b b0, Object object0, o o0, int v) {
        A.checkNotNullParameter(b0, "<this>");
        return ((Boolean)FlowKt.collectAsStateWithLifecycle(((h)b0.getContain().invoke(object0)), Boolean.TRUE, null, null, o0, 0x30, 6).getValue()).booleanValue();
    }
}

