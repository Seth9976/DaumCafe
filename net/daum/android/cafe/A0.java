package net.daum.android.cafe;

import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;
import net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabViewModel;
import net.daum.android.cafe.activity.notice.chat.s;
import net.daum.android.cafe.activity.notice.chat.usecase.DeleteCafeChatUseCase;
import net.daum.android.cafe.activity.notice.chat.usecase.DeleteChatUseCase;
import net.daum.android.cafe.activity.notice.chat.usecase.a;
import net.daum.android.cafe.activity.notice.chat.usecase.b;
import net.daum.android.cafe.repository.f;

public final class a0 implements s {
    public final g0 a;

    public a0(g0 g00) {
        super();
        this.a = g00;
    }

    @Override  // net.daum.android.cafe.activity.notice.chat.s
    public NoticeChatSubTabViewModel create(MyNoticeChatSubTab myNoticeChatSubTab0) {
        this.a.b.getClass();
        b b0 = new b(((f)this.a.b.w.get()));
        this.a.b.getClass();
        a a0 = new a(((f)this.a.b.w.get()));
        this.a.b.getClass();
        DeleteChatUseCase deleteChatUseCase0 = new DeleteChatUseCase(((f)this.a.b.w.get()));
        this.a.b.getClass();
        return new NoticeChatSubTabViewModel(b0, a0, deleteChatUseCase0, new DeleteCafeChatUseCase(((f)this.a.b.w.get())), myNoticeChatSubTab0);
    }
}

