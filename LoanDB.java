import java.util.*;

/**
 * LoanDB 대출 객체를 저장하는 클래스
 *
 * @author (2024320014 박동해)
 * @version (2026.11.23)
 */
public class LoanDB {
    private ArrayList<Loan> loanDB; // 대출 기록 데이터베이스

    /**
     * LoanDB 클래스의 객체 생성자
     */
    public LoanDB()
    {
        this.loanDB = new ArrayList<Loan>(); //대출 객체를 저장할 ArrayList생성
    }

    /**
     * save - 대출 정보를 저장하는 메소드
     * 
     * @param loan 새로 추가할 대출 객체(Loan)
     */
    public void save(Loan loan)
    {
        this.loanDB.add(loan); //전달받은 Loan객체를 LoanDB에 추가
    }

    /**
     * removeLoan - 대출 객체를 삭제하는 메소드
     *
     * @param loan 대출 객체
     */
    public void removeLoan(Loan loan)
    {
        loanDB.remove(loan);  //전달 받은 Loan 객체를 LoanDB에서 삭제
    }
}