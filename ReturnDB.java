import java.util.*;

/**
 * ReturnDB 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class ReturnDB
{
    private ArrayList<Return> returnDB;

    /**
     * ReturnDB 클래스의 객체 생성자
     */
    public ReturnDB()
    {
        this.returnDB = new ArrayList<Return>();
    }

    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void save(Return BookReturn)
    {
        this.returnDB.add(BookReturn);
    }
}