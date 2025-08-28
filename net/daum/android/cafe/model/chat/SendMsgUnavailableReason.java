package net.daum.android.cafe.model.chat;

import java.io.Serializable;
import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class SendMsgUnavailableReason extends Enum implements Serializable {
    private static final SendMsgUnavailableReason[] $VALUES;
    public static final enum SendMsgUnavailableReason BLACK_DAUM_USER;
    public static final enum SendMsgUnavailableReason BLIND_CAFE;
    public static final enum SendMsgUnavailableReason BLOCK_USER;
    public static final enum SendMsgUnavailableReason I_AM_EXIT_FORCE;
    public static final enum SendMsgUnavailableReason I_AM_NOT_CAFE_MEMBER;
    public static final enum SendMsgUnavailableReason I_AM_STOP_ACTIVITY;
    public static final enum SendMsgUnavailableReason NOT_CAFE_MEMBER;
    public static final enum SendMsgUnavailableReason NOT_EXISTED_CAFE;
    public static final enum SendMsgUnavailableReason NOT_PERMITTED_CAFE_MEMBER;
    public static final enum SendMsgUnavailableReason PRIVATE_CAFE;
    public static final enum SendMsgUnavailableReason SLEEPING_USER;
    public static final enum SendMsgUnavailableReason STOP_ACTIVITY;
    public static final enum SendMsgUnavailableReason UNDEFINED;
    private final String reason;
    private final int reasonResId;

    private static SendMsgUnavailableReason[] $values() [...] // Inlined contents

    static {
        SendMsgUnavailableReason.NOT_EXISTED_CAFE = new SendMsgUnavailableReason("NOT_EXISTED_CAFE", 0, "NOT_EXISTED_CAFE", Z0.chat_message_reason_not_existed_cafe);
        SendMsgUnavailableReason.PRIVATE_CAFE = new SendMsgUnavailableReason("PRIVATE_CAFE", 1, "PRIVATE_CAFE", Z0.chat_message_reason_not_cafe_member);
        SendMsgUnavailableReason.NOT_CAFE_MEMBER = new SendMsgUnavailableReason("NOT_CAFE_MEMBER", 2, "NOT_CAFE_MEMBER", Z0.chat_message_reason_not_cafe_member);
        SendMsgUnavailableReason.I_AM_NOT_CAFE_MEMBER = new SendMsgUnavailableReason("I_AM_NOT_CAFE_MEMBER", 3, "I_AM_NOT_CAFE_MEMBER", Z0.chat_message_reason_not_cafe_member);
        SendMsgUnavailableReason.I_AM_EXIT_FORCE = new SendMsgUnavailableReason("I_AM_EXIT_FORCE", 4, "I_AM_EXIT_FORCE", Z0.chat_message_reason_not_cafe_member);
        SendMsgUnavailableReason.STOP_ACTIVITY = new SendMsgUnavailableReason("STOP_ACTIVITY", 5, "STOP_ACTIVITY", Z0.chat_message_reason_stop_activity);
        SendMsgUnavailableReason.I_AM_STOP_ACTIVITY = new SendMsgUnavailableReason("I_AM_STOP_ACTIVITY", 6, "I_AM_STOP_ACTIVITY", Z0.chat_message_reason_stop_activity);
        SendMsgUnavailableReason.BLIND_CAFE = new SendMsgUnavailableReason("BLIND_CAFE", 7, "BLIND_CAFE", Z0.chat_message_reason_blind_cafe);
        SendMsgUnavailableReason.BLACK_DAUM_USER = new SendMsgUnavailableReason("BLACK_DAUM_USER", 8, "BLACK_DAUM_USER", Z0.chat_message_reason_block_daum_user);
        SendMsgUnavailableReason.BLOCK_USER = new SendMsgUnavailableReason("BLOCK_USER", 9, "BLOCK_USER", Z0.chat_message_reason_block_user);
        SendMsgUnavailableReason.SLEEPING_USER = new SendMsgUnavailableReason("SLEEPING_USER", 10, "SLEEPING_USER", Z0.chat_message_reason_sleeping_user);
        SendMsgUnavailableReason.NOT_PERMITTED_CAFE_MEMBER = new SendMsgUnavailableReason("NOT_PERMITTED_CAFE_MEMBER", 11, "NOT_PERMITTED_CAFE_MEMBER", Z0.chat_message_reason_no_permitted_cafe_member);
        SendMsgUnavailableReason.UNDEFINED = new SendMsgUnavailableReason("UNDEFINED", 12, "UNDEFINED", Z0.chat_message_reason_undefined);
        SendMsgUnavailableReason.$VALUES = new SendMsgUnavailableReason[]{SendMsgUnavailableReason.NOT_EXISTED_CAFE, SendMsgUnavailableReason.PRIVATE_CAFE, SendMsgUnavailableReason.NOT_CAFE_MEMBER, SendMsgUnavailableReason.I_AM_NOT_CAFE_MEMBER, SendMsgUnavailableReason.I_AM_EXIT_FORCE, SendMsgUnavailableReason.STOP_ACTIVITY, SendMsgUnavailableReason.I_AM_STOP_ACTIVITY, SendMsgUnavailableReason.BLIND_CAFE, SendMsgUnavailableReason.BLACK_DAUM_USER, SendMsgUnavailableReason.BLOCK_USER, SendMsgUnavailableReason.SLEEPING_USER, SendMsgUnavailableReason.NOT_PERMITTED_CAFE_MEMBER, SendMsgUnavailableReason.UNDEFINED};
    }

    private SendMsgUnavailableReason(String s, int v, String s1, int v1) {
        super(s, v);
        this.reason = s1;
        this.reasonResId = v1;
    }

    public static int getUnavailableReason(String s) {
        SendMsgUnavailableReason[] arr_sendMsgUnavailableReason = SendMsgUnavailableReason.values();
        for(int v = 0; v < arr_sendMsgUnavailableReason.length; ++v) {
            SendMsgUnavailableReason sendMsgUnavailableReason0 = arr_sendMsgUnavailableReason[v];
            if(sendMsgUnavailableReason0.reason.equals(s)) {
                return sendMsgUnavailableReason0.reasonResId;
            }
        }
        return SendMsgUnavailableReason.UNDEFINED.reasonResId;
    }

    public static boolean showableProfile(String s) {
        SendMsgUnavailableReason[] arr_sendMsgUnavailableReason = SendMsgUnavailableReason.values();
        for(int v = 0; v < arr_sendMsgUnavailableReason.length; ++v) {
            if(arr_sendMsgUnavailableReason[v].reason.equals(s) && !SendMsgUnavailableReason.BLOCK_USER.reason.equals(s)) {
                return false;
            }
        }
        return true;
    }

    public static SendMsgUnavailableReason valueOf(String s) {
        return (SendMsgUnavailableReason)Enum.valueOf(SendMsgUnavailableReason.class, s);
    }

    public static SendMsgUnavailableReason[] values() {
        return (SendMsgUnavailableReason[])SendMsgUnavailableReason.$VALUES.clone();
    }
}

