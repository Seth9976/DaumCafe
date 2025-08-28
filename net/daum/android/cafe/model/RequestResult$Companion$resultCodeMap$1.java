package net.daum.android.cafe.model;

import com.google.common.base.z;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004¨\u0006\u0005"}, d2 = {"net/daum/android/cafe/model/RequestResult$Companion$resultCodeMap$1", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RequestResult.Companion.resultCodeMap.1 extends HashMap {
    public RequestResult.Companion.resultCodeMap.1() {
        super();
        z.x(200, this, "사용자 요청 처리 성공", 400, "불편을 드려 죄송합니다. 잠시 후 다시 시도해주세요.");
        z.x(402, this, "로그인하지 않은 사용자의 요청", 403, "접근 제한된 사용자 또는 서버에서의 요청");
        z.x(404, this, "제공하지 않는 API 요청", 500, "해당카페는 점검중입니다. 잠시 후 다시 방문해주세요.");
        z.x(503, this, "지원하지 않는 메소드로 요청", 10001, "이 주소는 카페폐쇄 후 이틀이 경과되지 않아 현재 사용할 수 없습니다. 다른 주소로 개설해주세요.");
        z.x(10002, this, "이미 사용중입니다. 다시 입력해 주세요.", 10003, "카페주소는 영문 ,숫자 20자로 입력하셔야합니다.");
        z.x(10004, this, "카페 주소가 20바이트를 초과되었습니다.", 10005, "이미 사용중입니다. 다시 입력해 주세요.");
        z.x(10006, this, "카페 이름에 금칙어가 포함되어 있습니다.", 10007, "카페 이름이 60바이트를 초과되었습니다.");
        z.x(10008, this, "카페 이름이 60바이트를 초과되었습니다.", 10009, "카페 주소가 32 바이트를 넘습니다. 사용할 수 없는 카페이름입니다.");
        z.x(10010, this, "카페 가입 키워드 에러", 10011, "카페이름 또는 카페설명이 잘 못 되었습니다.");
        z.x(10012, this, "카페이름이 잘 못 되었습니다.", 10013, "카페설명이 잘 못 되었습니다.");
        z.x(10014, this, "비공개 카페에 대한 요청", 10015, "카페에 대한 접근 권한 없음");
        z.x(10016, this, "카페 프렌즈는 지원하지 않음", 20001, "가입조건 퀴즈 정답 틀림");
        z.x(20002, this, "성별, 연령, 지역이 다른 카페 가입시도", 20003, "이미 가입한 회원");
        z.x(20004, this, "동일한 닉네임 존재", 20005, "해당 카페에서 활동 중지되어 접근할 수 없습니다.");
        z.x(20006, this, "일일 가입수 초과", 20007, "잘못된 회원 가입 경로");
        z.x(20008, this, "가입승인 대기 중.", 20009, "폐쇄 예정 카페는 가입 할 수 없음");
        z.x(20010, this, "탈퇴한지 하루가 지나지 않은 닉네임 존재", 20011, "닉네임이 4바이트 이하, 닉네임 길이가 짧습니다.");
        z.x(20012, this, "카페 닉네임이 34바이트(한글 17자, 영문 34자)를 초과하였습니다.", 20013, "이메일 공개 여부 설정이 잘못 되었습니다.");
        z.x(20014, this, "최종 방문일 공개 여부 설정이 잘못 되었습니다.", 20015, "성별/나이 공개 여부 설정이 잘못 되었습니다");
        z.x(20016, this, "회원이 즐겨 찾기를 허용하지 않음", 20017, "닉네임 길이 초과");
        z.x(20018, this, "이미 존재하는 닉네임 입니다", 20019, "카페에 가입한 회원이 아닙니다");
        z.x(20020, this, "존재하지 않는 회원입니다", 20021, "로그인 및 카페가입 후에 이용할 수 있습니다");
        z.x(20022, this, "실명이 확인된 회원이 아닙니다", 20023, "실명확인된 회원만 가입할 수 있는 카페입니다");
        z.x(20058, this, "1년이 넘게 해당 카페를 방문하지 않아 인증이 필요합니다. pc로 해당 카페 접속하여 인증해주세요.", 20059, "가입한 날 탈퇴할 수 없습니다.");
        z.x(20060, this, "카페지기는 탈퇴할 수 없습니다.", 20066, "닉네임에는 이모지를 사용할 수 없습니다.");
        z.x(20067, this, "차단한 상태에서는 사용할 수 없는 기능입니다.", 30001, "자주가는 카페 등록 실패");
        z.x(30002, this, "자주가는 카페 개수가 30개를 초과함(프렌즈 포함)", 40000, "삭제되었거나 존재하지 않는 게시판입니다.");
        z.x(40001, this, "존재하지 않는 카페입니다.", 44401, "존재하지 않는 게시판을 자주가는 게시판으로 설정 시도");
        z.x(44402, this, "블라인드 처리된 게시판을 자주가는 게시판으로 설정 시도", 44403, "존재하지 않는 카페의 게시판을 자주가는 게시판으로 설정 시도");
        z.x(44404, this, "블라인드 처리된 카페의 게시판을 자주가는 게시판으로 설정 시도", 44405, "카페 회원이 아닌 회원이 자주가는 게시판 설정 시도");
        z.x(44406, this, "권한이 없는 게시판을 자주가는 게시판으로 설정 시도", 44407, "자주가는 게시판으로 설정된 게시판의 개수가 100개를 초과함");
        z.x(44408, this, "자주가는 게시판으로 등록할 수 없는 게시판 유형", 44409, "동일게시판에 중복된 키워드가 있습니다.");
        z.x(44410, this, "키워드 등록개수가 100개를 초과하였습니다.", 0xAD7B, "키워드 시스템에서 알 수 없는 에러가 발생하였습니다.");
        z.x(44501, this, "본인의 글은 관심글 설정이 불가합니다.", 44502, "로그인 및 카페가입 후에 사용할 수 있습니다.");
        z.x(45002, this, "이미 등록한 게시판입니다.", 51000, "차단은 최대 30명까지 등록할 수 있습니다.");
        z.x(60000, this, "글 제목이 허용치 초과", 60001, "더 이상 답글을 달 수 없음");
        z.x(60002, this, "최대 답변 수 초과", 60003, "휴면카페에는 게시글을 작성할 수 없습니다.");
        z.x(60004, this, "제목에 태그를 사용할 수 없습니다.", 60005, "존재하지 않은 댓글에 대한 요청");
        z.x(60006, this, "삭제되었거나 존재하지 않는 게시물에 대한 요청", 60007, "삭제할 권한 없는 사용자의 삭제 시도");
        z.x(60008, this, "업로드팜 서버 상태 확인 요망", 60009, "일시적인 오류가 발생하였습니다.");
        z.x(60051, this, "삭제된 게시글입니다.", 60063, "파일 업로드 실패");
        z.x(60065, this, "일시적으로 블라인드 처리된 게시글입니다.", 60067, "더 이상 댓글을 작성할 수 없습니다.");
        z.x(60068, this, "검색이 지연되고 있습니다. 잠시 후 다시 이용해 주세요.", 60069, "이 게시글은 권리 침해로 접근금지된 글입니다.");
        z.x(60070, this, "선택한 댓글이 삭제되어 등록할 수 없습니다.", 60071, "검색하려는 닉네임이 너무 짧습니다.");
        z.x(60072, this, "블라인드 규제된 카페입니다.", 60073, "존재하지 않는 페이지를 요청하였습니다.");
        z.x(60074, this, "카페 서비스는 잠시 긴급 점검 중입니다.", 60013, "권한이 없습니다.");
        z.x(90100, this, "중복참여 할 수 없습니다.", 90101, "참여기간이 초과되어 참여할 수 없습니다.");
        z.x(60015, this, "게시물 쓰기에 실패하였습니다.", 20025, "권한이 없습니다.");
    }

    public boolean containsKey(Integer integer0) {
        return super.containsKey(integer0);
    }

    @Override
    public final boolean containsKey(Object object0) {
        return object0 instanceof Integer ? this.containsKey(((Integer)object0)) : false;
    }

    @Override
    public final boolean containsValue(Object object0) {
        return object0 instanceof String ? this.containsValue(((String)object0)) : false;
    }

    public boolean containsValue(String s) {
        return super.containsValue(s);
    }

    @Override
    public final Set entrySet() {
        return this.getEntries();
    }

    @Override
    public final Object get(Object object0) {
        return !(object0 instanceof Integer) ? null : this.get(((Integer)object0));
    }

    public String get(Integer integer0) {
        return (String)super.get(integer0);
    }

    public final String get(Object object0) {
        return object0 instanceof Integer ? this.get(((Integer)object0)) : null;
    }

    public Set getEntries() {
        return super.entrySet();
    }

    public Set getKeys() {
        return super.keySet();
    }

    @Override
    public final Object getOrDefault(Object object0, Object object1) {
        return !(object0 instanceof Integer) ? object1 : this.getOrDefault(((Integer)object0), ((String)object1));
    }

    public String getOrDefault(Integer integer0, String s) {
        return (String)super.getOrDefault(integer0, s);
    }

    public final String getOrDefault(Object object0, String s) {
        return object0 instanceof Integer ? this.getOrDefault(((Integer)object0), s) : s;
    }

    public int getSize() {
        return super.size();
    }

    public Collection getValues() {
        return super.values();
    }

    @Override
    public final Set keySet() {
        return this.getKeys();
    }

    @Override
    public final Object remove(Object object0) {
        return !(object0 instanceof Integer) ? null : this.remove(((Integer)object0));
    }

    public String remove(Integer integer0) {
        return (String)super.remove(integer0);
    }

    public final String remove(Object object0) {
        return object0 instanceof Integer ? this.remove(((Integer)object0)) : null;
    }

    public boolean remove(Integer integer0, String s) {
        return super.remove(integer0, s);
    }

    @Override
    public final boolean remove(Object object0, Object object1) {
        if(!(object0 instanceof Integer)) {
            return false;
        }
        return object1 instanceof String ? this.remove(((Integer)object0), ((String)object1)) : false;
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public final Collection values() {
        return this.getValues();
    }
}

