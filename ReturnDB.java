import java.util.*;

/**
 * ReturnDB 반납 객체를 저장하는 클래스
 *
 * @author ()
 * @version (2026.11.29)
 */
public class ReturnDB
{
    private ArrayList<Return> returnDB; // ArrayList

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
    public void save(Return returnRecord)
    {
        this.returnDB.add(returnRecord);
    }
}