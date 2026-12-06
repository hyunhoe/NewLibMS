import java.util.*;

/**
 * UserDB 도서관 이용자 데이터베이스 관리하는 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.11.30)
 */
public class UserDB
{
    private TreeSet<User> userDB; // TreeSet (학번 stID 기준 오름차순 정렬)

    /**
     * UserDB 객체 생성자
     * 학번(stID)을 기준으로 오름차순 정렬되는 TreeSet을 초기화합니다.
     */
    public UserDB()
    {
        userDB = new TreeSet<User>((u1, u2) -> u1.getStID().compareTo(u2.getStID()));   //학번 기준 오름차순 정렬
    }

    /**
     * search - 학번으로 등록된 이용자를 검색하는 메소드
     *
     * @param stID 이용자의 학번
     * @return 동일한 학번 존재 시 user 반환, 없을 시 null 반환
     */
    public User search(String stID)
    {
        for(User user : userDB){                //이용자DB에서 User 객체를 하나씩 꺼냄
            if(stID.equals(user.getStID())){    //전달받은 학번과 이용자의 학번 비교
                return user;                    //동일한 학번을 가진 이용자 객체 반환
            }                                   
        }
        return null;                            //동일한 학번이 존재하지 않으면 null반환
    }

    /**
     * save - 신규 이용자 객체를 이용자DB에 저장하는 메소드
     *
     * @param user 저장할 이용자 객체
     */
    public void save(User user)
    {
        userDB.add(user);                       //이용자DB에 신규 이용자 객체 저장
    }
}