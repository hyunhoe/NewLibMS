import java.util.*;

/**
 * BookDB 책 정보를 저장하고 검색 하는 클래스
 *
 * @author (2023320018_김현중)
 * @version (2026.11.30)
 */
public class BookDB
{
    private TreeSet<Book> bookDB; // TreeSet (bookID 오름차순 정렬)
    private int nextID;           // 자동 도서 등록번호 발급용 순번 카운터

    /**
     * BookDB 객체 생성자
     * 도서 저장소(TreeSet)를 초기화하고, 시작 등록번호를 1로 설정합니다.
     */
    public BookDB()
    {
        bookDB = new TreeSet<Book>((b1, b2) -> b1.getBookID().compareTo(b2.getBookID()));
        this.nextID = 1;
    }

    /**
     * getGenerateBookID - 새로운 도서 등록번호를 자동으로 생성하고 반환하는 메소드
     * ("B000001" ~ "B999999" 형식으로 순차 발급)
     *
     * @return 자동 생성된 책 등록번호
     */
    public String getGenerateBookID()
    {
        return String.format("B%06d", nextID++); //B로 시작하는 BookID생성
    }

    /**
     * search - 책 등록번호로 책을 검색하는 메소드
     *
     * @param bookID 책 등록번호
     * @return 검색하면 책, 없으면 null
     */
    public Book search(String bookID)
    {
        for(Book book : bookDB){
            if(book.getBookID().equals(bookID)){
                return book;
            }
        }
        return null;
    }

    /**
     * save - 신규 책을 목록에 저장하는 메소드
     *
     * @param book 저장할 책 객체
     */
    public void save(Book book)
    {
        bookDB.add(book);
    }
    
    /**
     * displayBooksForLoan - 대출 가능한 책 화면에 출력
     */
    public void displayBooksForLoan()
    {
        boolean anyBooksForLoan = false;
        
        Iterator<Book> it = bookDB.iterator();
        while(it.hasNext()){
            Book book = it.next();
            boolean resultBook = book.check();
            if(resultBook == true){
                    book.display();
                    System.out.println();
                    anyBooksForLoan = true;
            }
        }
            
        if(anyBooksForLoan == false){
            System.out.println("[ 대출 가능한 책이 존재하지 않습니다 ]");
        }
        else{
            System.out.println("[ 대출 가능한 책 모두 출력 완료 ]");
        }
    }
    
    /**
     * displayBooksOnLoan - 대출 중인 책 화면에 출력
     */
    public void displayBooksOnLoan()
    {
        boolean anyBooksOnLoan = false;
        
        Iterator<Book> it = bookDB.iterator();
        while(it.hasNext()){
            Book book = it.next();
            boolean resultBook = book.check();
            if(resultBook == false){
                    book.display();
                    System.out.println();
                    anyBooksOnLoan = true;
            }
        }
            
        if(anyBooksOnLoan == false){
            System.out.println("[ 대출 중인 책이 존재하지 않습니다 ]");
        }
        else{
            System.out.println("[ 대출 중인 책 모두 출력 완료 ]");
        }
    }
}