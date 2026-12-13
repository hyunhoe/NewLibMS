import java.util.*;
import java.time.*;

/**
 * NewLibMS 도서관 관리 시스템의 메인 제어 클래스
 * 이용자 등록, 도서 등록, 도서 대출 및 반납의 전체 흐름을 제어합니다.
 *
 * @author (2023320026_손상우)
 * @version (2026.11.30)
 */
public class NewLibMS
{
    private String name;            // 시스템 이름
    private UserDB userDB;          // 이용자 데이터베이스
    private BookDB bookDB;          // 도서 데이터베이스
    private LoanDB loanDB;          // 대출 기록 데이터베이스
    private ReturnDB returnDB;      // 반납 기록 데이터베이스

    /**
     * NewLibMS 객체 생성자
     * 시스템 이름을 설정하고 각 데이터베이스(UserDB, BookDB, LoanDB, ReturnDB)를 초기화합니다.
     */
    public NewLibMS()
    {
        this.name = "NewLibrary";
        this.userDB = new UserDB();
        this.bookDB = new BookDB();
        this.loanDB = new LoanDB();
        this.returnDB = new ReturnDB();
    }

    /**
     * 신규 이용자 등록 기능
     * 중복 학번 여부를 확인한 후 신규 이용자를 생성하여 UserDB에 저장합니다.
     * 
     * @param stID 이용자 학번
     * @param name 이용자 이름
     */
    public void registerUser(String stID, String name)
    {
        // 1. 학번 중복 확인
        if (userDB.search(stID) != null) {
            System.out.println("이미 등록된 학번입니다.");
            return;
        }
        // 2. 신규 이용자 객체 생성 및 DB 저장
        User newUser = new User(stID, name);
        userDB.save(newUser);
        System.out.println(name + " 이용자가 성공적으로 등록되었습니다.");
    }

    /**
     * 신규 책 등록 기능
     * BookDB에서 자동으로 도서 등록번호를 발급받아 신규 도서를 생성하고 저장합니다.
     * 
     * @param title 책 제목
     * @param author 저자
     */
    public void registerBook(String title, String author)
    {
        // 1. 자동 도서 등록번호 발급
        String generatedBookID = bookDB.getGenerateBookID();
        // 2. 신규 도서 객체 생성 및 DB 저장
        Book newBook = new Book(title, author, generatedBookID);
        bookDB.save(newBook);
        System.out.println("도서 '" + title + "' 등록이 완료되었습니다. (등록번호: " + generatedBookID + ")");
    }

    /**
     * 책 대출 기능
     * 이용자와 책의 존재 여부 및 대출 가능 조건(책 대출 중 여부, 이용자 최대 3권 제한)을 확인한 뒤 대출을 처리합니다.
     * 
     * @param stID 이용자 학번
     * @param bookID 대출할 도서 등록번호
     */
    public void borrowBook(String stID, String bookID)
    {
        // 1. 책 및 이용자 검색
        Book book = bookDB.search(bookID);
        User user = userDB.search(stID);

        // 2. 1차 alt: 이용자 및 책 존재 여부(null) 확인 후 정보 출력
        if (user == null) {
            System.out.println("이용자를 찾을 수 없음!");
            return;
        } else if (book == null) {
            System.out.println("책을 찾을 수 없음!");
            return;
        } else {
            book.display();
            user.display();
        }

        // 3. 책 및 이용자의 대출 가능 여부 확인
        boolean resultBook = book.check();
        boolean resultUser = user.check();

        // 4. 2차 alt: 조건별 안내 메시지 출력 및 대출 불가 시 종료
        if ((resultBook == false) && (resultUser == false)) {
            System.out.println("해당 책은 대출중! & 이용자는 3권까지만 대출 가능! 따라서 대출이 불가능합니다");
            return;
        } else if ((resultBook == true) && (resultUser == false)) {
            System.out.println("책 대출가능! & 이용자는 3권까지만 대출 가능! 따라서 대출이 불가능합니다");
            return;
        } else if ((resultBook == false) && (resultUser == true)) {
            System.out.println("해당 책은 대출중! & 이용자 대출 가능! 따라서 대출이 불가능합니다");
            return;
        } else {
            System.out.println("책 대출가능! & 이용자 대출 가능!");
        }

        // 5. 대출 객체 생성 (User 및 Book과 양방향 링크 연결)
        Loan loan = new Loan(user, book);

        // 6. 대출 확인증(대출 정보와 대출 권수 출력)
        System.out.println("\n=== 대출 확인증 ===");
        loan.display();

        System.out.println("현재 총 대출 권수: " + user.loanData.size() + "권");
        System.out.println("===================");
        
        // 7. loanDB에 대출 객체 저장
        loanDB.save(loan);
    }

    /**
     * 책 반납 기능
     * 책의 존재 여부 및 현재 대출 중 상태를 확인한 뒤, 기존 대출 객체의 링크를 모두 해제하고 반납 기록을 생성·저장합니다.
     *
     * @param bookID 반납하려는 도서의 등록번호
     */
    public void returnBook(String bookID)
    {
        // 1. 책 검색 및 1차 alt(존재 여부 확인)
        Book book = bookDB.search(bookID);

        if (book == null) {
            System.out.println("책을 찾을 수 없음!");
            return;
        } else {
            book.display();
        }

        // 2. 반납 가능 여부 확인 및 2차 alt(대출 중 상태 확인)
        boolean resultBook = book.check();
        if (resultBook == true) {
            System.out.println("대출 중이 아닌 책, 책 반납 불가능!");
            return;
        } else {
            System.out.println("책 반납 가능!");
        }

        // 3. Book 객체와 링크된 기존 Loan 객체 조회
        Loan temporaryLoan = book.findLoan();
        // 4. Loan 객체와 링크된 대출자(User) 객체 조회
        User user = temporaryLoan.findUser();
        // 5. Book 객체의 Loan 링크 삭제
        book.deleteLink();
        // 6. Loan 객체 내부 User와 Book을 null로 초기화하여 링크 삭제
        temporaryLoan.deleteLink();
        // 7. User 객체의 대출 목록에서 해당 Loan 링크 삭제
        user.deleteLink(temporaryLoan);
        // 8. LoanDB에서 완료된 Loan 객체 삭제
        loanDB.removeLoan(temporaryLoan);
        // 9. 대출일과 학번을 반환 받아 저장
        LocalDate LoanDate = temporaryLoan.getLoanDate();
        String stID = user.getStID();
        // 10. 반납 기록(Return) 객체 생성
        Return returnRecord = new Return(LoanDate,stID, bookID);
        // 11. 반납 확인증(반납 정보) 및 잔여 대출 권수 출력
        System.out.println("\n=== 반납 확인증 ===");
        returnRecord.display();
        System.out.println("현재 총 대출 권수: " + user.loanData.size() + "권");
        System.out.println("===================");
        // 12. 반납 기록을 ReturnDB에 저장
        returnDB.save(returnRecord);        
    }

    /**
     * displayBooksForLoan - 대출 가능한 책 출력
     */
    public void displayBooksForLoan()
    {
        bookDB.displayBooksForLoan();
    }
    
    /**
     * displayBooksOnLoan - 대출 중인 책 출력
     */
    public void displayBooksOnLoan()
    {
        bookDB.displayBooksOnLoan();
    }
}