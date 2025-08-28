package net.daum.android.cafe.model.chat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import net.daum.android.cafe.util.z;

public class ChatMessageList implements Collection {
    static class MessageKey {
        final ChatMessageType msgType;
        final long msgid;

        public MessageKey(long v, ChatMessageType chatMessageType0) {
            super();
            this.msgid = v;
            this.msgType = chatMessageType0;
        }

        @Override
        public boolean equals(Object object0) {
            return object0 != null && object0.getClass() == this.getClass() && ((MessageKey)object0).msgid == this.msgid && ((MessageKey)object0).msgType == this.msgType;
        }

        @Override
        public int hashCode() {
            return this.msgType.hashCode() + this.msgid.hashCode() * 37;
        }
    }

    private Message bookMark;
    private ChatInfo chatInfo;
    private static Comparator comparator;
    private long firstMsgId;
    private boolean hasMoreForNextSide;
    private boolean hasMoreForPrevSide;
    private AtomicBoolean initialLoading;
    private long lastMsgId;
    private Map timeLineMap;
    private Map treeMap;

    static {
        ChatMessageList.comparator = new Comparator() {
            {
                super();
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.compare(((MessageKey)object0), ((MessageKey)object1));
            }

            public int compare(MessageKey chatMessageList$MessageKey0, MessageKey chatMessageList$MessageKey1) {
                if(chatMessageList$MessageKey0.equals(chatMessageList$MessageKey1)) {
                    return 0;
                }
                long v = chatMessageList$MessageKey0.msgid;
                long v1 = chatMessageList$MessageKey1.msgid;
                if(Long.compare(v, v1) == 0) {
                    ChatMessageType chatMessageType0 = chatMessageList$MessageKey0.msgType;
                    ChatMessageType chatMessageType1 = ChatMessageType.BookMark;
                    if(chatMessageType0 == chatMessageType1) {
                        return -1;
                    }
                    ChatMessageType chatMessageType2 = chatMessageList$MessageKey1.msgType;
                    if(chatMessageType2 == chatMessageType1) {
                        return 1;
                    }
                    ChatMessageType chatMessageType3 = ChatMessageType.TimeLine;
                    if(chatMessageType0 == chatMessageType3) {
                        return -1;
                    }
                    return chatMessageType2 == chatMessageType3 ? 1 : 0;
                }
                return v <= v1 ? -1 : 1;
            }
        };
    }

    public ChatMessageList() {
        super();
        this.treeMap = new TreeMap(ChatMessageList.comparator);
        this.timeLineMap = new HashMap();
        this.firstMsgId = 0x7FFFFFFFFFFFFFFFL;
        this.lastMsgId = 0x8000000000000000L;
        this.hasMoreForPrevSide = true;
        this.hasMoreForNextSide = false;
        this.initialLoading = new AtomicBoolean(true);
    }

    @Override
    public boolean add(Object object0) {
        return this.add(((Message)object0));
    }

    public boolean add(Message message0) {
        __monitor_enter(this);
        try {
            if(message0 != null) {
                MessageKey chatMessageList$MessageKey0 = new MessageKey(message0.getMsgid(), message0.getChatMessageType());
                if(!this.treeMap.containsKey(chatMessageList$MessageKey0)) {
                    this.treeMap.put(chatMessageList$MessageKey0, message0);
                    if(!this.isCafeChat()) {
                        this.addBookMarkIfNeeded(message0);
                        this.addTimeLineIfNeeded(message0);
                    }
                    if(this.firstMsgId > message0.getMsgid()) {
                        this.firstMsgId = message0.getMsgid();
                    }
                    if(this.lastMsgId < message0.getMsgid()) {
                        this.lastMsgId = message0.getMsgid();
                    }
                    goto label_16;
                }
                goto label_18;
            }
            goto label_20;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_16:
        __monitor_exit(this);
        return true;
    label_18:
        __monitor_exit(this);
        return false;
    label_20:
        __monitor_exit(this);
        return false;
    }

    @Override
    public boolean addAll(Collection collection0) {
        boolean z = false;
        __monitor_enter(this);
        try {
            if(collection0 != null) {
                Iterator iterator0 = collection0.iterator();
                while(true) {
                label_4:
                    if(!iterator0.hasNext()) {
                        goto label_13;
                    }
                    Object object0 = iterator0.next();
                    if(this.add(((Message)object0))) {
                        z = true;
                    }
                }
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        z = true;
        goto label_4;
    label_13:
        __monitor_exit(this);
        return z;
    label_15:
        __monitor_exit(this);
        return false;
    }

    private void addBookMarkIfNeeded(Message message0) {
        __monitor_enter(this);
        try {
            if(this.chatInfo != null) {
                if(this.initialLoading.get() && !message0.isMine() && this.chatInfo.getLastReadMsgid() < message0.getMsgid() && !this.hasBookMark()) {
                    this.removeBookMark();
                    this.bookMark = Message.makeBookMarkMessage(message0.getMsgid());
                    this.treeMap.put(new MessageKey(message0.getMsgid(), ChatMessageType.BookMark), this.bookMark);
                }
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return;
    label_12:
        __monitor_exit(this);
    }

    private void addTimeLineIfNeeded(Message message0) {
        __monitor_enter(this);
        try {
            String s = message0.getTimeLine();
            Message message1 = (Message)this.timeLineMap.get(s);
            long v = message1 == null ? 0L : message1.getMsgid();
            if(v > 0L && v > message0.getMsgid()) {
                this.timeLineMap.remove(s);
                this.treeMap.remove(new MessageKey(v, ChatMessageType.TimeLine));
            }
            if(z.isNotEmpty(s) && !this.timeLineMap.containsKey(s)) {
                Message message2 = Message.makeTimeLineMessage(message0.getMsgid(), message0.getRegdt());
                this.timeLineMap.put(s, message2);
                this.treeMap.put(new MessageKey(message0.getMsgid(), ChatMessageType.TimeLine), message2);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public void clear() {
        __monitor_enter(this);
        try {
            this.treeMap.clear();
            this.timeLineMap.clear();
            this.bookMark = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public boolean contains(Object object0) {
        boolean z;
        __monitor_enter(this);
        try {
            z = this.treeMap.containsValue(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        __monitor_enter(this);
        try {
            if(collection0 != null) {
                Iterator iterator0 = collection0.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_13;
                    }
                    Object object0 = iterator0.next();
                    if(!this.contains(object0)) {
                        goto label_10;
                    }
                }
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return false;
    label_13:
        __monitor_exit(this);
        return true;
    label_15:
        __monitor_exit(this);
        return false;
    }

    public ChatInfo getChatInfo() {
        return this.chatInfo;
    }

    public long getFirstMsgId() {
        return this.firstMsgId;
    }

    public long getLastMsgId() {
        return this.lastMsgId;
    }

    public boolean hasBookMark() {
        __monitor_enter(this);
        try {
            if(this.bookMark == null || !this.treeMap.containsValue(this.bookMark)) {
                goto label_8;
            }
            else {
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_6:
        boolean z = true;
        goto label_9;
    label_8:
        z = false;
    label_9:
        __monitor_exit(this);
        return z;
    }

    public boolean hasMoreForNextSide() {
        return this.hasMoreForNextSide;
    }

    public boolean hasMoreForPrevSide() {
        return this.hasMoreForPrevSide;
    }

    public void initialLoaded() {
        this.initialLoading.set(false);
    }

    public boolean isCafeChat() {
        return this.chatInfo != null && this.chatInfo.isCafeChat();
    }

    @Override
    public boolean isEmpty() {
        return this.treeMap.isEmpty();
    }

    @Override
    public Iterator iterator() {
        Iterator iterator0;
        __monitor_enter(this);
        try {
            iterator0 = new ArrayList(this.treeMap.values()).iterator();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return iterator0;
    }

    @Override
    public boolean remove(Object object0) {
        boolean z = false;
        __monitor_enter(this);
        try {
            if(object0 instanceof Message) {
                if(this.treeMap.remove(new MessageKey(((Message)object0).getMsgid(), ((Message)object0).getChatMessageType())) != null) {
                    z = true;
                }
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        __monitor_exit(this);
        return z;
    label_11:
        __monitor_exit(this);
        return false;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        boolean z = false;
        __monitor_enter(this);
        try {
            if(collection0 != null) {
                Iterator iterator0 = collection0.iterator();
                while(true) {
                label_4:
                    if(!iterator0.hasNext()) {
                        goto label_13;
                    }
                    Object object0 = iterator0.next();
                    if(this.remove(object0)) {
                        z = true;
                    }
                }
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        z = true;
        goto label_4;
    label_13:
        __monitor_exit(this);
        return z;
    label_15:
        __monitor_exit(this);
        return false;
    }

    public void removeBookMark() {
        __monitor_enter(this);
        try {
            Message message0 = this.bookMark;
            if(message0 != null) {
                this.remove(message0);
                this.bookMark = null;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public boolean retainAll(Collection collection0) {
        boolean z = false;
        __monitor_enter(this);
        try {
            if(collection0 != null) {
                Iterator iterator0 = collection0.iterator();
                while(true) {
                label_4:
                    if(!iterator0.hasNext()) {
                        goto label_13;
                    }
                    Object object0 = iterator0.next();
                    if(!collection0.contains(object0) && this.remove(object0)) {
                        z = true;
                    }
                }
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        z = true;
        goto label_4;
    label_13:
        __monitor_exit(this);
        return z;
    label_15:
        __monitor_exit(this);
        return false;
    }

    public void setChatInfo(ChatInfo chatInfo0) {
        this.chatInfo = chatInfo0;
    }

    public void setHasMoreForNextSide(boolean z) {
        this.hasMoreForNextSide = z;
    }

    public void setHasMoreForPrevSide(boolean z) {
        this.hasMoreForPrevSide = z;
    }

    @Override
    public int size() {
        return this.treeMap.size();
    }

    @Override
    public Object[] toArray() {
        Object[] arr_object;
        __monitor_enter(this);
        try {
            arr_object = this.treeMap.values().toArray();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return arr_object;
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        Object[] arr_object1;
        __monitor_enter(this);
        try {
            arr_object1 = this.treeMap.values().toArray(arr_object);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return arr_object1;
    }
}

