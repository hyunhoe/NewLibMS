/**
 * Book 책에 대한 클래스
 *
 * @author (2023320018_김현중)
 * @version (2026.11.23)
 */
public class Book
{
    private String title;            // 책 제목
    private String author;           // 저자
    private String bookID;           // 책 등록번호
    Loan loanData;                   // 대출 정보(대출 중이 아니면 null)

    /**
     * Book - 클래스의 객체 생성자
     *
     * @param title 제목
     * @param author 저자
     * @param bookID 책 등록번호
     */
    public Book(String title, String author, String bookID)
    {
        this.title = title;           //전달받은 책 제목 저장
        this.author = author;         //전달받은 저자 저장
        this.bookID = bookID;         //전달받은 책 등록번호 저장
        this.loanData = null;         //초기 상태를 대출 가능 상태로 설정
    }

    /**
     * getBookID - private 필드인 책 등록번호를 반환하는 메소드
     * 
     * @return bookID 책 등록번호
     */
    public String getBookID()
    {
        return bookID;                 //책 등록번호 반환
    }

    /**
     * display - 책 정보를 화면에 출력하는 메소드
     */
    public void display()
    {
        System.out.println("책 제목: " + title);      //책 제목 출력
        System.out.println("저자: " + author);       //저자 출력
        System.out.println("책 등록번호: " + bookID);      //책 등록번호 출력
    }

    /**
     * check - 책의 대출 가능 여부를 확인하는 메소드
     *
     * @return 대출 가능하면 true, 대출 중이면 false
     */
    public boolean check()
    {
        boolean resultBook = (loanData == null);        //대출 객체와의 링크 존재 여부 검사
        return resultBook;                              //책의 대출 가능 여부 반환
    }

    /**
     * findLoan - 책 객체와 링크된 대출 객체를 찾아 리턴해주는 메소드
     *
     * @return  loanData 링크된 대출 객체
     */
    public Loan findLoan()
    {
        return loanData;            // 책 객체와 연결된 대출 객체 반환
    }

    /**
     * deleteLink - 대출 객체와의 링크를 삭제하는 메소드
     *
     */
    public void deleteLink()
    {
        this.loanData = null;       //대출 객체와의 링크 해제
    }
}