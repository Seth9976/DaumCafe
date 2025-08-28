package net.daum.android.cafe.util;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import java.util.List;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.Rolecode;

public final class p0 {
    public static final int ADMIN = 0x20;
    public static final int ASSOCIATE_MEMBER = 22;
    public static final int BOARD_ADMIN = 0x1F;
    public static final int GUEST = 5;
    public static final int NORMAL_MEMBER = 25;
    public static final int SEMI_EXCELLENT_MEMBER = 27;
    public static final int SUPERIOR_MEMBER = 28;

    public p0() {
        super();
    }

    public static boolean checkReadPermissionLevel(Board board0, int v) {
        try {
            if(Integer.parseInt(board0.getReadPerm()) <= v) {
                return true;
            }
        }
        catch(Exception unused_ex) {
        }
        return false;
    }

    public static boolean checkReadPermissionLevel(Board board0, int v, int v1) {
        try {
            int v2 = Integer.parseInt(board0.getReadPerm());
            if(v2 >= v && v2 <= v1) {
                return true;
            }
        }
        catch(Exception unused_ex) {
        }
        return false;
    }

    public static String getCustomRoleName(CafeInfo cafeInfo0, String s) {
        if(cafeInfo0.getCafeRoleInfo() != null) {
            List list0 = cafeInfo0.getCafeRoleInfo().getRolecode();
            if(list0 != null) {
                for(Object object0: list0) {
                    Rolecode rolecode0 = (Rolecode)object0;
                    if(s.equals(rolecode0.getCode())) {
                        return rolecode0.getCustomName();
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        return null;
    }

    public static Spanned getReadNoPermString(Context context0, CafeInfo cafeInfo0, Board board0, Member member0, int v) {
        if(cafeInfo0 != null && board0 != null && member0 != null && !p0.hasRole(board0.getShrtcmtwPerm(), member0.getRolecode())) {
            String s = member0.getRolecode();
            String s1 = board0.getReadPerm();
            String s2 = context0.getString(v);
            if(s != null && s1 != null) {
                String s3 = p0.getCustomRoleName(cafeInfo0, s);
                String s4 = p0.getCustomRoleName(cafeInfo0, s1);
                return s3 == null || s4 == null ? Html.fromHtml(context0.getString(Z0.alert_no_perm)) : z.getTemplateMessage(s2, new String[]{s3, s4});
            }
            return Html.fromHtml(context0.getString(Z0.alert_no_perm));
        }
        return Html.fromHtml(context0.getString(Z0.alert_no_perm));
    }

    public static boolean hasBoardAdminRole(String s) {
        return p0.hasRole("31", s);
    }

    public static boolean hasNormalMemberRole(String s) {
        return p0.hasRole("25", s);
    }

    // 去混淆评级： 低(20)
    public static boolean hasReadRole(String s, String s1) {
        return p0.isMoreSuperiorMemberRole(s) ? p0.hasRole(s, s1) : true;
    }

    public static boolean hasRole(String s, String s1) {
        try {
            if(Integer.parseInt(s) <= Integer.parseInt(s1)) {
                return true;
            }
        }
        catch(Exception unused_ex) {
        }
        return false;
    }

    public static boolean hasWriteCommentRole(Board board0, Member member0) {
        return p0.hasRole(board0.getShrtcmtwPerm(), member0.getRolecode());
    }

    // 去混淆评级： 低(30)
    public static boolean isAdmin(Member member0, Board board0) {
        return member0 == null ? false : member0.isAdmin() || p0.isBoardAdmin(member0, board0);
    }

    // 去混淆评级： 低(30)
    public static boolean isBoardAdmin(Member member0, Board board0) {
        return member0 == null ? false : p0.hasBoardAdminRole(member0.getRolecode()) && p0.isOwner(board0.getUserid(), member0);
    }

    public static boolean isChangeableRoleCode(String s) {
        try {
            if(Integer.parseInt(s) > 5 && Integer.parseInt(s) < 0x1F) {
                return true;
            }
        }
        catch(NumberFormatException unused_ex) {
        }
        return false;
    }

    // 去混淆评级： 低(20)
    public static boolean isDeletedComment(Comment comment0) {
        return comment0.isDeleted() || "-".equals(comment0.username);
    }

    public static boolean isEnableShowCommentMenu(Article article0, Comment comment0) {
        boolean z = p0.isDeletedComment(comment0);
        boolean z1 = false;
        int v = !comment0.getHidden() || !z.isEmpty(comment0.username) ? 0 : 1;
        Member member0 = article0.getMember();
        if(member0 != null && !z.isEmpty(member0.getUserid())) {
            z1 = member0.getUserid().equals(comment0.userid);
        }
        return p0.isEnableShowCommentMenu(!z, ((boolean)(1 ^ v)), z1, article0.isMine(), p0.isAdmin(article0.getMember(), article0.getBoard()));
    }

    public static boolean isEnableShowCommentMenu(Board board0, Comment comment0, Member member0, String s) {
        boolean z = p0.isDeletedComment(comment0);
        boolean z1 = false;
        int v = !comment0.getHidden() || !z.isEmpty(comment0.username) ? 0 : 1;
        if(member0 != null && !z.isEmpty(member0.getUserid())) {
            z1 = member0.getUserid().equals(comment0.userid);
        }
        return p0.isEnableShowCommentMenu(!z, ((boolean)(1 ^ v)), z1, p0.isOwner(s, member0), p0.isAdmin(member0, board0));
    }

    // 去混淆评级： 中等(50)
    public static boolean isEnableShowCommentMenu(boolean z, boolean z1, boolean z2, boolean z3, boolean z4) {
        return z && (z1 || z2 || z3 || z4);
    }

    public static boolean isEnableWrite(Article article0) {
        if(article0 != null) {
            Board board0 = article0.getBoard();
            Member member0 = article0.getMember();
            return article0.getCafeInfo() != null && board0 != null && member0 != null && p0.hasRole(board0.getWritePerm(), member0.getRolecode());
        }
        return false;
    }

    // 去混淆评级： 中等(50)
    public static boolean isEnableWriteComment(Article article0, Member member0) {
        return p0.hasRole(article0.getBoard().getShrtcmtwPerm(), article0.getMember().getRolecode()) && (!article0.getHidden() || member0.isAdmin() || p0.isBoardAdmin(article0.getMember(), article0.getBoard()) || p0.isOwner(article0.getUserid(), article0.getMember()));
    }

    public static boolean isGuest(Member member0) {
        if(member0 == null) {
            return false;
        }
        try {
            if(Integer.parseInt(member0.getRolecode()) == 5) {
                return true;
            }
        }
        catch(NumberFormatException unused_ex) {
        }
        return false;
    }

    public static boolean isLoginUser(Member member0) {
        return z.isNotEmpty(member0.getUserid());
    }

    public static boolean isMember(String s) {
        try {
            if(Integer.parseInt(s) > 5) {
                return true;
            }
        }
        catch(NumberFormatException unused_ex) {
        }
        return false;
    }

    public static boolean isMoreSuperiorMemberRole(String s) {
        return p0.hasRole("28", s);
    }

    public static boolean isOwner(String s, Member member0) {
        return member0 == null ? false : s.equals(member0.getUserid());
    }
}

