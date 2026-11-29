import java.time.*;

/**
 * Return 도서 반납 정보를 관리하는 클래스
 *
 * @author (2023320023 이현회)
 * @version (2026.11.29)
 */
public class Return
{
    private LocalDate loanDate;
    private LocalDate returnDate;
    private String stID;
    private String bookID;

    /**
     * Return 클래스의 객체 생성자
     * 
     * @param loanDate 반납하려는 책의 대출 일시
     * @param stID 반납하는 User의 stID
     * @param bookID 반납하는 Book의 bookID
     */
    public Return(LocalDate loanDate, String stID, String bookID)
    {
        this.loanDate = loanDate;
        this.returnDate = LocalDate.now();
        this.stID = stID;
        this.bookID = bookID;
    }

    /**
     * getLoanDate - 대출일시를 리턴해주는 메소드
     *
     * @return  loanDate 대출일시
     */
    public LocalDate getLoanDate()
    {
        return loanDate;
    }

    /**
     * display - 반납 정보를 화면에 출력하는 메소드
     */
    public void display()
    {
        System.out.println("대출일시: " + loanDate);
        System.out.println("반납일시: " + returnDate);
        System.out.println("학번: " + stID);
        System.out.println("책ID: " + bookID);
    }
}