package net.daum.android.cafe.util;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.MasterMember;
import net.daum.android.cafe.model.Member;

public final class d0 {
    public static final int $stable;
    public static final d0 INSTANCE;

    static {
        d0.INSTANCE = new d0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean hasAdminOrAdminViewPerm(Member member0) {
        A.checkNotNullParameter(member0, "member");
        MasterMember masterMember0 = member0.getMasterMember();
        return masterMember0 != null && (masterMember0.isAdminView() || masterMember0.isAdmin());
    }

    public final boolean hasAdminPerm(Member member0) {
        A.checkNotNullParameter(member0, "member");
        MasterMember masterMember0 = member0.getMasterMember();
        return masterMember0 == null ? false : masterMember0.isAdmin();
    }

    public final boolean hasAdminViewPerm(Member member0) {
        A.checkNotNullParameter(member0, "member");
        MasterMember masterMember0 = member0.getMasterMember();
        return masterMember0 == null ? false : masterMember0.isAdminView();
    }

    public final boolean hasDeletePerm(Member member0) {
        A.checkNotNullParameter(member0, "member");
        MasterMember masterMember0 = member0.getMasterMember();
        return masterMember0 == null ? false : masterMember0.isDelete();
    }

    public final boolean hasModifyOrDeletePerm(Member member0) {
        if(member0 != null) {
            MasterMember masterMember0 = member0.getMasterMember();
            return masterMember0 != null && (masterMember0.isDelete() || masterMember0.isModify());
        }
        return false;
    }

    public final boolean hasModifyPerm(Member member0) {
        A.checkNotNullParameter(member0, "member");
        MasterMember masterMember0 = member0.getMasterMember();
        return masterMember0 == null ? false : masterMember0.isModify();
    }

    public final boolean hasReadPerm(Member member0) {
        if(member0 != null) {
            MasterMember masterMember0 = member0.getMasterMember();
            return masterMember0 == null ? false : masterMember0.isRead();
        }
        return false;
    }

    public final boolean isMasterMember(Member member0) {
        A.checkNotNullParameter(member0, "member");
        return member0.getMasterMember() != null;
    }

    public final boolean isMasterMemberWithoutReadPerm(Member member0) {
        A.checkNotNullParameter(member0, "member");
        return this.isMasterMember(member0) && !this.hasReadPerm(member0);
    }
}

