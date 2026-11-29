import java.time.*;
<<<<<<< HEAD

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
=======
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
     * display - 반납 정보를 화면에 출력하는 메소드
     */
    public void display()
    {
        System.out.println("대출일시: " + loanDate);
        System.out.println("반납일시: " + returnDate);
        System.out.println("학번: " + stID);
        System.out.println("책ID: " + bookID);
>>>>>>> 9f5cc9c20dbd2aeb7929fa11540dd1df94776a99
    }
}