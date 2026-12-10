import java.util.List;
import java.util.Scanner;   // Todo : 추후 util.*;으로 통합 가능할 듯
import java.util.ArrayList;

public class ComputerNetwork // 사용자명과 자산관련 메서드를 실행시킬 클래스
{
    private String name = ""; // 이름
    private int property = 1; // 자산

    List<String> namelist = new ArrayList<>(); // 사용자명 담을 리스트
    List<Integer> propertylist = new ArrayList<>();

    public ComputerNetwork(String name, int property)
    {
        this.name = name;
        this.property = property;
        namelist.add(name);
        propertylist.add(property);
    }

    public void registerAsset() // 자산 등록
    {
        System.out.println("자산 등록");
    }

    public void modifyAsset() // 자산 수정
    {
        System.out.println("자산 수정");
    }

    public void deleteAsset() // 자산 삭제
    {
        System.out.println("자산 삭제");
    }

    public void checkAssetList() // 자산 목록 조회
    {
        System.out.println("자산 목록 조회");
    }

    public void researchAssetList() // 자산 목록 검색 ==> ???
    {
        System.out.println("자산 목록 검색"); // 자산 목록 검색 ==> 이게 뭐에요 ? ?
    }

    public void assignAssetByUser() // 사용자별 자산 배정
    {
        System.out.println("사용자별 자산 배정");
    }

    public void retrieveAssetByUser()
    {
        System.out.println("사용자별 자산 회수");
    }

    /*public void int setName() // 성함 저장하는 메서드
    {
        System.out.println("입력받은 매개변수로 리스트에 성함 저장할 것");
        //list.add(매개변수);
    }

    public void int setID() // 식별 ID 저장하는 메서드
    {
        System.out.println("입력받은 매개변수로 리스트에 식별 ID 저장할 것");
        //list.add(매개변수);
    }

     */
}

