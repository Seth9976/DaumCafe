package net.daum.android.cafe.model.chat;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import java.io.Serializable;
import java.util.Date;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.z;

public class Message implements Serializable {
    private static final String RECEIVE = "receive";
    private static final String SEND = "send";
    protected ChatMessageType chatMessageType;
    protected String chatRegdt;
    private String content;
    private Spanned htmlSenderNickname;
    private long msgid;
    protected long regdt;
    private String regdtYYYYMMDD;
    private String senderNickname;
    private String type;

    public Message() {
        super();
        this.chatRegdt = "";
        this.content = "";
        this.senderNickname = "";
        this.regdtYYYYMMDD = "";
        this.type = "";
    }

    public ChatMessageType getChatMessageType() {
        if(this.chatMessageType == null) {
            if(this.msgid > 0L) {
                if(this.isMine()) {
                    this.chatMessageType = ChatMessageType.UserText;
                    return this.chatMessageType;
                }
                this.chatMessageType = ChatMessageType.TargetText;
                return this.chatMessageType;
            }
            this.chatMessageType = ChatMessageType.Undefined;
        }
        return this.chatMessageType;
    }

    public String getChatRegdt(Context context0) {
        if(z.isEmpty(this.chatRegdt)) {
            this.chatRegdt = K.defaultMobileTime(new Date(this.regdt));
        }
        return this.chatRegdt;
    }

    public String getContent() {
        return this.content == null ? "" : this.content;
    }

    public Spanned getHtmlSenderNickname() {
        if(this.htmlSenderNickname == null) {
            this.htmlSenderNickname = Html.fromHtml(this.senderNickname);
        }
        return this.htmlSenderNickname;
    }

    public long getMsgid() {
        return this.msgid;
    }

    public String getNickname() {
        return this.senderNickname == null ? "" : this.senderNickname;
    }

    public long getRegdt() {
        return this.regdt;
    }

    public String getRegdt(Context context0) {
        return this.regdt <= 0L ? "-" : K.formatTimeline(context0, new Date(this.regdt));
    }

    public String getRegdtYYYYMMDD(Context context0) {
        if(z.isEmpty(this.regdtYYYYMMDD)) {
            this.regdtYYYYMMDD = K.defaultTimelineDate(new Date(this.regdt));
        }
        return this.regdtYYYYMMDD;
    }

    public String getTimeLine() {
        return K.defaultTimelineDate(new Date(this.regdt));
    }

    public boolean isBookMark() {
        return this.chatMessageType == ChatMessageType.BookMark;
    }

    public boolean isMine() {
        return "send".equalsIgnoreCase(this.type);
    }

    public boolean isReceived() {
        return "receive".equalsIgnoreCase(this.type);
    }

    public static Message makeBookMarkMessage(long v) {
        Message message0 = new Message();
        message0.msgid = v;
        message0.chatMessageType = ChatMessageType.BookMark;
        return message0;
    }

    public static Message makeTimeLineMessage(long v, long v1) {
        Message message0 = new Message();
        message0.msgid = v;
        message0.regdt = v1;
        message0.chatMessageType = ChatMessageType.TimeLine;
        return message0;
    }
}

