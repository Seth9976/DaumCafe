package R9;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.comment.api.CommentsError.ActionType;

public final class d {
    public static final int $stable;
    public static final c Companion;
    public final CharSequence a;
    public final CharSequence b;
    public final CommentsError.ActionType c;

    static {
        d.Companion = new c(null);
        d.$stable = 8;
    }

    public d(CharSequence charSequence0, CharSequence charSequence1, CommentsError.ActionType commentsError$ActionType0, s s0) {
        super();
        this.a = charSequence0;
        this.b = charSequence1;
        this.c = commentsError$ActionType0;
    }

    public final CharSequence getActionLabel() {
        return this.b;
    }

    public final CommentsError.ActionType getActionType() {
        return this.c;
    }

    public final CharSequence getMessage() {
        return this.a;
    }
}

