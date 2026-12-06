import java.time.*;

/**
 * Loan 도서 대출 정보를 관리하는 클래스
 *
 * @author (2023320035 윤효준)
 * @version (2026.11.23)
 */
public class Loan
{
    private LocalDate loanDate;   // 대출일시
    private LocalDate dueDate;    // 반납기한 (대출일로부터 14일 뒤)
    private User borrower;        // 대출자
    private Book borrowedBook;    // 대출도서

    /**
     * Loan 클래스의 객체 생성자
     * 
     * @param user 대출하는 이용자(User) 객체
     * @param book 대출되는 도서(Book) 객체
     */
    public Loan(User user, Book book)
    {
        this.loanDate = LocalDate.now();            // 현재 시스템 날짜를 대출일로 설정
        this.dueDate = loanDate.plusDays(14);       // 대출일로부터 14일 후를 반납기한으로 설정
        this.borrower = user;                       // 대출자 연결
        this.borrowedBook = book;                   // 대출도서 연결

        user.loanData.add(this);                    //이용자의 대출 목록에 현재 Loan 객체 추가
        book.loanData = this;                       //도서 객체와 현재 Loan 객체의 링크 연결
    }

    /**
     * display - 대출 정보를 화면에 출력하는 메소드
     */
    public void display()
    {
        borrower.display();                              //대출한 이용자의 정보 출력
        borrowedBook.display();                          //대출된 도서의 정보 출력
        System.out.println("대출일시: " + loanDate);      //대출 날짜 출력
        System.out.println("반납기한: " + dueDate);       //반납기한 출력
    }

    /**
     * findUser - 대출 객체와 링크된 이용자 객체를 찾아 리턴해주는 메소드
     *
     * @return  borrower 링크된 이용자 객체
     */
    public User findUser()
    {
        return borrower;              //현재 Loan 객체와 연결된 이용자 객체 반환
    }

    /**
     * deleteLink - 이용자 객체와 책 객체와의 링크를 삭제하는 메소드
     */
    public void deleteLink()
    {
        this.borrower = null;              //Loan에서 이용자 객체로의 링크의 해제
        this.borrowedBook = null;          //Loan에서 도서 객체로의 링크 해제
    }

    /**
     * getLoanDate - 대출일시를 리턴해주는 메소드
     *
     * @return loanDate 대출일시
     */
    public LocalDate getLoanDate()
    {
        return loanDate;            //저장된 대출 날짜 반환
    }
}