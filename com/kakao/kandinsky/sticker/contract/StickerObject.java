package com.kakao.kandinsky.sticker.contract;

import D8.e;
import D8.l;
import com.kakao.kandinsky.sticker.R.drawable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0010 \n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001D\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001A\u0004\b\b\u0010\tR\u001A\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000B\u0010\u0007R)\u0010\u000F\u001A\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000E0\f8\u0006¢\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerObject;", "", "<init>", "()V", "LD8/e;", "Lcom/kakao/kandinsky/sticker/contract/StickerGroup;", "groupList", "LD8/e;", "getGroupList", "()LD8/e;", "Lcom/kakao/kandinsky/sticker/contract/StickerItem;", "itemList", "", "", "", "itemMap", "Ljava/util/Map;", "getItemMap", "()Ljava/util/Map;", "Group", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class StickerObject {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerObject$Group;", "", "groupName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getGroupName", "()Ljava/lang/String;", "Friends1", "Niniz", "Friends2", "Face", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Group extends Enum {
        private static final a $ENTRIES;
        private static final Group[] $VALUES;
        public static final enum Group Face;
        public static final enum Group Friends1;
        public static final enum Group Friends2;
        public static final enum Group Niniz;
        private final String groupName;

        private static final Group[] $values() [...] // Inlined contents

        static {
            Group.Friends1 = new Group("Friends1", 0, "friends1");
            Group.Niniz = new Group("Niniz", 1, "niniz");
            Group.Friends2 = new Group("Friends2", 2, "friends2");
            Group.Face = new Group("Face", 3, "face");
            Group[] arr_stickerObject$Group = {Group.Friends1, Group.Niniz, Group.Friends2, Group.Face};
            Group.$VALUES = arr_stickerObject$Group;
            A.checkNotNullParameter(arr_stickerObject$Group, "entries");
            Group.$ENTRIES = new EnumEntriesList(arr_stickerObject$Group);
        }

        private Group(String s, int v, String s1) {
            super(s, v);
            this.groupName = s1;
        }

        public static a getEntries() {
            return Group.$ENTRIES;
        }

        public final String getGroupName() {
            return this.groupName;
        }

        public static Group valueOf(String s) {
            return (Group)Enum.valueOf(Group.class, s);
        }

        public static Group[] values() {
            return (Group[])Group.$VALUES.clone();
        }
    }

    public static final int $stable;
    public static final StickerObject INSTANCE;
    private static final e groupList;
    private static final e itemList;
    private static final Map itemMap;

    static {
        StickerObject.INSTANCE = new StickerObject();
        StickerObject.groupList = D8.a.persistentListOf(new StickerGroup[]{new StickerGroup(Group.Friends1.getGroupName(), drawable.menu_friends1, drawable.menu_friends1_on, null, 8, null), new StickerGroup(Group.Niniz.getGroupName(), drawable.menu_niniz, drawable.menu_niniz_on, null, 8, null), new StickerGroup(Group.Friends2.getGroupName(), drawable.menu_friends2, drawable.menu_friends2_on, null, 8, null), new StickerGroup(Group.Face.getGroupName(), drawable.menu_face, drawable.menu_face_on, StickerSizeType.Small)});
        l l0 = D8.a.persistentListOf(new StickerItem[]{new StickerItem(Group.Friends1.getGroupName(), "001", "도착한 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "002", "손인사 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "003", "눈하트 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "004", "하트 쏟는 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "005", "라이언 탬버린 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "006", "무지와 도는 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "007", "응원하는 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "008", "경례하는 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "009", "궁금한 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "010", "부끄러운 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "011", "공 미는 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "012", "슬픈 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "013", "먹는 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "014", "웃는 어피치 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "015", "난동 부리는 어피치 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "016", "머리 긁는 어피치 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "017", "놀라는 어피치 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "018", "콘 쓰다듬는 무지 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "019", "연주하는 무지, 콘 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "020", "박수치는 튜브 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "021", "당황한 튜브 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "022", "놀라는 네오 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "023", "빛나는 프로도 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "024", "부비는 라이언 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "025", "손인사 프로도 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "026", "춤추는 제이지 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "027", "반가운 무지, 콘 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "028", "하트 뿅 어피치 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "029", "슬픈 무지, 콘 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "030", "폭소하는 무지, 콘 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "031", "윙크하는 네오 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "032", "엄지척 튜브 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "033", "토라진 네오 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "034", "지친 제이지 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "035", "우는 어피치 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "036", "음흉한 네오 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "037", "NO 무지, 콘 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "038", "빈정상한 프로도 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "039", "비는 튜브 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "040", "화난 프로도 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "041", "부끄러운 무지, 콘 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "042", "기분좋은 프로도 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "043", "고마운 네오 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "044", "졸린 어피치 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "045", "화난 네오 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "046", "놀란 제이지 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "047", "지루한 콘 이모티콘"), new StickerItem(Group.Friends1.getGroupName(), "048", "비웃는 네오 이모티콘"), new StickerItem(Group.Niniz.getGroupName(), "001", "기분좋은 스카피 버튼"), new StickerItem(Group.Niniz.getGroupName(), "002", "인사하는 팬다 주니어"), new StickerItem(Group.Niniz.getGroupName(), "003", "우는 스카피"), new StickerItem(Group.Niniz.getGroupName(), "004", "춤추는 케로, 베로니"), new StickerItem(Group.Niniz.getGroupName(), "005", "뽀뽀 받는 앙몬드"), new StickerItem(Group.Niniz.getGroupName(), "006", "나른한 죠르디"), new StickerItem(Group.Niniz.getGroupName(), "007", "경악하는 케로, 베로니"), new StickerItem(Group.Niniz.getGroupName(), "008", "기분좋은 콥, 빠냐"), new StickerItem(Group.Niniz.getGroupName(), "009", "폭소하는 팬다 주니어"), new StickerItem(Group.Niniz.getGroupName(), "010", "감사한 스카피"), new StickerItem(Group.Niniz.getGroupName(), "011", "화난 앙몬드"), new StickerItem(Group.Niniz.getGroupName(), "012", "OK 팬다 주니어"), new StickerItem(Group.Niniz.getGroupName(), "013", "힘내 케로, 베로니"), new StickerItem(Group.Niniz.getGroupName(), "014", "사랑에 빠진 죠르디"), new StickerItem(Group.Niniz.getGroupName(), "015", "분위기 잡는 콥"), new StickerItem(Group.Niniz.getGroupName(), "016", "놀라는 스카피"), new StickerItem(Group.Niniz.getGroupName(), "017", "지친 팬다 주니어"), new StickerItem(Group.Niniz.getGroupName(), "018", "죄송한 스카피"), new StickerItem(Group.Niniz.getGroupName(), "019", "나른한 앙몬드"), new StickerItem(Group.Niniz.getGroupName(), "020", "궁금한 팬다 주니어"), new StickerItem(Group.Niniz.getGroupName(), "021", "부끄러운 앙몬드"), new StickerItem(Group.Niniz.getGroupName(), "022", "연주하는 콥, 빠냐"), new StickerItem(Group.Niniz.getGroupName(), "023", "촛불든 케로, 베로니"), new StickerItem(Group.Niniz.getGroupName(), "024", "급한 죠르디"), new StickerItem(Group.Niniz.getGroupName(), "025", "죠르디"), new StickerItem(Group.Niniz.getGroupName(), "026", "부탁하는 콥, 빠냐"), new StickerItem(Group.Niniz.getGroupName(), "027", "파도타는 앙몬드"), new StickerItem(Group.Niniz.getGroupName(), "028", "사랑에 빠진 팬다 주니어"), new StickerItem(Group.Niniz.getGroupName(), "029", "좌절한 앙몬드"), new StickerItem(Group.Niniz.getGroupName(), "030", "노력하는 죠르디"), new StickerItem(Group.Niniz.getGroupName(), "031", "굽신거리는 스카피"), new StickerItem(Group.Niniz.getGroupName(), "032", "맞는 콥"), new StickerItem(Group.Niniz.getGroupName(), "033", "아픈 케로, 베로니"), new StickerItem(Group.Niniz.getGroupName(), "034", "외면하는 스카피"), new StickerItem(Group.Niniz.getGroupName(), "035", "하이파이브하는 케로, 베로니"), new StickerItem(Group.Niniz.getGroupName(), "036", "연주하는 죠르디"), new StickerItem(Group.Niniz.getGroupName(), "037", "손드는 케로, 베로니"), new StickerItem(Group.Niniz.getGroupName(), "038", "너를 위해 죠르디"), new StickerItem(Group.Niniz.getGroupName(), "039", "놀란 앙몬드"), new StickerItem(Group.Niniz.getGroupName(), "040", "경례하는 팬다 주니어"), new StickerItem(Group.Niniz.getGroupName(), "041", "어쩌라고 앙몬드"), new StickerItem(Group.Niniz.getGroupName(), "042", "헤롱헤롱 빠냐"), new StickerItem(Group.Niniz.getGroupName(), "043", "박수치는 죠르디"), new StickerItem(Group.Niniz.getGroupName(), "044", "지친 콥"), new StickerItem(Group.Niniz.getGroupName(), "045", "슬픈 팬다 주니어"), new StickerItem(Group.Niniz.getGroupName(), "046", "사랑 전하는 앙몬드"), new StickerItem(Group.Niniz.getGroupName(), "047", "심각한 콥, 빠냐"), new StickerItem(Group.Niniz.getGroupName(), "048", "졸린 조르디"), new StickerItem(Group.Friends2.getGroupName(), "001", "도착한 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "002", "손인사 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "003", "눈하트 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "004", "하트 쏟는 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "005", "라이언 탬버린 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "006", "무지와 도는 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "007", "응원하는 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "008", "경례하는 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "009", "궁금한 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "010", "부끄러운 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "011", "공 미는 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "012", "슬픈 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "013", "먹는 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "014", "웃는 어피치 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "015", "난동 부리는 어피치 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "016", "머리 긁는 어피치 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "017", "놀라는 어피치 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "018", "콘 쓰다듬는 무지 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "019", "연주하는 무지, 콘 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "020", "박수치는 튜브 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "021", "당황한 튜브 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "022", "놀라는 네오 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "023", "빛나는 프로도 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "024", "부비는 라이언 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "025", "손인사 프로도 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "026", "춤추는 제이지 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "027", "반가운 무지, 콘 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "028", "하트 뿅 어피치 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "029", "슬픈 무지, 콘 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "030", "폭소하는 무지, 콘 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "031", "윙크하는 네오 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "032", "엄지척 튜브 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "033", "토라진 네오 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "034", "지친 제이지 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "035", "우는 어피치 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "036", "음흉한 네오 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "037", "NO 무지, 콘 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "038", "빈정상한 프로도 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "039", "비는 튜브 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "040", "화난 프로도 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "041", "부끄러운 무지, 콘 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "042", "기분좋은 프로도 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "043", "고마운 네오 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "044", "졸린 어피치 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "045", "화난 네오 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "046", "놀란 제이지 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "047", "지루한 콘 이모티콘"), new StickerItem(Group.Friends2.getGroupName(), "048", "비웃는 네오 이모티콘"), new StickerItem(Group.Face.getGroupName(), "001", "사랑에 빠진 프로도"), new StickerItem(Group.Face.getGroupName(), "002", "웃는 프로도"), new StickerItem(Group.Face.getGroupName(), "003", "놀라는 프로도"), new StickerItem(Group.Face.getGroupName(), "004", "그늘진 프로도"), new StickerItem(Group.Face.getGroupName(), "005", "당황한 프로도"), new StickerItem(Group.Face.getGroupName(), "006", "우는 프로도"), new StickerItem(Group.Face.getGroupName(), "007", "부끄러운 네오"), new StickerItem(Group.Face.getGroupName(), "008", "윙크하는 네오"), new StickerItem(Group.Face.getGroupName(), "009", "쑥스러운 네오"), new StickerItem(Group.Face.getGroupName(), "010", "앙칼진 네오"), new StickerItem(Group.Face.getGroupName(), "011", "화난 네오"), new StickerItem(Group.Face.getGroupName(), "012", "기분 나쁜 네오"), new StickerItem(Group.Face.getGroupName(), "013", "상심한 튜브"), new StickerItem(Group.Face.getGroupName(), "014", "미소 짓는 튜브"), new StickerItem(Group.Face.getGroupName(), "015", "폭소하는 튜브"), new StickerItem(Group.Face.getGroupName(), "016", "퀭한 튜브"), new StickerItem(Group.Face.getGroupName(), "017", "화난 튜브"), new StickerItem(Group.Face.getGroupName(), "018", "토라진 어피치"), new StickerItem(Group.Face.getGroupName(), "019", "우는 어피치"), new StickerItem(Group.Face.getGroupName(), "020", "사랑에 빠진 어피치"), new StickerItem(Group.Face.getGroupName(), "021", "퀭한 어피치"), new StickerItem(Group.Face.getGroupName(), "022", "그늘진 어피치"), new StickerItem(Group.Face.getGroupName(), "023", "부끄러운 어피치"), new StickerItem(Group.Face.getGroupName(), "024", "기분 좋은 무지"), new StickerItem(Group.Face.getGroupName(), "025", "웃는 무지"), new StickerItem(Group.Face.getGroupName(), "026", "엄지척 무지"), new StickerItem(Group.Face.getGroupName(), "027", "슬픈 무지"), new StickerItem(Group.Face.getGroupName(), "028", "기분 나쁜 무지"), new StickerItem(Group.Face.getGroupName(), "029", "우는 무지"), new StickerItem(Group.Face.getGroupName(), "030", "눈물나게 웃는 제이지"), new StickerItem(Group.Face.getGroupName(), "031", "부끄러운 제이지"), new StickerItem(Group.Face.getGroupName(), "032", "홍조 띈 제이지"), new StickerItem(Group.Face.getGroupName(), "033", "스웩있는 제이지"), new StickerItem(Group.Face.getGroupName(), "034", "퀭한 제이지"), new StickerItem(Group.Face.getGroupName(), "035", "웃는 무지, 콘"), new StickerItem(Group.Face.getGroupName(), "036", "손 흔드는 무지, 콘"), new StickerItem(Group.Face.getGroupName(), "037", "놀라는 무지, 콘"), new StickerItem(Group.Face.getGroupName(), "038", "엄지척 무지, 콘"), new StickerItem(Group.Face.getGroupName(), "039", "기분 상한 무지, 콘"), new StickerItem(Group.Face.getGroupName(), "040", "눈치 보는 무지, 콘"), new StickerItem(Group.Face.getGroupName(), "041", "허탈한 무지, 콘"), new StickerItem(Group.Face.getGroupName(), "042", "분노한 어피치"), new StickerItem(Group.Face.getGroupName(), "043", "호기심 어린 어피치"), new StickerItem(Group.Face.getGroupName(), "044", "피식하는 어피치"), new StickerItem(Group.Face.getGroupName(), "045", "웃음 짓는 어피치"), new StickerItem(Group.Face.getGroupName(), "046", "긴장한 어피치"), new StickerItem(Group.Face.getGroupName(), "047", "우는 어피치"), new StickerItem(Group.Face.getGroupName(), "048", "당황한 어피치"), new StickerItem(Group.Face.getGroupName(), "049", "손인사하는 제이지"), new StickerItem(Group.Face.getGroupName(), "050", "부끄러운 제이지"), new StickerItem(Group.Face.getGroupName(), "051", "윙크하는 제이지"), new StickerItem(Group.Face.getGroupName(), "052", "궁금한 제이지"), new StickerItem(Group.Face.getGroupName(), "053", "기분 상한 제이지"), new StickerItem(Group.Face.getGroupName(), "054", "우는 제이지"), new StickerItem(Group.Face.getGroupName(), "055", "엄지척 프로도"), new StickerItem(Group.Face.getGroupName(), "056", "홍조 띈 프로도"), new StickerItem(Group.Face.getGroupName(), "057", "잘 생긴 프로도"), new StickerItem(Group.Face.getGroupName(), "058", "쉿 하는 프로도"), new StickerItem(Group.Face.getGroupName(), "059", "무표정 프로도"), new StickerItem(Group.Face.getGroupName(), "060", "지친 프로도"), new StickerItem(Group.Face.getGroupName(), "061", "한숨 쉬는 프로도"), new StickerItem(Group.Face.getGroupName(), "062", "부끄러운 네오"), new StickerItem(Group.Face.getGroupName(), "063", "OK 네오"), new StickerItem(Group.Face.getGroupName(), "064", "폭소하는 네오"), new StickerItem(Group.Face.getGroupName(), "065", "머리 긁는 네오"), new StickerItem(Group.Face.getGroupName(), "066", "우는 네오"), new StickerItem(Group.Face.getGroupName(), "067", "째려보는 네오"), new StickerItem(Group.Face.getGroupName(), "068", "덜덜 떠는 네오"), new StickerItem(Group.Face.getGroupName(), "069", "화난 튜브"), new StickerItem(Group.Face.getGroupName(), "070", "졸린 튜브"), new StickerItem(Group.Face.getGroupName(), "071", "지목하는 튜브"), new StickerItem(Group.Face.getGroupName(), "072", "당황한 튜브"), new StickerItem(Group.Face.getGroupName(), "073", "똑똑한 튜브"), new StickerItem(Group.Face.getGroupName(), "074", "폭소하는 튜브")});
        StickerObject.itemList = l0;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: l0) {
            String s = ((StickerItem)object0).getGroupName();
            Object object1 = linkedHashMap0.get(s);
            if(object1 == null) {
                object1 = new ArrayList();
                linkedHashMap0.put(s, object1);
            }
            ((List)object1).add(object0);
        }
        StickerObject.itemMap = linkedHashMap0;
        StickerObject.$stable = 8;
    }

    private StickerObject() {
        super();
    }

    public final e getGroupList() {
        return StickerObject.groupList;
    }

    public final Map getItemMap() {
        return StickerObject.itemMap;
    }
}

