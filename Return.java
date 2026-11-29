import java.time.*;

/**
 * Return 반납 정보를 관리하는 클래스
 *
 * @author ()
 * @version (2026.11.29)
 */
public class Return
{
    private User returner;           //반납자
    private Book returnedBook;       //반납도서
    private LocalDate loanDate;      //대출일시
    private LocalDate returnDate;    //반납일시

    /**
     * Return 클래스의 객체 생성자
     */
    public Return(User user, Book book, LocalDate loanDate)
    {
        this.returner = user;
        this.returnedBook = book;
        this.loanDate = loanDate;
        this.returnDate = LocalDate.now();
    }

    /**
     * display - 반납 정보를 화면에 출력하는 메소드
     */
    public void display()
    {
        returner.display();
        returnedBook.display();
        System.out.println("대출일시: " + loanDate);
        System.out.println("반납일시: " + returnDate);
    }
}