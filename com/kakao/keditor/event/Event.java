package com.kakao.keditor.event;

import U7.l;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001D\u0010\u0005\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/event/Event;", "", "Lkotlin/Function1;", "Lcom/kakao/keditor/event/Subscriber;", "Lkotlin/L;", "pendingEvent", "()LU7/l;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface Event {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static l pendingEvent(Event event0) [...] // Inlined contents
    }

    l pendingEvent();
}

